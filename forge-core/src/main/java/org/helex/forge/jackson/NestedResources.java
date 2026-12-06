package org.helex.forge.jackson;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Collection;
import java.util.List;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.resource.Resource;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.SerializationConfig;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.deser.std.StdDeserializer;
import tools.jackson.databind.exc.InvalidTypeIdException;
import tools.jackson.databind.module.SimpleDeserializers;
import tools.jackson.databind.ser.BeanPropertyWriter;
import tools.jackson.databind.ser.Serializers;
import tools.jackson.databind.ser.ValueSerializerModifier;
import tools.jackson.databind.ser.std.StdSerializer;
import tools.jackson.databind.util.NameTransformer;
import tools.jackson.databind.util.TokenBuffer;

/**
 * Resources inside resources: {@code Bundle.entry.resource}, {@code Parameters.parameter.resource},
 * {@code DomainResource.contained} — every place whose declared type is the abstract {@link
 * Resource}.
 *
 * <p>FHIR tells such a resource's type by its {@code resourceType} element. Forge models do not
 * carry that element as a field, so without help Jackson can neither pick a class to read into
 * (the declared type is abstract) nor write the element out. This class is that help, and it is
 * keyed on the <em>declared type</em>: a value declared as a concrete resource — a {@code Patient}
 * field of a consumer's own DTO, a {@code List<Patient>}, a top-level {@code Patient} — is read and
 * written exactly as before, with no {@code resourceType}.
 */
final class NestedResources {

    private NestedResources() {}

    /** Reads a value declared as {@link Resource} into the Forge class its {@code resourceType} names. */
    static SimpleDeserializers reader() {
        SimpleDeserializers deserializers = new SimpleDeserializers();
        deserializers.addDeserializer(Resource.class, new Reader());
        return deserializers;
    }

    /** Writes a bean property declared as {@link Resource}, or a collection of it, with {@code resourceType}. */
    static ValueSerializerModifier propertyWriter() {
        return new ValueSerializerModifier() {
            private static final long serialVersionUID = 1L;

            @Override
            public List<BeanPropertyWriter> changeProperties(
                    SerializationConfig config,
                    BeanDescription.Supplier beanDesc,
                    List<BeanPropertyWriter> properties) {
                for (BeanPropertyWriter property : properties) {
                    JavaType type = property.getType();
                    boolean one = type.hasRawClass(Resource.class);
                    boolean many = type.isCollectionLikeType()
                            && type.getContentType() != null
                            && type.getContentType().hasRawClass(Resource.class);
                    if ((one || many) && !property.hasSerializer()) {
                        property.assignSerializer(new Writer(many));
                    }
                }
                return properties;
            }
        };
    }

    /** Writes a root value declared as {@link Resource} — {@code writerFor(Resource.class)} — with {@code resourceType}. */
    static Serializers rootWriter() {
        return new Serializers.Base() {
            @Override
            public ValueSerializer<?> findSerializer(
                    SerializationConfig config,
                    JavaType type,
                    BeanDescription.Supplier beanDesc,
                    JsonFormat.Value formatOverrides) {
                return type.hasRawClass(Resource.class) ? new Writer(false) : null;
            }
        };
    }

    private static final class Reader extends StdDeserializer<Resource> {

        private static final long serialVersionUID = 1L;

        Reader() {
            super(Resource.class);
        }

        @Override
        public Resource deserialize(JsonParser p, DeserializationContext ctxt) {
            if (!p.isExpectedStartObjectToken()) {
                return (Resource) ctxt.handleUnexpectedToken(Resource.class, p);
            }
            // resourceType may stand anywhere in the object, so the rest is buffered until it is
            // known. Decimals are kept exact: a FHIR decimal's trailing zeros are significant.
            TokenBuffer rest = ctxt.bufferForInputBuffering(p);
            rest.forceUseOfBigDecimal(true);
            rest.writeStartObject();
            String resourceType = null;
            for (String field = p.nextName(); field != null; field = p.nextName()) {
                p.nextToken();
                if (ForgeElementOrder.RESOURCE_TYPE.equals(field)) {
                    if (p.hasToken(JsonToken.VALUE_STRING)) {
                        resourceType = p.getString();
                    } else {
                        p.skipChildren();
                    }
                } else {
                    rest.writeName(field);
                    rest.copyCurrentStructure(p);
                }
            }
            rest.writeEndObject();

            if (resourceType == null) {
                return ctxt.reportInputMismatch(
                        Resource.class, "Missing resourceType: cannot tell which resource this object is");
            }
            // The release being read, when the reader was given one: it holds for everything inside
            // this resource too, since contained resources come back through here.
            Object release = ctxt.getAttribute(ForgeModule.FHIR_VERSION);
            if (release != null && !(release instanceof FhirVersion)) {
                return ctxt.reportInputMismatch(
                        Resource.class,
                        "The reader attribute %s must be a FhirVersion, and is a %s",
                        ForgeModule.FHIR_VERSION,
                        release.getClass().getName());
            }
            Class<? extends Resource> target = ResourceTypes.classOf(resourceType, (FhirVersion) release);
            if (target == null) {
                String shown = resourceType.length() > 64 ? resourceType.substring(0, 64) + "…" : resourceType;
                throw InvalidTypeIdException.from(
                        p,
                        "Unknown resourceType '" + shown + "': Forge models no such resource",
                        ctxt.constructType(Resource.class),
                        shown);
            }
            JsonParser replay = rest.asParserOnFirstToken(ctxt);
            return (Resource)
                    ctxt.findRootValueDeserializer(ctxt.constructType(target)).deserialize(replay, ctxt);
        }
    }

    private static final class Writer extends StdSerializer<Object> {

        private static final long serialVersionUID = 1L;

        private final boolean collection;

        Writer(boolean collection) {
            super(Object.class);
            this.collection = collection;
        }

        @Override
        public boolean isEmpty(SerializationContext provider, Object value) {
            return value == null || (collection && ((Collection<?>) value).isEmpty());
        }

        @Override
        public void serialize(Object value, JsonGenerator gen, SerializationContext provider) {
            if (!collection) {
                write(value, gen, provider);
                return;
            }
            gen.writeStartArray(value);
            for (Object resource : (Collection<?>) value) {
                if (resource == null) {
                    gen.writeNull();
                } else {
                    write(resource, gen, provider);
                }
            }
            gen.writeEndArray();
        }

        /** {@code resourceType} first, then the resource's own elements as its serializer writes them. */
        private static void write(Object resource, JsonGenerator gen, SerializationContext provider) {
            Class<?> type = resource.getClass();
            String resourceType = ResourceTypes.nameOf(type);
            if (resourceType == null) {
                provider.reportBadDefinition(
                        provider.constructType(type),
                        "Cannot name the resourceType of " + type.getName() + ": it extends no Forge resource");
            }
            ValueSerializer<Object> elements =
                    provider.findValueSerializer(type).unwrappingSerializer(NameTransformer.NOP);
            if (!elements.isUnwrappingSerializer()) {
                provider.reportBadDefinition(
                        provider.constructType(type),
                        "Cannot write resourceType for " + type.getName() + ": it has a custom serializer");
            }
            gen.writeStartObject(resource);
            gen.writeStringProperty(ForgeElementOrder.RESOURCE_TYPE, resourceType);
            elements.serialize(resource, gen, provider);
            gen.writeEndObject();
        }
    }
}
