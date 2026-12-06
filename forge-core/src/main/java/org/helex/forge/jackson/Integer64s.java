package org.helex.forge.jackson;

import java.util.List;
import org.helex.forge.datatype.Any;
import org.helex.forge.registry.FhirVersion;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.PropertyName;
import tools.jackson.databind.SerializationConfig;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.BeanPropertyWriter;
import tools.jackson.databind.ser.ValueSerializerModifier;

/**
 * R5 writes an {@code integer64} as a JSON string ({@code "size": "12345"}), because a JSON number
 * past 2<sup>53</sup> is not read back the same by every parser; R4 has no {@code integer64}, and
 * its {@code Attachment.size} is an {@code unsignedInt}, a number. Forge holds both in a {@code
 * Long}.
 *
 * <p><b>Write:</b> a {@code Long} field of a Forge datatype or resource ({@code
 * org.helex.forge.datatype}, {@code org.helex.forge.resource}) is written as a string when the
 * writer carries {@link ForgeModule#FHIR_VERSION} R5 or later — which {@link
 * ForgeMapper#writeResource} sets for a resource that is not of an earlier release's class — and as
 * a number otherwise: in {@code toJson}, the stored form, and in an R4 resource. Every {@code Long}
 * field those packages declare is an {@code integer64} of R5, or {@code Attachment.size}. A field
 * another package declares (a {@code Long} id of forge-ee's exchange resources) is written as
 * before.
 *
 * <p><b>Read:</b> both forms, by Jackson's own coercion of a string into a {@code Long}.
 */
final class Integer64s {

    private Integer64s() {}

    static ValueSerializerModifier writer() {
        return new ValueSerializerModifier() {
            private static final long serialVersionUID = 1L;

            @Override
            public List<BeanPropertyWriter> changeProperties(
                    SerializationConfig config,
                    BeanDescription.Supplier beanDesc,
                    List<BeanPropertyWriter> properties) {
                if (!Any.class.isAssignableFrom(beanDesc.getBeanClass())) {
                    return properties;
                }
                for (int i = 0; i < properties.size(); i++) {
                    BeanPropertyWriter property = properties.get(i);
                    if (property.getType().hasRawClass(Long.class)
                            && property.getMember() != null
                            && fhir(property.getMember().getDeclaringClass())) {
                        properties.set(i, new TextWriter(properties.get(i)));
                    }
                }
                return properties;
            }
        };
    }

    /**
     * Whether a field declared in {@code type} is FHIR's: declared by one of Forge's datatypes or
     * resources (or a class nested in one), not by a consumer's or a national module's own class
     * (forge-ee's exchange resources hold database ids in {@code Long}s), which writes it as it did.
     */
    private static boolean fhir(Class<?> type) {
        String pkg = type.getPackageName();
        return pkg.equals("org.helex.forge.datatype") || pkg.equals("org.helex.forge.resource");
    }

    /** Whether the writer writes a release that has {@code integer64} as a string. */
    static boolean asText(SerializationContext prov) {
        return prov.getAttribute(ForgeModule.FHIR_VERSION) instanceof FhirVersion release
                && release.compareTo(FhirVersion.R5) >= 0;
    }

    private static final class TextWriter extends BeanPropertyWriter {

        private static final long serialVersionUID = 1L;

        TextWriter(BeanPropertyWriter base) {
            super(base);
        }

        private TextWriter(TextWriter base, PropertyName name) {
            super(base, name);
        }

        @Override
        protected BeanPropertyWriter _new(PropertyName newName) {
            return new TextWriter(this, newName);
        }

        @Override
        public void serializeAsProperty(Object bean, JsonGenerator gen, SerializationContext prov) throws Exception {
            Object value = get(bean);
            if (value instanceof Long number && asText(prov)) {
                gen.writeName(_name);
                gen.writeString(number.toString());
            } else {
                super.serializeAsProperty(bean, gen, prov);
            }
        }
    }
}
