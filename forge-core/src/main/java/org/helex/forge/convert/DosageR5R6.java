package org.helex.forge.convert;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.helex.forge.registry.FhirVersion;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.MissingNode;
import tools.jackson.databind.node.ObjectNode;

/**
 * R5's list of {@code Dosage} and R6's {@code DosageDetails}, in the four places R6 changed one for
 * the other ({@code release-conversion.md} § 12). HL7 publishes no map between the two releases;
 * this is what the two definitions say.
 *
 * <ul>
 *   <li>R5's {@code Dosage.sequence} is R6's {@code step}: the dosages of one {@code sequence} are
 *       the {@code component}s of one step, the steps in ascending order. No {@code sequence} at
 *       all is one step.
 *   <li>R5's {@code maxDosePerPeriod}, {@code maxDosePerAdministration} and {@code
 *       maxDosePerLifetime} are R6's {@code safety.doseLimit} of scope {@code period}, {@code
 *       administration} and {@code lifetime}.
 *   <li>R5's {@code site} is the {@code concept} of R6's.
 *   <li>The resource's {@code renderedDosageInstruction} is {@code DosageDetails.renderedInstruction}.
 * </ul>
 *
 * <p>Every other element of a dosage goes through {@link StructuralConverter} as any datatype
 * does, and so does what this class cannot say in the other release: a {@code sequence} the way
 * back would not give again, limits R5 cannot hold, a {@code site} that is a reference. That is
 * carried in extensions, and the round trip stays exact. A list or a {@code DosageDetails} that
 * cannot be read this way at all — some dosages with a {@code sequence} and some without, or a
 * step with a {@code start}, an {@code end} or a {@code count} — is left to the shapes, which
 * carry it whole: nothing is restructured by a guess.
 */
final class DosageR5R6 {

    /** What the converter does for this class: one datatype value converted to the other release. */
    interface Values {
        ObjectNode convert(ObjectNode value, String type);
    }

    /** The resource type, its R5 dosage element, its R6 one, and its R5 rendered instruction or {@code null}. */
    private record Place(String r5, String r6, String rendered) {}

    private static final Map<String, Place> PLACES = Map.of(
            "MedicationRequest", new Place("dosageInstruction", "dosageInstruction", "renderedDosageInstruction"),
            "MedicationDispense", new Place("dosageInstruction", "dosageInstruction", "renderedDosageInstruction"),
            "MedicationStatement", new Place("dosage", "dosage", "renderedDosageInstruction"),
            "ActivityDefinition", new Place("dosage", "dosageInstruction", null));

    /** The UCUM units of time a {@code Duration} may have. */
    private static final Set<String> TIME = Set.of("ms", "s", "min", "h", "d", "wk", "mo", "a");

    private static final String UCUM = "http://unitsofmeasure.org";

    private static final JsonNodeFactory NODES = JsonNodeFactory.instance;

    private DosageR5R6() {}

    /**
     * What becomes of the dosage elements of one resource: the source members it takes, and what it
     * writes instead.
     */
    static final class Plan {
        private final Set<String> takes;
        private final Map<String, JsonNode> writes;
        private boolean written;

        private Plan(Set<String> takes, Map<String, JsonNode> writes) {
            this.takes = takes;
            this.writes = writes;
        }

        /** Whether the converter leaves this member of the source to the plan. */
        boolean takes(String property) {
            return takes.contains(property);
        }

        /** Writes what the plan makes, where the first member it takes was. */
        void write(ObjectNode out) {
            if (!written) {
                writes.forEach(out::set);
                written = true;
            }
        }
    }

    /**
     * The plan for {@code resource} of type {@code type}, converted from {@code from} to {@code to};
     * {@code null} when there is nothing to restructure, or it cannot be read as the other release's
     * shape and is left to the shapes.
     */
    static Plan plan(String type, FhirVersion from, FhirVersion to, ObjectNode resource, Values values) {
        Place place = PLACES.get(type);
        if (place == null) {
            return null;
        }
        if (from == FhirVersion.R5 && to == FhirVersion.R6) {
            return toR6(place, resource, values);
        }
        if (from == FhirVersion.R6 && to == FhirVersion.R5) {
            return toR5(place, resource, values);
        }
        return null;
    }

    // ---------------------------------------------------------------------------------------
    // R5 to R6
    // ---------------------------------------------------------------------------------------

    private static Plan toR6(Place place, ObjectNode resource, Values values) {
        JsonNode list = resource.get(place.r5());
        if (!(list instanceof ArrayNode dosages) || dosages.isEmpty() || resource.has("_" + place.r5())) {
            return null;
        }
        JsonNode rendered = place.rendered() == null ? null : resource.get(place.rendered());
        if (place.rendered() != null && resource.has("_" + place.rendered())) {
            return null; // the rendered text has extensions of its own: left to the shapes
        }
        // An R6 DosageDetails carried whole into R5 (the way back of one this class left to the
        // shapes): the shapes put it back.
        for (JsonNode dosage : dosages) {
            if (carries(
                    dosage.path("extension"),
                    Conversions.R6_IN_R5 + resource.path("resourceType").asString(""))) {
                return null;
            }
        }
        Map<Integer, List<ObjectNode>> steps = steps(dosages);
        if (steps == null) {
            return null;
        }
        // The way back numbers the steps from 1 when there are two or more, and gives no sequence to
        // one step. Where that is what R5 says, sequence goes; else it stays, and is carried.
        boolean numbered = steps.size() >= 2 && consecutive(steps.keySet());
        ArrayNode stepList = NODES.arrayNode();
        for (List<ObjectNode> step : steps.values()) {
            ArrayNode components = stepList.addObject().putArray("component");
            for (ObjectNode dosage : step) {
                components.add(dosageToR6(dosage, numbered, values));
            }
        }
        ObjectNode details = NODES.objectNode();
        if (rendered != null) {
            details.set("renderedInstruction", rendered);
        }
        details.set("step", stepList);
        Set<String> takes = place.rendered() == null || rendered == null
                ? Set.of(place.r5())
                : Set.of(place.r5(), place.rendered());
        return new Plan(takes, Map.of(place.r6(), details));
    }

    /**
     * The dosages by {@code sequence}, in ascending order and in list order within one; one step of
     * all when none has one. {@code null} when they cannot be read as steps: some have a sequence and
     * some not, a sequence has extensions, or the list is not in the order of its sequences — the
     * way back gives the steps in order.
     */
    private static Map<Integer, List<ObjectNode>> steps(ArrayNode dosages) {
        Map<Integer, List<ObjectNode>> steps = new LinkedHashMap<>();
        int with = 0;
        Integer last = null;
        for (JsonNode item : dosages) {
            if (!(item instanceof ObjectNode dosage) || dosage.has("_sequence")) {
                return null;
            }
            JsonNode sequence = dosage.get("sequence");
            if (sequence != null && !sequence.isIntegralNumber()) {
                return null;
            }
            if (sequence != null) {
                with++;
                if (last != null && sequence.asInt() < last) {
                    return null;
                }
                last = sequence.asInt();
            }
            steps.computeIfAbsent(sequence == null ? 0 : sequence.asInt(), key -> new ArrayList<>())
                    .add(dosage);
        }
        return with == 0 || with == dosages.size() ? steps : null;
    }

    private static boolean consecutive(Set<Integer> sequences) {
        int expected = 1;
        for (int sequence : sequences) {
            if (sequence != expected++) {
                return false;
            }
        }
        return true;
    }

    private static ObjectNode dosageToR6(ObjectNode source, boolean numbered, Values values) {
        ObjectNode dosage = source.deepCopy();
        if (numbered) {
            dosage.remove("sequence");
        }
        // A site that was an R6 reference is carried inside R5's, and the shapes give it back.
        ObjectNode site = dosage.get("site") instanceof ObjectNode concept
                        && !carries(concept.path("extension"), Conversions.R6_IN_R5)
                ? concept
                : null;
        if (site != null) {
            dosage.remove("site");
        }
        ArrayNode limits = limitsToR6(dosage, values);
        ObjectNode converted = values.convert(dosage, "Dosage");
        if (site != null) {
            converted.putObject("site").set("concept", values.convert(site, "CodeableConcept"));
        }
        if (limits != null) {
            converted.putObject("safety").set("doseLimit", limits);
        }
        return converted;
    }

    /**
     * R5's three kinds of limit as R6's {@code doseLimit}s, taken out of {@code dosage}: every
     * {@code maxDosePerPeriod} first, then the one per administration, then the one per lifetime —
     * the order the way back reads them in. {@code null}, and {@code dosage} as it was, when one of
     * them cannot be a {@code doseLimit}: a period that is not a time, a {@code Ratio} with more than
     * a numerator and a denominator.
     */
    private static ArrayNode limitsToR6(ObjectNode dosage, Values values) {
        JsonNode periods = dosage.get("maxDosePerPeriod");
        JsonNode administration = dosage.get("maxDosePerAdministration");
        JsonNode lifetime = dosage.get("maxDosePerLifetime");
        if (periods == null && administration == null && lifetime == null) {
            return null;
        }
        ArrayNode limits = NODES.arrayNode();
        if (periods != null) {
            if (!periods.isArray()) {
                return null;
            }
            for (JsonNode ratio : periods) {
                if (!(ratio instanceof ObjectNode r)
                        || !onlyKeys(r, "numerator", "denominator")
                        || !(r.get("numerator") instanceof ObjectNode numerator)
                        || !(r.get("denominator") instanceof ObjectNode denominator)
                        || !isTime(denominator)) {
                    return null;
                }
                ObjectNode limit = limits.addObject();
                limit.set("valueQuantity", values.convert(numerator, "Quantity"));
                limit.put("scope", "period");
                limit.set("period", values.convert(denominator, "Duration"));
            }
        }
        for (Map.Entry<String, JsonNode> one : List.of(
                Map.entry("administration", nullable(administration)), Map.entry("lifetime", nullable(lifetime)))) {
            if (one.getValue().isMissingNode()) {
                continue;
            }
            if (!(one.getValue() instanceof ObjectNode quantity)) {
                return null;
            }
            ObjectNode limit = limits.addObject();
            limit.set("valueQuantity", values.convert(quantity, "Quantity"));
            limit.put("scope", one.getKey());
        }
        dosage.remove("maxDosePerPeriod");
        dosage.remove("maxDosePerAdministration");
        dosage.remove("maxDosePerLifetime");
        return limits;
    }

    private static JsonNode nullable(JsonNode node) {
        return node == null ? MissingNode.getInstance() : node;
    }

    /** A {@code Quantity} that can be a {@code Duration}: a UCUM unit of time, and nothing it cannot hold. */
    private static boolean isTime(ObjectNode quantity) {
        return UCUM.equals(quantity.path("system").asString(null))
                && TIME.contains(quantity.path("code").asString(""))
                && quantity.has("value");
    }

    // ---------------------------------------------------------------------------------------
    // R6 to R5
    // ---------------------------------------------------------------------------------------

    private static Plan toR5(Place place, ObjectNode resource, Values values) {
        if (!(resource.get(place.r6()) instanceof ObjectNode details)
                || resource.has("_" + place.r6())
                || !onlyKeys(details, "step", "renderedInstruction", "_renderedInstruction")
                || (details.has("_renderedInstruction") && place.rendered() == null)
                || !(details.get("step") instanceof ArrayNode steps)
                || steps.isEmpty()) {
            return null;
        }
        if (place.rendered() == null && details.has("renderedInstruction")) {
            return null; // ActivityDefinition: R5 has no element for it
        }
        for (JsonNode step : steps) {
            // What R5 cannot say of a step — when it starts and ends, how often it is done, its
            // safety — leaves the whole to the shapes.
            if (!(step instanceof ObjectNode s)
                    || !onlyKeys(s, "component")
                    || !(s.get("component") instanceof ArrayNode components)
                    || components.isEmpty()) {
                return null;
            }
        }
        boolean numbered = steps.size() >= 2;
        ArrayNode dosages = NODES.arrayNode();
        int n = 0;
        for (JsonNode step : steps) {
            n++;
            for (JsonNode component : step.get("component")) {
                if (!(component instanceof ObjectNode dosage)) {
                    return null;
                }
                dosages.add(dosageToR5(dosage, numbered ? n : 0, values));
            }
        }
        Map<String, JsonNode> writes = new LinkedHashMap<>();
        if (details.has("renderedInstruction")) {
            writes.put(place.rendered(), details.get("renderedInstruction"));
        }
        if (details.has("_renderedInstruction")) {
            writes.put("_" + place.rendered(), details.get("_renderedInstruction"));
        }
        writes.put(place.r5(), dosages);
        return new Plan(Set.of(place.r6()), writes);
    }

    private static ObjectNode dosageToR5(ObjectNode source, int sequence, Values values) {
        ObjectNode dosage = source.deepCopy();
        ObjectNode concept = null;
        if (dosage.get("site") instanceof ObjectNode site
                && onlyKeys(site, "concept")
                && site.get("concept") instanceof ObjectNode c) {
            concept = c;
            dosage.remove("site");
        }
        Map<String, JsonNode> limits = limitsToR5(dosage, values);
        ObjectNode converted = values.convert(dosage, "Dosage");
        // A sequence the way there carried is back already, and wins.
        if (sequence > 0 && !converted.has("sequence")) {
            converted.put("sequence", sequence);
        }
        if (concept != null) {
            converted.set("site", values.convert(concept, "CodeableConcept"));
        }
        if (limits != null) {
            limits.forEach(converted::set);
        }
        return converted;
    }

    /**
     * R6's {@code safety} as R5's three kinds of limit, taken out of {@code dosage}; {@code null},
     * and {@code dosage} as it was, unless every {@code doseLimit} is one R5 holds and they come in
     * the order the way there writes them: per period, then per administration, then per lifetime,
     * at most one of the last two each.
     */
    private static Map<String, JsonNode> limitsToR5(ObjectNode dosage, Values values) {
        if (!(dosage.get("safety") instanceof ObjectNode safety)
                || !onlyKeys(safety, "doseLimit")
                || !(safety.get("doseLimit") instanceof ArrayNode doseLimits)
                || doseLimits.isEmpty()) {
            return null;
        }
        ArrayNode periods = NODES.arrayNode();
        JsonNode administration = null;
        JsonNode lifetime = null;
        int stage = 0;
        for (JsonNode item : doseLimits) {
            if (!(item instanceof ObjectNode limit) || !(limit.get("valueQuantity") instanceof ObjectNode quantity)) {
                return null;
            }
            String scope = limit.path("scope").asString("");
            switch (scope) {
                case "period" -> {
                    if (stage > 0
                            || !onlyKeys(limit, "valueQuantity", "scope", "period")
                            || !(limit.get("period") instanceof ObjectNode period)) {
                        return null;
                    }
                    ObjectNode ratio = periods.addObject();
                    ratio.set("numerator", values.convert(quantity, "Quantity"));
                    ratio.set("denominator", values.convert(period, "Quantity"));
                }
                case "administration" -> {
                    if (stage > 0 || !onlyKeys(limit, "valueQuantity", "scope")) {
                        return null;
                    }
                    stage = 1;
                    administration = values.convert(quantity, "Quantity");
                }
                case "lifetime" -> {
                    if (stage > 1 || !onlyKeys(limit, "valueQuantity", "scope")) {
                        return null;
                    }
                    stage = 2;
                    lifetime = values.convert(quantity, "Quantity");
                }
                default -> {
                    return null;
                }
            }
        }
        dosage.remove("safety");
        Map<String, JsonNode> limits = new LinkedHashMap<>();
        if (!periods.isEmpty()) {
            limits.put("maxDosePerPeriod", periods);
        }
        if (administration != null) {
            limits.put("maxDosePerAdministration", administration);
        }
        if (lifetime != null) {
            limits.put("maxDosePerLifetime", lifetime);
        }
        return limits;
    }

    /** Whether one of {@code extensions} has a url that starts with {@code prefix}. */
    private static boolean carries(JsonNode extensions, String prefix) {
        for (JsonNode extension : extensions) {
            if (extension.path("url").asString("").startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }

    /** Whether {@code object} has no member but these. */
    private static boolean onlyKeys(ObjectNode object, String... allowed) {
        Set<String> keys = Set.of(allowed);
        for (Map.Entry<String, JsonNode> member : object.properties()) {
            if (!keys.contains(member.getKey())) {
                return false;
            }
        }
        return true;
    }
}
