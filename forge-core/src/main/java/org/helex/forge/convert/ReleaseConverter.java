package org.helex.forge.convert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.registry.ForgeVersionRegistry;
import org.helex.forge.resource.Encounter;
import org.helex.forge.resource.Patient;
import org.helex.forge.resource.Resource;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.cfg.JsonNodeFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

/**
 * Converts a resource to another FHIR release, between Forge classes.
 *
 * <pre>
 * Resource r4 = ForgeMapper.readResource(json, FhirVersion.R4);                    // an Encounter.R4
 * Resource r5 = ReleaseConverter.convert(r4, FhirVersion.R4, FhirVersion.R5);      // an Encounter
 * </pre>
 *
 * <p>Every resource type both releases have is converted: by the converter written for it where
 * there is one ({@code Patient}, {@code Encounter}), by the shapes of the two releases otherwise
 * ({@link StructuralConverter}). A type the other release has not is refused by name. A resource is
 * never passed through: a datatype class serves both releases, and a resource handed on unchanged
 * would look converted. That is also why the release a resource <em>is of</em> is said by the
 * caller and checked against its class: a {@code Location} is the R5 shape, and is not converted
 * as R4 because someone says so.
 *
 * <p>R5 and R6 are converted by their shapes alone: HL7 publishes no maps between them, so no
 * element is known to be renamed, and an element of one that the other has not is carried in an
 * extension ({@code http://hl7.org/fhir/6.0/StructureDefinition/extension-…} for R6's). Between R4
 * and R6 a resource goes through R5, and the report holds both steps.
 *
 * <p>The result shares nothing with what was given: a converter works on a copy, made by writing
 * the resource out and reading it again. A consumer's own subclass of a Forge resource is therefore
 * converted as the Forge resource it extends, without the fields it added.
 */
public final class ReleaseConverter {

    private ReleaseConverter() {}

    /** As {@link #convert(Resource, FhirVersion, FhirVersion, ConversionReport)}, for a caller that does not read the report. */
    public static Resource convert(Resource resource, FhirVersion source, FhirVersion target) {
        return convert(resource, source, target, new ConversionReport());
    }

    /**
     * @param source the release {@code resource} is of — the one it was read as
     * @param report filled with what became of every element that has no place of its own in {@code
     *     target}
     * @return the resource as {@code target} has it; a copy when {@code source} is {@code target}
     * @throws ConversionException when Forge has no converter for the type between the two releases,
     *     for the resource or for one contained in it — which includes a resource of {@code source}
     *     that is held in a class of another release — or when {@code report} refuses a loss
     */
    public static Resource convert(Resource resource, FhirVersion source, FhirVersion target, ConversionReport report) {
        requireHeld(resource, source);
        if (source == target) {
            return Conversions.copy(resource);
        }
        if (throughR5(source, target)) {
            return convert(convert(resource, source, FhirVersion.R5, report), FhirVersion.R5, target, report);
        }
        if (source == FhirVersion.R4 && target == FhirVersion.R5) {
            if (resource instanceof Patient.R4 patient) {
                return PatientR4R5.toR5(patient, report);
            }
            if (resource instanceof Encounter.R4 encounter) {
                return EncounterR4R5.toR5(encounter, report);
            }
        }
        if (source == FhirVersion.R5 && target == FhirVersion.R4 && releaseOf(resource) == FhirVersion.R5) {
            if (resource instanceof Patient.R5 patient) {
                return PatientR4R5.toR4(patient, report);
            }
            if (resource instanceof Encounter.R5 encounter) {
                return EncounterR4R5.toR4(encounter, report);
            }
        }
        return throughShapes(resource, source, target, report);
    }

    /**
     * Converts a resource given as JSON, and gives JSON back: for a caller that holds no Forge
     * object and wants none — a server that passes a resource on. Nothing here is limited by what
     * a Forge class holds, except for the types with a converter written for them ({@code Patient},
     * {@code Encounter}), which are read into their classes.
     *
     * @param json a resource of {@code source} in FHIR wire form
     * @return the resource as {@code target} has it, in wire form
     * @throws ConversionException when {@code json} is not a resource, one of the two releases has
     *     no such type, or {@code report} refuses a loss
     */
    public static String convert(String json, FhirVersion source, FhirVersion target, ConversionReport report) {
        JsonNode tree;
        try {
            tree = TREES.readTree(json);
        } catch (JacksonException e) {
            throw new ConversionException("Not JSON: " + e.getOriginalMessage());
        }
        if (!(tree instanceof ObjectNode resource)
                || !resource.path("resourceType").isString()) {
            throw new ConversionException("Not a resource: it has no resourceType");
        }
        return TREES.writeValueAsString(source == target ? resource : tree(resource, source, target, report));
    }

    /** Reads and writes trees as they are: a decimal keeps its digits. */
    private static final JsonMapper TREES = JsonMapper.builder()
            .enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
            .enable(DeserializationFeature.USE_BIG_INTEGER_FOR_INTS)
            .disable(JsonNodeFeature.STRIP_TRAILING_BIGDECIMAL_ZEROES)
            .build();

    /** The types converted by a class written for them, in both directions. */
    private static final Set<String> WRITTEN = Set.of("Patient", "Encounter");

    /**
     * One resource as a tree, converted: by the converter written for its type where there is one,
     * by the shapes of the two releases otherwise — and the resources inside it the same way.
     */
    private static ObjectNode tree(
            ObjectNode resource, FhirVersion source, FhirVersion target, ConversionReport report) {
        if (throughR5(source, target)) {
            return tree(tree(resource, source, FhirVersion.R5, report), FhirVersion.R5, target, report);
        }
        if (r4AndR5(source, target)
                && WRITTEN.contains(resource.path("resourceType").asString(""))) {
            // These go through their classes. What a class does not hold of what was given is said,
            // as it is for the result of any other type.
            Resource read = read(TREES.writeValueAsString(resource), source, resource);
            unheld(resource, read, source, report);
            return (ObjectNode) TREES.readTree(ForgeMapper.writeResource(convert(read, source, target, report)));
        }
        return StructuralConverter.convert(
                resource, source, target, report, inner -> tree(inner, source, target, report));
    }

    /**
     * A resource of a type with no converter of its own: written out, converted as a tree by the
     * shapes of the two releases, and read into the class of the target release. What that class
     * does not hold is not passed over in silence: each such element is a line of the report.
     */
    private static Resource throughShapes(
            Resource resource, FhirVersion source, FhirVersion target, ConversionReport report) {
        ObjectNode before = (ObjectNode) TREES.readTree(ForgeMapper.writeResource(resource));
        ObjectNode converted = StructuralConverter.convert(
                before, source, target, report, inner -> tree(inner, source, target, report));
        Resource result = read(TREES.writeValueAsString(converted), target, converted);
        unheld(converted, result, target, report);
        return result;
    }

    /** A {@code DROPPED} line for every element of {@code given} that the class it was read into does not hold. */
    private static void unheld(ObjectNode given, Resource read, FhirVersion release, ConversionReport report) {
        JsonNode held = TREES.readTree(ForgeMapper.writeResource(read));
        List<String> lost = new ArrayList<>();
        lost(given, held, given.path("resourceType").asString(""), lost);
        for (String path : lost) {
            report.dropped(
                    path,
                    "Forge's class for it in " + release + " (" + className(read.getClass())
                            + ") does not hold it as it is");
        }
    }

    private static Resource read(String json, FhirVersion release, ObjectNode tree) {
        try {
            return ForgeMapper.readResource(json, release);
        } catch (RuntimeException e) {
            throw new ConversionException("Forge's classes cannot hold this "
                    + tree.path("resourceType").asString("resource") + " of " + release + ": " + e.getMessage());
        }
    }

    /** The elements of {@code wanted} that {@code held} has not, or has otherwise; each path once. */
    private static void lost(JsonNode wanted, JsonNode held, String path, List<String> found) {
        if (wanted.isObject() && held != null && held.isObject()) {
            for (Map.Entry<String, JsonNode> member : wanted.properties()) {
                lost(member.getValue(), held.get(member.getKey()), path + "." + member.getKey(), found);
            }
        } else if (wanted.isArray() && held != null && held.isArray() && wanted.size() == held.size()) {
            for (int i = 0; i < wanted.size(); i++) {
                lost(wanted.get(i), held.get(i), path, found);
            }
        } else if (!wanted.equals(held) && !found.contains(path)) {
            found.add(path);
        }
    }

    /**
     * Refuses a resource that cannot be of {@code source}: one held in the class of another release
     * where the type has a class for {@code source}, here or among what it contains. An {@code
     * Encounter} is not an R4 Encounter, and an {@code Encounter.R4} not an R5 one. A type the
     * release has no class for (R5's {@code ActorDefinition} given as R4) may be held in the type's
     * own class; the conversion then refuses it for what it is, a type that release has not.
     */
    private static void requireHeld(Resource resource, FhirVersion source) {
        Class<?> expected = null;
        for (Class<?> c = resource.getClass(); c != null && expected == null; c = c.getSuperclass()) {
            Class<?> type = ForgeVersionRegistry.releaseOf(c) != null ? c.getEnclosingClass() : c;
            expected = ForgeVersionRegistry.releaseClass(type, source);
        }
        boolean held = expected != null ? expected.isInstance(resource) : releaseOf(resource) == FhirVersion.R5;
        if (!held) {
            throw new ConversionException("A " + className(resource.getClass()) + " of " + typeOf(resource) + " is the "
                    + releaseOf(resource) + " shape, and was given as " + source);
        }
        if (resource instanceof org.helex.forge.resource.DomainResource domain && domain.getContained() != null) {
            for (Resource contained : domain.getContained()) {
                if (contained != null) {
                    requireHeld(contained, source);
                }
            }
        }
    }

    /** Whether {@link #convert} has a converter for this type between R4 and R5. */
    public static boolean converts(String resourceType) {
        return WRITTEN.contains(resourceType)
                || StructuralConverter.converts(resourceType, FhirVersion.R4, FhirVersion.R5)
                || StructuralConverter.converts(resourceType, FhirVersion.R5, FhirVersion.R4);
    }

    /**
     * Whether {@link #convert} converts this type from {@code source} to {@code target}. Between R4
     * and R6 a resource goes through R5, so the type must go both steps.
     */
    public static boolean converts(String resourceType, FhirVersion source, FhirVersion target) {
        if (source == target) {
            return true;
        }
        if (throughR5(source, target)) {
            return converts(resourceType, source, FhirVersion.R5)
                    && converts(
                            StructuralConverter.nameIn(FhirVersion.R5, source, resourceType), FhirVersion.R5, target);
        }
        return (r4AndR5(source, target) && WRITTEN.contains(resourceType))
                || StructuralConverter.converts(resourceType, source, target);
    }

    /** R4 and R5, either way: the pair HL7 maps, and the one with converters written by hand. */
    private static boolean r4AndR5(FhirVersion source, FhirVersion target) {
        return (source == FhirVersion.R4 && target == FhirVersion.R5)
                || (source == FhirVersion.R5 && target == FhirVersion.R4);
    }

    /** R4 and R6, either way: converted in two steps, through R5. */
    private static boolean throughR5(FhirVersion source, FhirVersion target) {
        return (source == FhirVersion.R4 && target == FhirVersion.R6)
                || (source == FhirVersion.R6 && target == FhirVersion.R4);
    }

    /**
     * The release a resource is of: the one its class is the release class of ({@code Encounter.R4},
     * or a subclass of one), and R5, the release Forge's own classes are of, otherwise.
     */
    public static FhirVersion releaseOf(Resource resource) {
        for (Class<?> c = resource.getClass(); c != null; c = c.getSuperclass()) {
            FhirVersion release = ForgeVersionRegistry.releaseOf(c);
            if (release != null) {
                return release;
            }
        }
        return FhirVersion.R5;
    }

    /** {@code Encounter.R5}: the class as code names it, where its simple name would be the release alone. */
    private static String className(Class<?> type) {
        Class<?> outer = type.getEnclosingClass();
        return outer == null ? type.getSimpleName() : className(outer) + "." + type.getSimpleName();
    }

    private static String typeOf(Resource resource) {
        Class<?> c = resource.getClass();
        return ForgeVersionRegistry.releaseOf(c) != null ? c.getEnclosingClass().getSimpleName() : c.getSimpleName();
    }
}
