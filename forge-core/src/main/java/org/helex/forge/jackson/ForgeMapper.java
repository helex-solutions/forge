package org.helex.forge.jackson;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.registry.ForgeVersionRegistry;
import org.helex.forge.resource.Resource;
import tools.jackson.core.JacksonException;
import tools.jackson.core.json.JsonWriteFeature;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.cfg.DateTimeFeature;
import tools.jackson.databind.cfg.EnumFeature;
import tools.jackson.databind.cfg.JsonNodeFeature;
import tools.jackson.databind.exc.UnrecognizedPropertyException;
import tools.jackson.databind.json.JsonMapper;

/**
 * Convenience wrapper around a Jackson 3 {@link JsonMapper} configured for Forge.
 *
 * <p>Registers {@link ForgeModule}, excludes empty/null values on serialization, writes dates as
 * text and ignores unknown properties ({@link #strict()} does not). java.time needs no module of its own: Jackson 3 has it built
 * in. Jackson 3 mappers are immutable, so a consumer that builds its own mapper applies the same
 * settings to the builder with {@link #configure(JsonMapper.Builder)} — a Spring Boot 4 {@code
 * JsonMapperBuilderCustomizer} is {@code ForgeMapper::configure} — or starts from {@code
 * ForgeMapper.instance().rebuild()}.
 *
 * <p>Two forms of a resource. {@link #toJson} / {@link #fromJson} are the <em>stored</em> form: no
 * {@code resourceType}, because the caller names the class (a JSONB column, a typed field).
 * {@link #writeResource} / {@link #readResource} are the <em>wire</em> form FHIR servers exchange:
 * {@code resourceType} first, and on read it — not the caller — decides the class. Resources nested
 * in a resource carry {@code resourceType} in both forms.
 */
public final class ForgeMapper {

    private static final JsonMapper INSTANCE = configure(JsonMapper.builder()).build();

    private static final JsonMapper STRICT = configure(JsonMapper.builder())
            .enable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .build();

    private ForgeMapper() {}

    public static JsonMapper instance() {
        return INSTANCE;
    }

    /**
     * {@link #instance()} with one difference: an element no field takes is an error, not passed
     * over. For a caller that must know a resource was read whole — a converter, a server that
     * writes back what it read. What stands beside a primitive ({@code _birthDate}) is not an
     * unknown element: {@link ForgeModule} reads it before this applies.
     *
     * <p>The default stays tolerant, as an application that stores what it understands wants it.
     */
    public static JsonMapper strict() {
        return STRICT;
    }

    /**
     * As {@link #readResource(String, FhirVersion)}, and fails when the resource has an element the
     * class it is read into has no field for, naming the element. {@code release} may be {@code
     * null} for the type's own class.
     *
     * @throws RuntimeException as {@link #readResource(String)}, and when an element would be lost
     */
    public static Resource readResourceStrict(String json, FhirVersion release) {
        try {
            return STRICT.readerFor(Resource.class)
                    .withAttribute(ForgeModule.FHIR_VERSION, release)
                    .readValue(json);
        } catch (UnrecognizedPropertyException e) {
            StringBuilder path = new StringBuilder();
            for (JacksonException.Reference step : e.getPath()) {
                if (step.getPropertyName() != null) {
                    path.append(path.isEmpty() ? "" : ".").append(step.getPropertyName());
                }
            }
            throw new RuntimeException(
                    "The resource is not read whole: Forge's "
                            + e.getReferringClass().getSimpleName() + " has no field for " + path,
                    e);
        } catch (JacksonException e) {
            throw new RuntimeException("Failed to deserialize JSON to a resource: " + e.getOriginalMessage(), e);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to deserialize JSON to a resource", e);
        }
    }

    /**
     * Applies Forge's settings to {@code builder} and returns it: registers {@link ForgeModule},
     * excludes empty values, ignores unknown properties — and pins every setting whose default
     * Jackson 3 changed and that touches what Forge reads or writes back to its Jackson 2 value, so
     * the JSON is byte for byte what Forge on Jackson 2 wrote:
     *
     * <ul>
     *   <li>{@link MapperFeature#SORT_PROPERTIES_ALPHABETICALLY} off: properties {@link
     *       ForgeElementOrder} does not place keep the order the class declares them in, not the
     *       alphabet's.
     *   <li>{@link MapperFeature#FIX_FIELD_NAME_UPPER_CASE_PREFIX} off: a field such as {@code xValue}
     *       keeps the property name its getter gives it.
     *   <li>{@link MapperFeature#USE_GETTERS_AS_SETTERS} and {@link
     *       MapperFeature#ALLOW_FINAL_FIELDS_AS_MUTATORS} on, {@link
     *       MapperFeature#ALLOW_VOID_VALUED_PROPERTIES} off, {@link MapperFeature#DEFAULT_VIEW_INCLUSION}
     *       on, {@link MapperFeature#DETECT_PARAMETER_NAMES} off: the same properties and creators are
     *       found on the same classes.
     *   <li>{@link EnumFeature#WRITE_ENUMS_USING_TO_STRING} and {@link
     *       EnumFeature#READ_ENUMS_USING_TO_STRING} off: an enum is written and read by its name.
     *   <li>{@link DateTimeFeature#WRITE_DATES_AS_TIMESTAMPS} off (as before, now the default) and
     *       {@link DateTimeFeature#WRITE_DURATIONS_AS_TIMESTAMPS} on, {@link
     *       DateTimeFeature#ONE_BASED_MONTHS} off.
     *   <li>{@link SerializationFeature#FAIL_ON_EMPTY_BEANS} on, {@link
     *       DeserializationFeature#FAIL_ON_NULL_FOR_PRIMITIVES} and {@link
     *       DeserializationFeature#FAIL_ON_TRAILING_TOKENS} off: what failed or was accepted still is.
     *   <li>{@link JsonNodeFeature#STRIP_TRAILING_BIGDECIMAL_ZEROES} on: a tree reads decimals as before.
     *   <li>{@link JsonWriteFeature#COMBINE_UNICODE_SURROGATES_IN_UTF8} off: a character outside the
     *       Basic Multilingual Plane is written to UTF-8 bytes as before.
     * </ul>
     *
     * <p>Replaces the Jackson 2 {@code ObjectMapper configure(ObjectMapper)}, which changed a mapper
     * in place: a Jackson 3 mapper cannot be changed once built.
     */
    public static JsonMapper.Builder configure(JsonMapper.Builder builder) {
        return builder.addModule(new ForgeModule())
                .changeDefaultPropertyInclusion(incl ->
                        JsonInclude.Value.construct(JsonInclude.Include.NON_EMPTY, JsonInclude.Include.NON_EMPTY))
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .disable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY)
                .disable(MapperFeature.FIX_FIELD_NAME_UPPER_CASE_PREFIX)
                .enable(MapperFeature.USE_GETTERS_AS_SETTERS)
                .enable(MapperFeature.ALLOW_FINAL_FIELDS_AS_MUTATORS)
                .disable(MapperFeature.ALLOW_VOID_VALUED_PROPERTIES)
                .enable(MapperFeature.DEFAULT_VIEW_INCLUSION)
                .disable(MapperFeature.DETECT_PARAMETER_NAMES)
                .disable(EnumFeature.WRITE_ENUMS_USING_TO_STRING)
                .disable(EnumFeature.READ_ENUMS_USING_TO_STRING)
                .disable(DateTimeFeature.WRITE_DATES_AS_TIMESTAMPS)
                .enable(DateTimeFeature.WRITE_DURATIONS_AS_TIMESTAMPS)
                .disable(DateTimeFeature.ONE_BASED_MONTHS)
                .enable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
                .disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
                .disable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)
                .enable(JsonNodeFeature.STRIP_TRAILING_BIGDECIMAL_ZEROES)
                .disable(JsonWriteFeature.COMBINE_UNICODE_SURROGATES_IN_UTF8);
    }

    public static String toJson(Object value) {
        try {
            return INSTANCE.writeValueAsString(value);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to serialize Forge object to JSON", e);
        }
    }

    /**
     * The {@code resourceType} of {@code resource}, as its release names it: {@code "Encounter"} for
     * an {@code Encounter.R5}, {@code "DeviceUseStatement"} for a {@code DeviceUsage.R4}. Not the
     * class's simple name, which for a release's class is the release ({@code "R5"}). {@code ""}
     * for a class Forge does not model.
     */
    public static String resourceTypeOf(Resource resource) {
        return resource == null ? "" : ResourceTypes.nameOf(resource.getClass());
    }

    /**
     * Write {@code resource} in FHIR wire form: {@code resourceType} first, then its elements in
     * FHIR order, as the release of its class writes them — an {@code integer64} as a string in R5
     * ({@code Attachment.size}), a number in an R4 resource ({@code Patient.R4}). {@link #toJson}
     * writes it as a number.
     */
    public static String writeResource(Resource resource) {
        try {
            FhirVersion release = null;
            for (Class<?> c = resource == null ? null : resource.getClass();
                    c != null && release == null;
                    c = c.getSuperclass()) {
                release = ForgeVersionRegistry.releaseOf(c); // a consumer's subclass of Patient.R4 too
            }
            return INSTANCE.writerFor(Resource.class)
                    .withAttribute(ForgeModule.FHIR_VERSION, release == null ? FhirVersion.R5 : release)
                    .writeValueAsString(resource);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to serialize Forge resource to JSON", e);
        }
    }

    /**
     * Read any resource Forge models from FHIR wire form, into the class its {@code resourceType}
     * names. That class is the type's R5 shape, so this reads R5: an R4 resource of a type whose
     * shape changed is to be read with {@link #readResource(String, FhirVersion)} — as R5 it loses
     * the elements R5 has not, and fails where R5 has the element with another type ({@code
     * Encounter.class}, one {@code Coding} in R4 and a list in R5). In full: the class its {@code
     * resourceType} names — a {@code Bundle}, a {@code Patient}, or the {@code OperationOutcome} a server sent
     * instead. The caller checks which it got.
     *
     * @throws RuntimeException when {@code resourceType} is missing or names no Forge resource
     *     (the message says which), or the JSON does not fit the class
     */
    public static Resource readResource(String json) {
        try {
            return INSTANCE.readValue(json, Resource.class);
        } catch (JacksonException e) {
            throw new RuntimeException("Failed to deserialize JSON to a resource: " + e.getOriginalMessage(), e);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to deserialize JSON to a resource", e);
        }
    }

    /**
     * Read a resource of one FHIR release from wire form. As {@link #readResource(String)}, but the
     * resource — and every resource contained in it — is read into the class of that release where
     * its type has one: {@code Encounter.R4} for an R4 Encounter. A type with no class for the
     * release is read into the type's own class, which is its R5 shape. What R5 has no element for
     * is then passed over without a word, and an element R5 has with another type fails to read
     * ({@code Coverage.class} of an R4 Coverage); see {@code docs/corpus/README.md}.
     *
     * <p>The class of what comes back is its release: {@link #writeResource} writes it as that
     * release without being told.
     *
     * @throws RuntimeException as {@link #readResource(String)}
     */
    public static Resource readResource(String json, FhirVersion release) {
        try {
            return INSTANCE.readerFor(Resource.class)
                    .withAttribute(ForgeModule.FHIR_VERSION, release)
                    .readValue(json);
        } catch (JacksonException e) {
            throw new RuntimeException("Failed to deserialize JSON to a resource: " + e.getOriginalMessage(), e);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to deserialize JSON to a resource", e);
        }
    }

    /**
     * Read the stored form into {@code type}. When {@code type} is a release class ({@code
     * Encounter.R4}), the resources contained in it are read in that release too, as {@link
     * #readResource(String, FhirVersion)} reads them.
     */
    public static <T> T fromJson(String json, Class<T> type) {
        try {
            FhirVersion release = ForgeVersionRegistry.releaseOf(type);
            if (release != null) {
                return INSTANCE.readerFor(type)
                        .withAttribute(ForgeModule.FHIR_VERSION, release)
                        .readValue(json);
            }
            return INSTANCE.readValue(json, type);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to deserialize JSON to " + type.getName(), e);
        }
    }
}
