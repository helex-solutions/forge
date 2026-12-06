package org.helex.forge.jackson;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import tools.jackson.core.Version;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.SerializationConfig;
import tools.jackson.databind.module.SimpleModule;
import tools.jackson.databind.ser.BeanPropertyWriter;
import tools.jackson.databind.ser.ValueSerializerModifier;

/**
 * Jackson 3 module that registers Forge's FHIR-specific (de)serializers. A consumer that binds
 * Forge types with a mapper of its own — at a Spring Boot 4 web boundary, say — gets none of this
 * until it registers the module, best through {@link ForgeMapper#configure}.
 *
 * <p><b>Element order.</b> FHIR fixes the order elements appear in and HAPI emits exactly that, but
 * Jackson emits a subclass's own fields before the superclass fields it inherits — so a Forge {@code
 * Patient} came out as {@code identifier, name, …, id, meta}, with the elements every resource shares
 * stranded at the bottom. Ordering is not cosmetic here: it is what makes a Forge resource diffable
 * against a HAPI one and readable next to the spec. The order itself comes from {@link
 * ForgeElementOrder}, which reads it off the model classes.
 *
 * <p><b>Nested resources.</b> A value declared as the abstract {@code Resource} — {@code
 * Bundle.entry.resource}, {@code Parameters.parameter.resource}, {@code DomainResource.contained} —
 * is read into the Forge class its {@code resourceType} names and written with {@code resourceType}
 * first. A missing or unknown {@code resourceType} is a mapping error that names it. A top-level
 * resource is still written without {@code resourceType}; {@link ForgeMapper#writeResource} and
 * {@link ForgeMapper#readResource} are the wire form. See {@link NestedResources}.
 *
 * <p><b>dateTime text.</b> {@code "2021-11-23"} in an {@code OffsetDateTime} field of a Forge
 * object is read as midnight UTC, and {@code "2026-09-30T10:44:40+03:00"} as the same instant at
 * UTC; both are written back as they came while the field is unchanged. See {@link
 * PartialDateTimes}.
 *
 * <p><b>Primitive extensions.</b> {@code _birthDate} and its like are read into the side-map of the
 * object that owns the field, from where {@code Any} already wrote them. See {@link
 * PrimitiveExtensions}.
 *
 * <p><b>Releases.</b> A reader given {@link #FHIR_VERSION} reads a resource into the class of that
 * release where its type has one ({@code Encounter.R4}). A writer given it writes an {@code
 * integer64} as R5 does, as a string, for R5 ({@link Integer64s}); {@link
 * ForgeMapper#writeResource} gives it by the class of the resource.
 */
public class ForgeModule extends SimpleModule {

    /**
     * The reader attribute that names the FHIR release being read: a {@code
     * org.helex.forge.registry.FhirVersion}. With it, a resource read by its {@code resourceType} —
     * the root of {@link ForgeMapper#readResource(String, org.helex.forge.registry.FhirVersion)},
     * and every resource contained in it — goes into the class of that release ({@code
     * Encounter.R4}) where the type has one. Without it nothing changes: the type's own class.
     *
     * <pre>mapper.readerFor(Resource.class).withAttribute(ForgeModule.FHIR_VERSION, FhirVersion.R4)</pre>
     */
    public static final String FHIR_VERSION = "org.helex.forge.fhirVersion";

    public ForgeModule() {
        super("ForgeModule", Version.unknownVersion());
    }

    @Override
    public void setupModule(SetupContext context) {
        super.setupModule(context);
        context.addSerializerModifier(new FhirElementOrderModifier());
        context.addDeserializers(NestedResources.reader());
        context.addSerializerModifier(NestedResources.propertyWriter());
        context.addSerializers(NestedResources.rootWriter());
        context.addDeserializerModifier(PartialDateTimes.reader());
        context.addSerializerModifier(PartialDateTimes.writer());
        context.addSerializerModifier(Integer64s.writer());
        context.addHandler(PrimitiveExtensions.reader());
        context.addAbstractTypeResolver(new ReleaseDefaults());
    }

    /** Reorders every bean's properties into the order {@link ForgeElementOrder} reports. */
    private static final class FhirElementOrderModifier extends ValueSerializerModifier {

        private static final long serialVersionUID = 1L;

        @Override
        public List<BeanPropertyWriter> changeProperties(
                SerializationConfig config, BeanDescription.Supplier beanDesc, List<BeanPropertyWriter> properties) {
            Class<?> type = beanDesc.getBeanClass();
            List<String> order = ForgeElementOrder.of(type);
            // Untouched when the class contributes no known elements — a bean Forge does not model
            // keeps whatever order Jackson chose rather than being shuffled toward the front.
            if (order.size() <= 1) {
                return properties;
            }
            List<BeanPropertyWriter> sorted = new ArrayList<>(properties);
            sorted.sort(Comparator.comparingInt(p -> ForgeElementOrder.indexOf(type, p.getName())));
            return sorted;
        }
    }
}
