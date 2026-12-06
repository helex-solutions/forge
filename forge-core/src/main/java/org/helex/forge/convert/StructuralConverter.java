package org.helex.forge.convert;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.UnaryOperator;
import org.helex.forge.convert.ReleaseShapes.Element;
import org.helex.forge.convert.ReleaseShapes.Slot;
import org.helex.forge.convert.ReleaseShapes.Type;
import org.helex.forge.registry.FhirVersion;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

/**
 * Converts any resource between two FHIR releases by their shapes alone ({@link ReleaseShapes}),
 * on the JSON tree. It is what {@link ReleaseConverter} uses for every type that has no converter
 * written for it.
 *
 * <p>The rules, for each element of the resource and of everything in it:
 *
 * <ul>
 *   <li><b>The other release has the element with the same type</b> — it is copied, and what is
 *       below it converted by the same rules.
 *   <li><b>It has it with a type that holds the same value</b> — the value is rewrapped: one value
 *       where the other release has a list and the reverse, a {@code Coding} in a {@code
 *       CodeableConcept}, a {@code CodeableConcept} or a {@code Reference} in a {@code
 *       CodeableReference}, text in an {@code Annotation}, a number where the other release writes
 *       an {@code integer64} as text. On the way back the wrapping is taken off when the value is
 *       no more than what was wrapped. A date or a time goes into another such type only when
 *       its value is one that type allows: a {@code dateTime} with a time of day is not a {@code
 *       date}.
 *   <li><b>It has it under another name</b> — HL7's element maps say which ({@link Renames}), and
 *       the value goes there by the same rules.
 *   <li><b>A code both releases bind to a value set</b> is translated by HL7's concept maps
 *       ({@link CodeMaps}); the code it was is kept beside it and comes back on the way home.
 *   <li><b>The element is there and cannot hold the value</b> — it holds nothing but the
 *       cross-version extension that carries the value: {@code
 *       http://hl7.org/fhir/4.0/StructureDefinition/extension-{path}} for an R4 element in an R5
 *       resource, {@code …/5.0/…} for the reverse. A primitive or a datatype the other release has
 *       is the extension's value; a backbone element, or a type the other release has not, is a
 *       complex extension with one sub-extension per child, and a sub-extension {@code
 *       http://hl7.org/fhir/StructureDefinition/_datatype} naming the type.
 *   <li><b>The other release has no such element</b> — the same extension, on the element that
 *       would have held it. So are the values after the first where the other release holds one.
 *   <li><b>On the way home</b> an extension under the cross-version URL of the release being
 *       converted to, where one of the two rules above puts it, is the element again — when it is
 *       in exactly the form above. In any other form it stays an extension.
 * </ul>
 *
 * <p>So a resource converted there and back is the resource that was sent, provided it did not
 * already carry cross-version extensions of its own: those are put back as elements too, or come
 * home after the other extensions. That holds for JSON FHIR allows; a {@code null}, an empty list
 * or two types of one choice element are not kept.
 *
 * <p>What this does <em>not</em> do is know what an element means beyond its name. One merge it
 * takes from HL7's maps: R4's {@code xCode} and {@code xReference} that are R5's {@code
 * CodeableReference} {@code x} ({@code Procedure.reasonCode} and {@code reasonReference} into
 * {@code reason}). Where the maps split or merge elements otherwise ({@code Condition.recorder}
 * and {@code asserter} into {@code participant}) the elements are carried, exactly and without
 * understanding. That knowledge is per type and is written by hand ({@link EncounterR4R5}). A
 * type the other release has not goes as {@code Basic}, as HL7 places it.
 */
final class StructuralConverter {

    /** The types that are a {@code Quantity} by another name: one shape, and the name says the unit's kind. */
    private static final Set<String> QUANTITIES =
            Set.of("Quantity", "SimpleQuantity", "Age", "Count", "Distance", "Duration", "MoneyQuantity");

    /** The two resource types R5 holds under another name than R4. */
    private static final Map<String, String> R4_NAME_IN_R5 =
            Map.of("DeviceUseStatement", "DeviceUsage", "RequestGroup", "RequestOrchestration");

    /**
     * The resource types of a release that HL7's cross-version packages place in the other release
     * as another type, by what they mean ({@code profile-Media-for-DocumentReference}), and not as
     * {@code Basic}: no converter here places them, so they are refused.
     */
    private static final Map<FhirVersion, Set<String>> PLACED_BY_MEANING = Map.of(
            FhirVersion.R4,
            Set.of("Media", "MedicinalProduct", "SubstanceSpecification"),
            FhirVersion.R5,
            Set.of("SubstanceDefinition", "MedicinalProductDefinition", "DeviceAssociation", "EncounterHistory"));

    /**
     * What {@code Basic} holds of the type it stands in for, by HL7's maps ("Element matches Basic
     * element path"): everything else of that type is carried in extensions.
     */
    private static final Set<String> BASIC_HOLDS =
            Set.of("id", "meta", "implicitRules", "language", "text", "contained", "identifier");

    private static final JsonNodeFactory NODES = JsonNodeFactory.instance;

    private final ReleaseShapes from;
    private final ReleaseShapes to;
    private final String carriedUrl;
    private final String homeUrl;
    private final ConversionReport report;
    private final UnaryOperator<ObjectNode> nested;
    private final Map<String, String> renamed;
    private final Set<String> joined;
    private final CodeMaps codesThere;
    private final CodeMaps codesBack;

    /** While a resource is written as {@code Basic}, or a {@code Basic} back as its type: that pair. */
    private Type standIn;

    private Type standsFor;

    private StructuralConverter(
            ReleaseShapes from,
            ReleaseShapes to,
            ConversionReport report,
            UnaryOperator<ObjectNode> nested,
            Set<String> joined) {
        this.from = from;
        this.to = to;
        this.carriedUrl = url(from.release());
        this.homeUrl = url(to.release());
        this.report = report;
        this.nested = nested;
        this.renamed = Renames.of(from.release(), to.release());
        this.joined = joined;
        this.codesThere = CodeMaps.of(from.release(), to.release());
        this.codesBack = CodeMaps.of(to.release(), from.release());
    }

    /**
     * @param resource a resource of {@code source}, as a JSON tree; it is not changed
     * @param nested converts a resource held inside this one ({@code contained}, a {@code Bundle}
     *     entry), so that a type with a converter of its own is converted by it
     * @return the resource as {@code target} has it, sharing nothing with what was given
     * @throws ConversionException when one of the two releases has no such type
     */
    static ObjectNode convert(
            ObjectNode resource,
            FhirVersion source,
            FhirVersion target,
            ConversionReport report,
            UnaryOperator<ObjectNode> nested) {
        return convert(resource, ReleaseShapes.of(source), ReleaseShapes.of(target), report, nested);
    }

    /** As {@link #convert(ObjectNode, FhirVersion, FhirVersion, ConversionReport, UnaryOperator)}, by given shapes. */
    static ObjectNode convert(
            ObjectNode resource,
            ReleaseShapes source,
            ReleaseShapes target,
            ConversionReport report,
            UnaryOperator<ObjectNode> nested) {
        Set<String> joined = new HashSet<>(Renames.joined(source.release()));
        joined.addAll(Renames.joined(target.release()));
        return convert(resource, source, target, report, nested, joined);
    }

    /** As above, with the elements of {@code source} that are joined or parted ({@link Renames#joined}) given. */
    static ObjectNode convert(
            ObjectNode resource,
            ReleaseShapes source,
            ReleaseShapes target,
            ConversionReport report,
            UnaryOperator<ObjectNode> nested,
            Set<String> joined) {
        return new StructuralConverter(source, target, report, nested, joined).resource(resource);
    }

    /**
     * Whether a resource of the type {@code source} names so is converted: both releases have it,
     * or {@code target} has it not and HL7 places it there as {@code Basic} ({@link #inBasic}).
     */
    static boolean converts(String resourceType, FhirVersion source, FhirVersion target) {
        ReleaseShapes from = ReleaseShapes.of(source);
        ReleaseShapes to = ReleaseShapes.of(target);
        Type type = from.type(resourceType);
        Type other = to.type(nameIn(target, source, resourceType));
        return type != null
                && type.resource()
                && !resourceType.equals("Resource")
                && !resourceType.equals("DomainResource")
                && ((other != null && other.resource()) || inBasic(resourceType, from, to));
    }

    /**
     * Whether a resource type {@code from} has and {@code to} has not goes there as {@code Basic}:
     * HL7's cross-version packages give every such type a profile on {@code Basic} ({@code
     * http://hl7.org/fhir/4.0/StructureDefinition/profile-CatalogEntry}) but for the few they place
     * as another type ({@link #PLACED_BY_MEANING}).
     */
    private static boolean inBasic(String resourceType, ReleaseShapes from, ReleaseShapes to) {
        Type type = from.type(resourceType);
        return crossVersionPackages(from.release(), to.release())
                && type != null
                && type.resource()
                && to.type(resourceType) == null
                && to.type("Basic") != null
                && !resourceType.equals("Resource")
                && !resourceType.equals("DomainResource")
                && !PLACED_BY_MEANING.getOrDefault(from.release(), Set.of()).contains(resourceType);
    }

    /**
     * Whether HL7 publishes cross-version packages between the two releases: between R4 and R5 it
     * does. Between R5 and R6 it does not, and R6 moved 38 of R5's resource types out of the core
     * specification into packages of their own; a type the other release has not is refused there.
     */
    private static boolean crossVersionPackages(FhirVersion one, FhirVersion other) {
        return (one == FhirVersion.R4 && other == FhirVersion.R5) || (one == FhirVersion.R5 && other == FhirVersion.R4);
    }

    /** The profile HL7 gives {@code Basic} standing in for {@code type} of the release an extension URL is of. */
    private static String profile(String extensionUrl, String type) {
        return extensionUrl.replace("/extension-", "/profile-") + type;
    }

    /** The name {@code target} gives the resource type {@code source} calls {@code name}. */
    static String nameIn(FhirVersion target, FhirVersion source, String name) {
        if (source == FhirVersion.R4 && target == FhirVersion.R5) {
            return R4_NAME_IN_R5.getOrDefault(name, name);
        }
        if (source == FhirVersion.R5 && target == FhirVersion.R4) {
            for (Map.Entry<String, String> renamed : R4_NAME_IN_R5.entrySet()) {
                if (renamed.getValue().equals(name)) {
                    return renamed.getKey();
                }
            }
        }
        return name;
    }

    private static String url(FhirVersion release) {
        return switch (release) {
            case R4 -> Conversions.R4_IN_R5;
            case R5 -> Conversions.R5_IN_R4;
            case R6 -> Conversions.R6_IN_R5;
        };
    }

    // ---------------------------------------------------------------------------------------
    // Objects
    // ---------------------------------------------------------------------------------------

    private ObjectNode resource(ObjectNode source) {
        String name = source.path("resourceType").asString("");
        Type type = from.type(name);
        if (type == null || !type.resource()) {
            throw new ConversionException(from.release() + " has no resource type " + (name.isEmpty() ? "?" : name));
        }
        Type other = to.type(nameIn(to.release(), from.release(), name));
        if (other == null || !other.resource()) {
            if (!inBasic(name, from, to)) {
                throw new ConversionException(to.release() + " has no resource type " + name
                        + (PLACED_BY_MEANING
                                        .getOrDefault(from.release(), Set.of())
                                        .contains(name)
                                ? "; HL7 places it as another type, which this converter does not"
                                : ""));
            }
            return asBasic(source, type);
        }
        Type home = name.equals("Basic") ? home(source) : null;
        if (home != null) {
            return fromBasic(source, type, home);
        }
        return object(source, type, other);
    }

    /**
     * A resource of a type the target release has not, as HL7 places it there: a {@code Basic}
     * under the profile HL7 gives it, holding what {@code Basic} has of it ({@link #BASIC_HOLDS})
     * and every other element in a cross-version extension. {@code Basic.code}, which the target
     * requires, is left absent: nothing in the resource says what to put there.
     */
    private ObjectNode asBasic(ObjectNode source, Type type) {
        Type basic = to.type("Basic");
        standIn = basic;
        standsFor = type;
        ObjectNode out;
        try {
            out = object(source, type, basic);
        } finally {
            standIn = null;
            standsFor = null;
        }
        String url = profile(carriedUrl, type.name());
        ObjectNode meta = out.get("meta") instanceof ObjectNode existing ? existing : out.putObject("meta");
        // First, so that the way home knows it and puts back what was there in its order; what
        // stands beside the profiles (_profile) moves along with them.
        (meta.get("profile") instanceof ArrayNode profiles ? profiles : meta.putArray("profile")).insert(0, url);
        if (meta.get("_profile") instanceof ArrayNode beside) {
            beside.insert(0, NODES.nullNode());
        }
        report.carried(type.name(), "as Basic, under the profile " + url);
        return out;
    }

    /** The type a {@code Basic} stands in for under the profile {@link #asBasic} gives it, or {@code null}. */
    private Type home(ObjectNode basic) {
        if (!(basic.path("meta").path("profile") instanceof ArrayNode profiles) || profiles.isEmpty()) {
            return null;
        }
        // Only the profile asBasic writes, where it writes it: first. Any other Basic is a Basic.
        String url = profiles.get(0).asString("");
        String prefix = profile(homeUrl, "");
        if (!url.startsWith(prefix)) {
            return null;
        }
        String name = url.substring(prefix.length());
        return inBasic(name, to, from) ? to.type(name) : null;
    }

    /** The way home of {@link #asBasic}: the {@code Basic} as the type it stood in for, without its profile. */
    private ObjectNode fromBasic(ObjectNode basic, Type type, Type home) {
        ObjectNode source = basic.deepCopy();
        ObjectNode meta = (ObjectNode) source.get("meta");
        ArrayNode profiles = (ArrayNode) meta.get("profile");
        profiles.remove(0);
        if (profiles.isEmpty()) {
            meta.remove("profile");
        }
        if (meta.get("_profile") instanceof ArrayNode beside && !beside.isEmpty()) {
            beside.remove(0);
            boolean nothing = true;
            for (JsonNode one : beside) {
                nothing &= one.isNull();
            }
            if (nothing) {
                meta.remove("_profile");
            }
        }
        if (meta.isEmpty()) {
            source.remove("meta");
        }
        standIn = type;
        standsFor = home;
        try {
            return object(source, type, home);
        } finally {
            standIn = null;
            standsFor = null;
        }
    }

    /** What the elements carried out of one object become, and where they go. */
    private static final class Carried {
        final List<ObjectNode> plain = new ArrayList<>();
        final List<ObjectNode> modifying = new ArrayList<>();
    }

    private ObjectNode object(ObjectNode source, Type st, Type tt) {
        ObjectNode out = NODES.objectNode();
        if (tt.resource()) {
            out.put("resourceType", tt.name());
        }
        Carried carried = new Carried();
        // R5's list of Dosage and R6's DosageDetails: restructured, not carried (DosageR5R6).
        DosageR5R6.Plan dosage = st.resource()
                ? DosageR5R6.plan(
                        st.name(),
                        from.release(),
                        to.release(),
                        source,
                        (value, type) -> object(value, from.type(type), to.type(type)))
                : null;
        for (Map.Entry<String, JsonNode> member : source.properties()) {
            String property = member.getKey();
            if (dosage != null && dosage.takes(property)) {
                dosage.write(out);
                continue;
            }
            // resourceType names the type of a resource; below that it is an element like any other
            // (ExampleScenario.instance.resourceType).
            if ((property.equals("resourceType") && st.resource())
                    || property.equals("extension")
                    || property.equals("modifierExtension")) {
                continue;
            }
            boolean companionOnly = property.startsWith("_");
            if (companionOnly && source.has(property.substring(1))) {
                continue; // goes with its value
            }
            String name = companionOnly ? property.substring(1) : property;
            Slot slot = st.slot(name);
            if (slot == null) {
                report.dropped(st.name() + "." + name, from.release() + " has no such element");
                continue;
            }
            element(slot, name, companionOnly ? null : member.getValue(), source.get("_" + name), st, tt, out, carried);
        }
        extensions(source.get("extension"), "extension", tt, out);
        extensions(source.get("modifierExtension"), "modifierExtension", tt, out);
        append(out, "extension", carried.plain);
        append(out, "modifierExtension", carried.modifying);
        for (Element required : tt.elements()) {
            if (required.required() && !present(out, required)) {
                report.absent(
                        required.path(),
                        to.release() + " requires it, and the " + from.release() + " resource has nothing for it");
            }
        }
        return out;
    }

    /** Whether {@code object} has the element, or for a primitive what stands beside it. */
    private static boolean present(ObjectNode object, Element element) {
        for (String type : element.types()) {
            String name = element.jsonName(type);
            if (object.has(name) || object.has("_" + name)) {
                return true;
            }
        }
        return false;
    }

    private static void append(ObjectNode out, String property, List<ObjectNode> carried) {
        if (!carried.isEmpty()) {
            ArrayNode list = out.has(property) ? (ArrayNode) out.get(property) : out.putArray(property);
            carried.forEach(list::add);
        }
    }

    // ---------------------------------------------------------------------------------------
    // Elements
    // ---------------------------------------------------------------------------------------

    /** A converted value and what stands beside it when it is a primitive. */
    private record Converted(JsonNode value, JsonNode companion) {}

    /** A value as the target element holds it, and which of the element's types it then is. */
    private record Fitted(String type, Converted converted) {}

    private void element(
            Slot slot,
            String name,
            JsonNode value,
            JsonNode companion,
            Type st,
            Type tt,
            ObjectNode out,
            Carried carried) {
        Element se = slot.element();
        List<JsonNode> values = items(value);
        List<JsonNode> companions = items(companion);
        int count = Math.max(values.size(), companions.size());
        int placed = 0;
        Element te = counterpart(se, st, tt);
        Element[] split = te == null ? split(se, st, tt) : null;
        if (split != null) {
            placed = split(values, se, split, out);
        }
        // Two elements that meet in one, or two types of one choice element: the second is carried,
        // not written over the first.
        if (te != null && (te.list() || !present(out, te))) {
            List<Converted> held = new ArrayList<>();
            String type = null;
            for (int i = 0; i < count && (te.list() || i == 0); i++) {
                JsonNode v = at(values, i);
                JsonNode c = at(companions, i);
                Fitted fitted = restored(v, c, te);
                if (fitted == null) {
                    fitted = fit(v, c, se, slot.type(), te);
                }
                if (fitted == null) {
                    fitted = inPlace(v, c, se, slot.type(), te);
                }
                if (fitted == null) {
                    break;
                }
                held.add(fitted.converted());
                type = fitted.type();
            }
            placed = held.size();
            if (placed > 0) {
                // R4's reasonCode goes before its reasonReference in R5's reason, whichever comes
                // first in the source, so that the way back can split them again.
                write(out, te.jsonName(type), te.list(), held, se.name().endsWith("Code"));
            }
        }
        boolean modifying = se.modifier() && tt.element("modifierExtension") != null;
        for (int i = placed; i < count; i++) {
            if (tt.element(modifying ? "modifierExtension" : "extension") == null) {
                report.dropped(se.path(), tt.name() + " has no extension in " + to.release() + " to carry it in");
                continue;
            }
            ObjectNode extension = NODES.objectNode();
            extension.put("url", carriedUrl + se.path());
            encode(extension, at(values, i), at(companions, i), se, slot.type());
            (modifying ? carried.modifying : carried.plain).add(extension);
            report.carried(se.path(), "as the extension " + carriedUrl + se.path());
        }
    }

    /**
     * The element of the target release that holds what {@code element} holds: the one of the same
     * name — whether or not either is a choice element, so that R4's {@code medication[x]} meets
     * R5's {@code medication} — or the one HL7's element maps say it was renamed to ({@link
     * Renames}), when that one is in the object being written and neither release has both names
     * there.
     */
    private Element counterpart(Element element, Type st, Type tt) {
        if ((standIn == tt && standsFor == st) || (standIn == st && standsFor == tt)) {
            // A Basic standing in for another type, or the way home: only what Basic holds of
            // every type meets its namesake.
            return BASIC_HOLDS.contains(element.name()) ? tt.element(element.name()) : null;
        }
        String path = renamed.get(element.path());
        if (path != null) {
            int dot = path.lastIndexOf('.');
            String name = path.substring(dot + 1);
            if (path.substring(0, dot).equals(tt.name())
                    && st.element(name) == null
                    && tt.element(element.name()) == null) {
                return tt.element(name);
            }
        }
        Element same = tt.element(element.name());
        return same != null ? same : merged(element, st, tt);
    }

    /**
     * Where R4 holds a concept and a reference to what says it in two elements and R5 in one
     * {@code CodeableReference} ({@code reasonCode} and {@code reasonReference} → {@code reason}),
     * the R5 element for one of the two; else {@code null}. Only where HL7's element maps join the
     * two so ({@link Renames#joined}); where they carry them, they are carried.
     */
    private Element merged(Element element, Type st, Type tt) {
        if (!joined.contains(element.path())) {
            return null;
        }
        String base = element.name().endsWith("Code") && element.types().equals(List.of("CodeableConcept"))
                ? element.name().substring(0, element.name().length() - 4)
                : element.name().endsWith("Reference") && element.types().equals(List.of("Reference"))
                        ? element.name().substring(0, element.name().length() - 9)
                        : null;
        if (base == null || base.isEmpty() || st.element(base) != null) {
            return null;
        }
        Element joined = tt.element(base);
        return joined != null && joined.types().equals(List.of("CodeableReference")) ? joined : null;
    }

    /**
     * The other way: the R4 elements an R5 {@code CodeableReference} element is split into, the
     * concept's first and the reference's second (either may be {@code null}); {@code null} when
     * the element is not one of {@link #merged}'s.
     */
    private Element[] split(Element element, Type st, Type tt) {
        if (!joined.contains(element.path())
                || !element.types().equals(List.of("CodeableReference"))
                || st.element(element.name() + "Code") != null
                || st.element(element.name() + "Reference") != null) {
            return null;
        }
        Element code = tt.element(element.name() + "Code");
        Element reference = tt.element(element.name() + "Reference");
        // Only the two HL7's maps join: Appointment.reasonReference is not one of them.
        if (code != null && !(code.types().equals(List.of("CodeableConcept")) && joined.contains(code.path()))) {
            code = null;
        }
        if (reference != null
                && !(reference.types().equals(List.of("Reference")) && joined.contains(reference.path()))) {
            reference = null;
        }
        return code == null && reference == null ? null : new Element[] {code, reference};
    }

    /**
     * Writes the values of a {@code CodeableReference} element into the two elements {@link
     * #split} gives, and says how many it wrote: all, or none when the values cannot go there and
     * come back the same — one holds both a concept and a reference, or more than the concept or
     * the reference, a reference comes before a concept, or one of the two elements is missing or
     * holds one value fewer than there are. What is not written is carried, all of it.
     */
    private int split(List<JsonNode> values, Element se, Element[] into, ObjectNode out) {
        List<List<Converted>> held = List.of(new ArrayList<>(), new ArrayList<>());
        int last = 0;
        for (JsonNode value : values) {
            int part = value instanceof ObjectNode object && object.size() == 1
                    ? object.has("concept") ? 0 : object.has("reference") ? 1 : -1
                    : -1;
            if (part < 0
                    || part < last
                    || into[part] == null
                    || (!into[part].list() && !held.get(part).isEmpty())) {
                return 0;
            }
            last = part;
            String type = part == 0 ? "CodeableConcept" : "Reference";
            Converted converted = value(value, null, se, "CodeableReference", into[part], type);
            if (converted == null) {
                return 0;
            }
            held.get(part).add(converted);
        }
        for (int part = 0; part < 2; part++) {
            if (!held.get(part).isEmpty()) {
                write(out, into[part].name(), into[part].list(), held.get(part), false);
            }
        }
        return values.size();
    }

    /**
     * One value as {@code te} holds it, or {@code null} when it fits none of the types {@code te}
     * allows. The type the value has is tried first. A type that only holds the value wrapped is
     * not tried when the source element could have held that type itself: the way back could not
     * tell the two apart.
     */
    private Fitted fit(JsonNode value, JsonNode companion, Element se, String stype, Element te) {
        List<String> types = new ArrayList<>(te.types());
        types.sort(java.util.Comparator.comparingInt(type -> type.equals(stype) ? 0 : alike(type, stype) ? 1 : 2));
        for (String ttype : types) {
            if (!ttype.equals(stype) && se.types().contains(ttype)) {
                continue;
            }
            Converted converted = value(value, companion, se, stype, te, ttype);
            if (converted != null) {
                return new Fitted(ttype, converted);
            }
        }
        return null;
    }

    private static boolean alike(String type, String other) {
        return type.equals(other) || (QUANTITIES.contains(type) && QUANTITIES.contains(other));
    }

    /**
     * A value {@code te} cannot hold, kept in the element all the same: the element holds nothing
     * but the cross-version extension that carries the value. That is where HL7 puts the extension
     * for an element both releases have with another type, and it leaves a required element
     * present. {@code null} when the element cannot hold an extension.
     */
    private Fitted inPlace(JsonNode value, JsonNode companion, Element se, String stype, Element te) {
        boolean primitive = ReleaseShapes.primitive(stype);
        String type = te.types().stream()
                .filter(candidate -> ReleaseShapes.primitive(candidate) == primitive)
                .findFirst()
                .orElse(te.types().get(0));
        if (te.group() == null && resourceType(to, type)) {
            return null;
        }
        ObjectNode extension = NODES.objectNode();
        extension.put("url", carriedUrl + se.path());
        encode(extension, value, companion, se, stype);
        report.carried(se.path(), "as the extension " + carriedUrl + se.path() + " on " + te.path());
        ObjectNode holder = NODES.objectNode();
        holder.putArray("extension").add(extension);
        return new Fitted(
                type, ReleaseShapes.primitive(type) ? new Converted(null, holder) : new Converted(holder, null));
    }

    /**
     * The way home of {@link #inPlace}: an element that holds nothing but the cross-version
     * extension for {@code te} is the value that extension carries.
     */
    private Fitted restored(JsonNode value, JsonNode companion, Element te) {
        JsonNode holder = value == null ? companion : companion == null ? value : null;
        if (!(holder instanceof ObjectNode object)
                || object.size() != 1
                || !(object.get("extension") instanceof ArrayNode list)
                || list.size() != 1
                || !(list.get(0) instanceof ObjectNode extension)
                || !(homeUrl + te.path()).equals(extension.path("url").asString(""))) {
            return null;
        }
        Decoded decoded = decode(extension, te);
        return decoded == null ? null : new Fitted(decoded.type(), new Converted(decoded.value(), decoded.companion()));
    }

    /**
     * Writes {@code values} as {@code name}. A list already there (two R4 elements met in one R5
     * element) is added to: at its end, or before what it holds when {@code first}.
     */
    private static void write(ObjectNode out, String name, boolean list, List<Converted> values, boolean first) {
        if (values.isEmpty()) {
            return;
        }
        if (list && out.get(name) instanceof ArrayNode before && values.stream().allMatch(v -> v.companion() == null)) {
            ArrayNode joined = NODES.arrayNode();
            if (!first) {
                joined.addAll(before);
            }
            values.forEach(v -> joined.add(v.value() == null ? NODES.nullNode() : v.value()));
            if (first) {
                joined.addAll(before);
            }
            out.set(name, joined);
            return;
        }
        if (!list) {
            Converted only = values.get(0);
            if (only.value() != null) {
                out.set(name, only.value());
            }
            if (only.companion() != null) {
                out.set("_" + name, only.companion());
            }
            return;
        }
        if (values.stream().anyMatch(v -> v.value() != null)) {
            ArrayNode array = out.putArray(name);
            values.forEach(v -> array.add(v.value() == null ? NODES.nullNode() : v.value()));
        }
        if (values.stream().anyMatch(v -> v.companion() != null)) {
            ArrayNode array = out.putArray("_" + name);
            values.forEach(v -> array.add(v.companion() == null ? NODES.nullNode() : v.companion()));
        }
    }

    /** One value as the target element holds it, or {@code null} when it does not fit there. */
    private Converted value(JsonNode value, JsonNode companion, Element se, String stype, Element te, String ttype) {
        boolean primitive = ReleaseShapes.primitive(stype);
        if (primitive != ReleaseShapes.primitive(ttype)) {
            return note(value, companion, stype, ttype);
        }
        if (primitive) {
            JsonNode converted = null;
            if (value != null) {
                converted = primitive(value, stype, ttype);
                if (converted == null) {
                    return null;
                }
            }
            JsonNode beside = companion == null ? null : beside(companion);
            return converted != null && converted.isString() && se.binding() != null && te.binding() != null
                    ? code(converted.asString(), beside, se, te)
                    : new Converted(converted, beside);
        }
        if (!(value instanceof ObjectNode object)) {
            throw new ConversionException(se.path() + " is not an object");
        }
        Type sg = se.group();
        Type tg = te.group();
        if (sg != null || tg != null) {
            return sg == null || tg == null ? null : new Converted(object(object, sg, tg), null);
        }
        if (resourceType(from, stype)) {
            return resourceType(to, ttype) ? new Converted(nested.apply(object), null) : null;
        }
        if (stype.equals(ttype) || (QUANTITIES.contains(stype) && QUANTITIES.contains(ttype))) {
            Type st = from.type(stype);
            Type tt = to.type(ttype);
            if (st == null || tt == null) {
                return null;
            }
            return new Converted(stype.equals("Extension") ? extension(object) : object(object, st, tt), null);
        }
        JsonNode adapted = adapted(object, stype, ttype);
        if (adapted == null) {
            adapted = wrapped(object, stype, ttype);
        }
        return adapted == null ? null : new Converted(adapted, null);
    }

    /**
     * A code both releases bind to a value set, as the target release has it. Where HL7's map gives
     * another code, that code is written and the one that was there is kept beside it, in the
     * cross-version extension for the element; on the way home that extension gives the code back,
     * as long as the code beside it is still the one the map leads to. A code the target release
     * has none for does not fit: the caller then carries it in the element itself.
     */
    private Converted code(String code, JsonNode beside, Element se, Element te) {
        String kept = homeUrl + te.path();
        if (beside instanceof ObjectNode object && object.get("extension") instanceof ArrayNode extensions) {
            for (int i = 0; i < extensions.size(); i++) {
                JsonNode extension = extensions.get(i);
                JsonNode original = extension.get("valueCode");
                if (extension.size() == 2
                        && kept.equals(extension.path("url").asString(""))
                        && original != null
                        && original.isString()
                        && codesBack
                                .mapped(te.binding(), se.binding(), original.asString())
                                .code()
                                .equals(code)) {
                    extensions.remove(i);
                    if (extensions.isEmpty()) {
                        object.remove("extension");
                    }
                    return new Converted(original, object.isEmpty() ? null : object);
                }
            }
        }
        CodeMaps.Mapped mapped = codesThere.mapped(se.binding(), te.binding(), code);
        if (mapped.standing() == CodeMaps.Standing.NONE) {
            return null;
        }
        if (mapped.code().equals(code)) {
            return new Converted(NODES.stringNode(code), beside);
        }
        ObjectNode object = beside instanceof ObjectNode already ? already : NODES.objectNode();
        (object.get("extension") instanceof ArrayNode extensions ? extensions : object.putArray("extension"))
                .addObject()
                .put("url", carriedUrl + se.path())
                .put("valueCode", code);
        report.approximated(
                se.path(),
                code + " is " + mapped.code() + " in " + to.release()
                        + (mapped.standing() == CodeMaps.Standing.SAME ? "" : ", the nearest code it has"));
        return new Converted(NODES.stringNode(mapped.code()), object);
    }

    /** What stands beside a primitive ({@code _status}): an element with an id and extensions. */
    private JsonNode beside(JsonNode companion) {
        if (!(companion instanceof ObjectNode object)) {
            throw new ConversionException("What stands beside a primitive is not an object: " + companion);
        }
        return object(object, from.type("Element"), to.type("Element"));
    }

    private static boolean resourceType(ReleaseShapes shapes, String type) {
        Type known = shapes.type(type);
        return type.equals("Resource") || type.equals("DomainResource") || (known != null && known.resource());
    }

    /**
     * A value of one type as a value of another that holds no less: a {@code Coding} in a {@code
     * CodeableConcept}, a {@code CodeableConcept} or a {@code Reference} in a {@code
     * CodeableReference} — and out of it again when the wrapping is all there is.
     */
    private JsonNode adapted(ObjectNode value, String stype, String ttype) {
        if (stype.equals("Coding") && ttype.equals("CodeableConcept")) {
            ObjectNode concept = NODES.objectNode();
            concept.putArray("coding").add(same(value, "Coding"));
            return concept;
        }
        if (stype.equals("CodeableConcept") && ttype.equals("Coding")) {
            JsonNode coding = value.get("coding");
            return value.size() == 1 && coding != null && coding.size() == 1 && coding.get(0) instanceof ObjectNode one
                    ? same(one, "Coding")
                    : null;
        }
        return null;
    }

    /** Text as the {@code Annotation} that says no more than it, and such an annotation as its text. */
    private Converted note(JsonNode value, JsonNode companion, String stype, String ttype) {
        boolean text = stype.equals("string") || stype.equals("markdown");
        if (text && ttype.equals("Annotation")) {
            ObjectNode annotation = NODES.objectNode();
            if (value != null) {
                annotation.set("text", value);
            }
            if (companion != null) {
                annotation.set("_text", beside(companion));
            }
            return new Converted(annotation, null);
        }
        if (stype.equals("Annotation")
                && (ttype.equals("string") || ttype.equals("markdown"))
                && value instanceof ObjectNode annotation) {
            JsonNode said = annotation.get("text");
            JsonNode beside = annotation.get("_text");
            if (annotation.size() == (said == null ? 0 : 1) + (beside == null ? 0 : 1) && !annotation.isEmpty()) {
                return new Converted(said, beside == null ? null : beside(beside));
            }
        }
        return null;
    }

    private JsonNode wrapped(ObjectNode value, String stype, String ttype) {
        if (ttype.equals("CodeableReference") && (stype.equals("CodeableConcept") || stype.equals("Reference"))) {
            ObjectNode wrapped = NODES.objectNode();
            wrapped.set(stype.equals("Reference") ? "reference" : "concept", same(value, stype));
            return wrapped;
        }
        if (stype.equals("CodeableReference") && (ttype.equals("CodeableConcept") || ttype.equals("Reference"))) {
            JsonNode part = value.get(ttype.equals("Reference") ? "reference" : "concept");
            return value.size() == 1 && part instanceof ObjectNode one ? same(one, ttype) : null;
        }
        return null;
    }

    private ObjectNode same(ObjectNode value, String type) {
        return object(value, from.type(type), to.type(type));
    }

    /** How JSON writes a primitive type. */
    private enum Written {
        BOOLEAN,
        INTEGER,
        DECIMAL,
        /** An {@code integer64}: digits, in a string. */
        DIGITS,
        TEXT
    }

    private static Written written(String type) {
        return switch (type) {
            case "boolean" -> Written.BOOLEAN;
            case "integer", "unsignedInt", "positiveInt" -> Written.INTEGER;
            case "decimal" -> Written.DECIMAL;
            case "integer64" -> Written.DIGITS;
            default -> Written.TEXT;
        };
    }

    /** A primitive of one type as one of another, or {@code null} when the other cannot hold it. */
    private static JsonNode primitive(JsonNode value, String stype, String ttype) {
        Written is = written(stype);
        Written wanted = written(ttype);
        if (is == Written.TEXT && wanted == Written.TEXT) {
            return stype.equals(ttype) || (value.isString() && allows(ttype, value.asString())) ? value : null;
        }
        if (is == wanted || (is == Written.INTEGER && wanted == Written.DECIMAL)) {
            return value;
        }
        if (is == Written.DECIMAL && wanted == Written.INTEGER) {
            return value.isIntegralNumber() ? value : null;
        }
        if (is == Written.INTEGER && wanted == Written.DIGITS) {
            return value.isIntegralNumber() ? NODES.stringNode(value.asString()) : null;
        }
        if (is == Written.DIGITS && wanted == Written.INTEGER && value.isString()) {
            try {
                BigInteger number = new BigInteger(value.asString());
                // "007" and "+7" are 7 on the way back, which is not what was sent.
                return number.toString().equals(value.asString()) ? NODES.numberNode(number) : null;
            } catch (NumberFormatException notDigits) {
                return null;
            }
        }
        return null;
    }

    private static final String DATE = "\\d{4}(-\\d{2}(-\\d{2})?)?";
    private static final String CLOCK = "\\d{2}:\\d{2}:\\d{2}(\\.\\d+)?";
    private static final String ZONE = "(Z|[+-]\\d{2}:\\d{2})";

    /** What a value of each type of date and time looks like. */
    private static final Map<String, java.util.regex.Pattern> ALLOWED = Map.of(
            "date", java.util.regex.Pattern.compile(DATE),
            "dateTime", java.util.regex.Pattern.compile("\\d{4}(-\\d{2}(-\\d{2}(T" + CLOCK + ZONE + ")?)?)?"),
            "instant", java.util.regex.Pattern.compile("\\d{4}-\\d{2}-\\d{2}T" + CLOCK + ZONE),
            "time", java.util.regex.Pattern.compile(CLOCK));

    /**
     * Whether text may be written into an element of {@code type} that came from an element of
     * another type. For a date or a time it has to be one that type allows: a {@code dateTime}
     * with a time of day is carried and not written into a {@code date}, and a {@code date} that
     * went into a {@code dateTime} comes back out of it, because it still is a date.
     *
     * <p>The other text types are not checked ({@code string} into {@code id}, {@code uri} into
     * {@code canonical}). Checking them cannot be made exact: HL7's own definitions hold element
     * ids that the {@code id} type does not allow, and such a value, once in a {@code string},
     * could not come back.
     */
    private static boolean allows(String type, String text) {
        java.util.regex.Pattern pattern = ALLOWED.get(type);
        return pattern == null || pattern.matcher(text).matches();
    }

    // ---------------------------------------------------------------------------------------
    // Carrying an element as an extension
    // ---------------------------------------------------------------------------------------

    /** Whether an extension of {@code in} can have a value of the primitive type {@code type}. */
    private static boolean valuedPrimitive(ReleaseShapes in, String type) {
        return in.type("Extension").slot("value" + ReleaseShapes.capitalised(type)) != null;
    }

    /**
     * A primitive as sub-extensions: its type named, and its value as text. The form for a
     * primitive type an extension of the target release cannot have as a value.
     */
    private ArrayNode named(String type, JsonNode value, JsonNode companion) {
        ArrayNode subs = NODES.arrayNode();
        subs.addObject().put("url", Conversions.DATATYPE).put("valueString", type);
        ObjectNode sub = subs.addObject().put("url", "value");
        if (value != null) {
            sub.set("valueString", value.isString() ? value : text(value));
        }
        if (companion != null) {
            sub.set("_valueString", beside(companion));
        }
        return subs;
    }

    /** The inverse of {@link #named}: the value and what stands beside it, or {@code null} when it is another form. */
    private Decoded unnamed(JsonNode subs, String type) {
        JsonNode value = null;
        JsonNode companion = null;
        boolean found = false;
        for (JsonNode sub : subs) {
            String url = sub.path("url").asString("");
            if (url.equals(Conversions.DATATYPE)) {
                continue;
            }
            if (!url.equals("value") || found) {
                return null;
            }
            found = true;
            for (Map.Entry<String, JsonNode> member : sub.properties()) {
                switch (member.getKey()) {
                    case "url" -> {}
                    case "valueString" -> value = member.getValue();
                    case "_valueString" -> companion = member.getValue();
                    default -> {
                        return null;
                    }
                }
            }
        }
        if (value != null && written(type) != Written.TEXT && written(type) != Written.DIGITS) {
            value = untext(value, type);
            if (value == null) {
                return null;
            }
        }
        return new Decoded(type, value, companion == null ? null : beside(companion));
    }

    /** Whether an extension of {@code in} can have a value of the complex type {@code type}. */
    private static boolean valued(ReleaseShapes in, String type) {
        return in.type(type) != null && in.type("Extension").slot("value" + ReleaseShapes.capitalised(type)) != null;
    }

    /**
     * Writes one value of {@code element} into {@code extension}, which has its url: as the value
     * when the target release can have such a value, as sub-extensions otherwise.
     */
    private void encode(ObjectNode extension, JsonNode value, JsonNode companion, Element element, String type) {
        if (ReleaseShapes.primitive(type)) {
            if (!valuedPrimitive(to, type)) {
                // A primitive the target release cannot have as a value (R5's integer64 in R4): as
                // text, with the type named, so that the way back does not take it for a string.
                extension.set("extension", named(type, value, companion));
                return;
            }
            String key = "value" + ReleaseShapes.capitalised(type);
            if (value != null) {
                extension.set(key, value);
            }
            if (companion != null) {
                extension.set("_" + key, beside(companion));
            }
            return;
        }
        if (!(value instanceof ObjectNode object)) {
            throw new ConversionException(element.path() + " is not an object");
        }
        Type shape = element.group() != null ? element.group() : from.type(type);
        if (element.group() == null && valued(to, type) && shape != null) {
            extension.set(
                    "value" + ReleaseShapes.capitalised(type),
                    type.equals("Extension") ? extension(object) : object(object, shape, to.type(type)));
            return;
        }
        if (shape == null || resourceType(from, type)) {
            report.dropped(element.path(), "a " + type + " cannot be carried in an extension");
            return;
        }
        parts(extension, object, shape, element.group() == null ? type : null);
    }

    /**
     * Writes {@code value} into {@code extension} as sub-extensions: the datatype's name when it
     * is one, then a sub-extension per child, named as the child.
     */
    private void parts(ObjectNode extension, ObjectNode value, Type shape, String datatype) {
        ArrayNode subs = NODES.arrayNode();
        if (datatype != null) {
            subs.addObject().put("url", Conversions.DATATYPE).put("valueString", datatype);
        }
        for (Map.Entry<String, JsonNode> member : value.properties()) {
            String property = member.getKey();
            if (property.equals("id")) {
                extension.set("id", member.getValue());
                continue;
            }
            if (property.equals("extension") || property.equals("modifierExtension")) {
                if (!member.getValue().isArray()) {
                    throw new ConversionException(shape.name() + "." + property + " is not a list");
                }
            }
            if (property.equals("_id")) {
                report.dropped(shape.name() + ".id", "what stands beside an id has no place in an extension");
                continue;
            }
            if (property.equals("extension")) {
                member.getValue().forEach(e -> subs.add(e instanceof ObjectNode o ? extension(o) : e));
                continue;
            }
            if (property.equals("modifierExtension")) {
                for (JsonNode modifier : member.getValue()) {
                    ObjectNode wrapped = subs.addObject().put("url", "modifierExtension");
                    wrapped.putArray("extension").add(modifier instanceof ObjectNode o ? extension(o) : modifier);
                }
                continue;
            }
            boolean companionOnly = property.startsWith("_");
            if (companionOnly && value.has(property.substring(1))) {
                continue;
            }
            String name = companionOnly ? property.substring(1) : property;
            Slot child = shape.slot(name);
            if (child == null) {
                report.dropped(shape.name() + "." + name, from.release() + " has no such element");
                continue;
            }
            List<JsonNode> values = items(companionOnly ? null : member.getValue());
            List<JsonNode> companions = items(value.get("_" + name));
            for (int i = 0; i < Math.max(values.size(), companions.size()); i++) {
                ObjectNode sub = subs.addObject().put("url", child.element().name());
                encode(sub, at(values, i), at(companions, i), child.element(), child.type());
            }
        }
        if (!subs.isEmpty()) {
            extension.set("extension", subs);
        }
    }

    // ---------------------------------------------------------------------------------------
    // Extensions, and the way home
    // ---------------------------------------------------------------------------------------

    /**
     * The extensions of one object: those that carry an element of the release being converted to
     * are put back as the element, the others converted and kept.
     */
    private void extensions(JsonNode list, String property, Type tt, ObjectNode out) {
        if (list == null) {
            return;
        }
        if (!list.isArray()) {
            throw new ConversionException(tt.name() + "." + property + " is not a list");
        }
        ArrayNode kept = NODES.arrayNode();
        String prefix = homeUrl + tt.name() + ".";
        for (JsonNode item : list) {
            if (!(item instanceof ObjectNode extension)) {
                kept.add(item);
                continue;
            }
            String url = extension.path("url").asString("");
            Element home = url.startsWith(prefix) ? tt.element(url.substring(prefix.length())) : null;
            if (home != null && !home.types().contains("Extension")) {
                Decoded decoded = decode(extension, home);
                if (decoded != null && place(out, home, decoded)) {
                    continue;
                }
            }
            kept.add(extension(extension));
        }
        if (!kept.isEmpty()) {
            out.set(property, kept);
        }
    }

    /**
     * An extension that carries no element of the release being converted to. One special case
     * each way: a value of a type the target release has not becomes sub-extensions with the
     * datatype named, and such sub-extensions become the value again where the target has the type.
     */
    private ObjectNode extension(ObjectNode extension) {
        Type shape = from.type("Extension");
        Type target = to.type("Extension");
        for (Map.Entry<String, JsonNode> member : extension.properties()) {
            String property = member.getKey();
            Slot slot = property.startsWith("value") ? shape.slot(property) : null;
            if (slot == null || target.slot(property) != null && (primitive(slot) || to.type(slot.type()) != null)) {
                continue;
            }
            // A value the target release cannot have.
            ObjectNode out = NODES.objectNode();
            out.set("url", extension.get("url"));
            if (extension.has("id")) {
                out.set("id", extension.get("id"));
            }
            ObjectNode holder = NODES.objectNode();
            if (primitive(slot)) {
                holder.set("extension", named(slot.type(), member.getValue(), extension.get("_" + property)));
            } else if (member.getValue() instanceof ObjectNode value && from.type(slot.type()) != null) {
                parts(holder, value, from.type(slot.type()), slot.type());
                if (holder.has("id")) {
                    // The extension's own id is where an id could go, and it is the extension's.
                    report.dropped(
                            "Extension." + property + ".id",
                            "an extension that stands for a " + slot.type() + " has no place for the value's id");
                }
            } else {
                throw new ConversionException("Extension." + property + " is not a " + slot.type());
            }
            ArrayNode subs = out.putArray("extension");
            holder.path("extension").forEach(subs::add);
            if (extension.get("extension") instanceof ArrayNode own) {
                own.forEach(e -> subs.add(e instanceof ObjectNode o ? extension(o) : e));
            }
            report.carried(
                    "Extension." + property,
                    "as sub-extensions of " + out.path("url").asString(""));
            return out;
        }
        ObjectNode valued = revalued(extension, target);
        return valued != null ? valued : object(extension, shape, target);
    }

    private static boolean primitive(Slot slot) {
        return ReleaseShapes.primitive(slot.type());
    }

    /**
     * The way back of the special case of {@link #extension}: sub-extensions that name a datatype
     * the target release has, in an extension the source release could not have given that value.
     */
    private ObjectNode revalued(ObjectNode extension, Type target) {
        if (!(extension.get("extension") instanceof ArrayNode subs) || hasValue(extension)) {
            return null;
        }
        String datatype = null;
        for (JsonNode sub : subs) {
            if (Conversions.DATATYPE.equals(sub.path("url").asString(""))) {
                datatype = sub.path("valueString").asString("");
            }
        }
        if (datatype == null || datatype.isEmpty()) {
            return null;
        }
        String property = "value" + ReleaseShapes.capitalised(datatype);
        Slot slot = target.slot(property);
        boolean primitive = ReleaseShapes.primitive(datatype);
        if (slot == null
                || (!primitive && to.type(datatype) == null)
                || (from.type("Extension").slot(property) != null && (primitive || from.type(datatype) != null))) {
            return null; // not a type the target can have as a value, or one the source could: not ours
        }
        ObjectNode out = NODES.objectNode();
        out.set("url", extension.get("url"));
        if (extension.has("id")) {
            out.set("id", extension.get("id"));
        }
        if (primitive) {
            Decoded decoded = unnamed(subs, datatype);
            if (decoded == null) {
                return null;
            }
            if (decoded.value() != null) {
                out.set(property, decoded.value());
            }
            if (decoded.companion() != null) {
                out.set("_" + property, decoded.companion());
            }
            return out;
        }
        // The value's parts are the sub-extensions named as its elements; what else there is —
        // extensions with a url of their own — was the value's too.
        ObjectNode stripped = NODES.objectNode();
        stripped.set("extension", subs);
        Decoded decoded = whole(stripped, to.type(datatype), datatype, false);
        if (decoded == null) {
            return null;
        }
        out.set(property, decoded.value());
        return out;
    }

    private static boolean hasValue(ObjectNode extension) {
        for (String property : extension.propertyNames()) {
            if (property.startsWith("value") || property.startsWith("_value")) {
                return true;
            }
        }
        return false;
    }

    /** An element read back out of an extension: the type it has, its value, and what stands beside a primitive. */
    private record Decoded(String type, JsonNode value, JsonNode companion) {}

    /**
     * The value of {@code element} that {@code extension} carries, when it is in exactly the form
     * {@link #encode} writes; {@code null} otherwise, and the extension then stays an extension.
     */
    private Decoded decode(ObjectNode extension, Element element) {
        String valueKey = null;
        String companionKey = null;
        for (String property : extension.propertyNames()) {
            if (property.startsWith("value") && valueKey == null) {
                valueKey = property;
            } else if (property.startsWith("_value") && companionKey == null) {
                companionKey = property;
            } else if (!property.equals("url") && !property.equals("id") && !property.equals("extension")) {
                return null;
            }
        }
        if (valueKey == null && companionKey == null) {
            if (element.group() != null) {
                return whole(extension, element.group(), null, true);
            }
            String datatype = null;
            for (JsonNode sub : extension.path("extension")) {
                if (Conversions.DATATYPE.equals(sub.path("url").asString(""))) {
                    datatype = sub.path("valueString").asString("");
                }
            }
            // Sub-extensions stand for a value only where the value itself could not be given.
            if (datatype == null || !element.types().contains(datatype)) {
                return null;
            }
            if (ReleaseShapes.primitive(datatype)) {
                return extension.has("id") || valuedPrimitive(from, datatype)
                        ? null
                        : unnamed(extension.path("extension"), datatype);
            }
            if (to.type(datatype) == null || valued(from, datatype)) {
                return null;
            }
            return whole(extension, to.type(datatype), datatype, true);
        }
        if (extension.has("id") || extension.has("extension") || element.group() != null) {
            return null;
        }
        if (valueKey != null && companionKey != null && !companionKey.equals("_" + valueKey)) {
            return null;
        }
        String carried = (valueKey != null ? valueKey : companionKey.substring(1)).substring("value".length());
        String type = null;
        for (String candidate : element.types()) {
            if (ReleaseShapes.capitalised(candidate).equals(carried)) {
                type = candidate;
            }
        }
        if (type == null) {
            return null;
        }
        if (ReleaseShapes.primitive(type)) {
            JsonNode value = valueKey == null ? null : extension.get(valueKey);
            JsonNode companion = companionKey == null ? null : extension.get(companionKey);
            return new Decoded(type, value, companion == null ? null : beside(companion));
        }
        if (!valued(from, type) || !(extension.get(valueKey) instanceof ObjectNode value) || to.type(type) == null) {
            return null;
        }
        return new Decoded(
                type,
                type.equals("Extension") ? extension(value) : object(value, from.type(type), to.type(type)),
                null);
    }

    /**
     * An object of {@code shape} put together from the sub-extensions of {@code extension}: the
     * inverse of {@link #parts}.
     *
     * @param ownId whether the extension's id is the object's
     */
    private Decoded whole(ObjectNode extension, Type shape, String datatype, boolean ownId) {
        ObjectNode object = NODES.objectNode();
        if (ownId && extension.has("id")) {
            object.set("id", extension.get("id"));
        }
        for (JsonNode item : extension.path("extension")) {
            if (!(item instanceof ObjectNode sub)) {
                return null;
            }
            String url = sub.path("url").asString("");
            if (url.equals(Conversions.DATATYPE)) {
                continue;
            }
            if (url.equals("modifierExtension")) {
                if (sub.size() != 2
                        || !(sub.get("extension") instanceof ArrayNode inner)
                        || inner.size() != 1
                        || !(inner.get(0) instanceof ObjectNode modifier)
                        || shape.element("modifierExtension") == null) {
                    return null;
                }
                (object.has("modifierExtension")
                                ? (ArrayNode) object.get("modifierExtension")
                                : object.putArray("modifierExtension"))
                        .add(extension(modifier));
                continue;
            }
            if (url.indexOf(':') >= 0 || url.indexOf('/') >= 0) {
                (object.has("extension") ? (ArrayNode) object.get("extension") : object.putArray("extension"))
                        .add(extension(sub));
                continue;
            }
            Element child = shape.element(url);
            if (child == null) {
                return null;
            }
            Decoded decoded = decode(sub, child);
            if (decoded == null || !place(object, child, decoded)) {
                return null;
            }
        }
        return new Decoded(datatype != null ? datatype : "BackboneElement", object, null);
    }

    /** Puts a decoded value where its element is; {@code false} when a value is already there. */
    private static boolean place(ObjectNode object, Element element, Decoded decoded) {
        String name = element.jsonName(decoded.type());
        if (!element.list()) {
            for (String type : element.types()) {
                String taken = element.jsonName(type);
                if (object.has(taken) || object.has("_" + taken)) {
                    return false;
                }
            }
            if (decoded.value() != null) {
                object.set(name, decoded.value());
            }
            if (decoded.companion() != null) {
                object.set("_" + name, decoded.companion());
            }
            return true;
        }
        JsonNode values = object.get(name);
        JsonNode companions = object.get("_" + name);
        if ((values != null && !values.isArray()) || (companions != null && !companions.isArray())) {
            return false;
        }
        int index = Math.max(values == null ? 0 : values.size(), companions == null ? 0 : companions.size());
        if (decoded.value() != null || values != null) {
            padded(object, name, index).add(decoded.value() == null ? NODES.nullNode() : decoded.value());
        }
        if (decoded.companion() != null || companions != null) {
            padded(object, "_" + name, index).add(decoded.companion() == null ? NODES.nullNode() : decoded.companion());
        }
        return true;
    }

    private static ArrayNode padded(ObjectNode object, String name, int length) {
        ArrayNode array = object.has(name) ? (ArrayNode) object.get(name) : object.putArray(name);
        while (array.size() < length) {
            array.addNull();
        }
        return array;
    }

    // ---------------------------------------------------------------------------------------
    // Small things
    // ---------------------------------------------------------------------------------------

    /** The values of an element as a list: its items when JSON has an array, itself otherwise, none for none. */
    private static List<JsonNode> items(JsonNode value) {
        List<JsonNode> items = new ArrayList<>();
        if (value == null) {
            return items;
        }
        if (value.isArray()) {
            value.forEach(items::add);
        } else {
            items.add(value);
        }
        return items;
    }

    /** The item at {@code index}, or {@code null} when there is none or JSON has {@code null} there. */
    private static JsonNode at(List<JsonNode> items, int index) {
        JsonNode item = index < items.size() ? items.get(index) : null;
        return item == null || item.isNull() ? null : item;
    }

    private static JsonNode text(JsonNode value) {
        return NODES.stringNode(value.asString());
    }

    /** A number or a boolean read back from the text it was carried as, or {@code null}. */
    private static JsonNode untext(JsonNode value, String type) {
        if (!value.isString()) {
            return null;
        }
        String text = value.asString();
        try {
            return switch (written(type)) {
                case BOOLEAN ->
                    text.equals("true") || text.equals("false") ? NODES.booleanNode(text.equals("true")) : null;
                case INTEGER -> NODES.numberNode(new BigInteger(text));
                case DECIMAL -> NODES.numberNode(new java.math.BigDecimal(text));
                default -> value;
            };
        } catch (NumberFormatException notANumber) {
            return null;
        }
    }
}
