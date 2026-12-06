package org.helex.forge.jackson;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.Year;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.helex.forge.datatype.Any;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.DeserializationConfig;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.PropertyName;
import tools.jackson.databind.SerializationConfig;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.deser.BeanDeserializerBuilder;
import tools.jackson.databind.deser.SettableBeanProperty;
import tools.jackson.databind.deser.ValueDeserializerModifier;
import tools.jackson.databind.ser.BeanPropertyWriter;
import tools.jackson.databind.ser.ValueSerializerModifier;

/**
 * A FHIR {@code dateTime} may stop at the year, the month or the day, and real servers send such
 * values ({@code "period": {"start": "2021-11-23"}}). Forge holds a {@code dateTime} in an {@link
 * OffsetDateTime}, which cannot.
 *
 * <p><b>Read:</b> {@code YYYY}, {@code YYYY-MM} and {@code YYYY-MM-DD} become the first instant of
 * that period at UTC; a date-time without an offset is taken as UTC. The same rule as HelexEMR's
 * {@code JsonUtil}. Anything else goes to the deserializer Jackson would have used anyway.
 *
 * <p>A full timestamp is read by the standard deserializer, which gives the same instant at UTC:
 * {@code "2026-09-30T10:44:40+03:00"} becomes {@code 07:44:40Z}. The value stays that; what is
 * kept is the text.
 *
 * <p><b>Write:</b> the text is remembered on the owning object ({@link Any#setPrimitiveText}) and
 * written back for as long as the field holds the value it was read into, so a day stays a day, an
 * offset stays the offset that was sent and {@code .000} stays three digits. A field set to another
 * value afterwards is written as a full timestamp, like any other.
 *
 * <p>Covers {@link OffsetDateTime} fields of Forge objects, and lists of them ({@code
 * Timing.event}): a list keeps one text per value, aligned by index ({@link
 * Any#setPrimitiveTexts}), and is written back as it came while it holds the same values. Not
 * covered: {@code date} fields ({@code LocalDate}, strict as before — the few dates known only in
 * part are a {@code FhirDate}), and any mapper without {@code ForgeModule}.
 */
final class PartialDateTimes {

    /** How an {@code OffsetDateTime} is written when no text is kept for it. */
    private static final DateTimeFormatter WRITTEN = DateTimeFormatter.ISO_OFFSET_DATE_TIME;

    private PartialDateTimes() {}

    /**
     * The value of a partial or offset-less {@code dateTime}, or {@code null} when {@code text} is
     * neither — a full timestamp, or something this rule has no reading for.
     */
    static OffsetDateTime parse(String text) {
        try {
            int length = text.length();
            if (length == 4 && digits(text, 0, 4)) {
                return atStartOfDay(Year.parse(text).atDay(1));
            }
            if (length == 7 && text.charAt(4) == '-') {
                return atStartOfDay(YearMonth.parse(text).atDay(1));
            }
            if (length == 10 && text.charAt(4) == '-' && text.charAt(7) == '-') {
                return atStartOfDay(LocalDate.parse(text));
            }
            if (length > 10 && text.charAt(10) == 'T') {
                boolean hasOffset = text.endsWith("Z") || text.indexOf('+', 11) > 0 || text.indexOf('-', 11) > 0;
                if (!hasOffset) {
                    return LocalDateTime.parse(text).atOffset(ZoneOffset.UTC);
                }
            }
        } catch (DateTimeException e) {
            // Not a date after all: the standard deserializer reports it.
        }
        return null;
    }

    private static OffsetDateTime atStartOfDay(LocalDate day) {
        return day.atStartOfDay().atOffset(ZoneOffset.UTC);
    }

    private static boolean digits(String text, int from, int to) {
        for (int i = from; i < to; i++) {
            if (text.charAt(i) < '0' || text.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }

    /** Reads the {@link OffsetDateTime} properties of Forge objects leniently, keeping the text. */
    static ValueDeserializerModifier reader() {
        return new ValueDeserializerModifier() {
            private static final long serialVersionUID = 1L;

            @Override
            public BeanDeserializerBuilder updateBuilder(
                    DeserializationConfig config, BeanDescription.Supplier beanDesc, BeanDeserializerBuilder builder) {
                if (!Any.class.isAssignableFrom(beanDesc.getBeanClass())) {
                    return builder;
                }
                List<SettableBeanProperty> dateTimes = new ArrayList<>();
                for (Iterator<SettableBeanProperty> it = builder.getProperties(); it.hasNext(); ) {
                    SettableBeanProperty property = it.next();
                    if (property.getType().hasRawClass(OffsetDateTime.class) || listOfDateTimes(property.getType())) {
                        dateTimes.add(property);
                    }
                }
                for (SettableBeanProperty property : dateTimes) {
                    builder.addOrReplaceProperty(
                            listOfDateTimes(property.getType())
                                    ? new LenientListProperty(property)
                                    : new LenientProperty(property),
                            true);
                }
                return builder;
            }
        };
    }

    /** Writes an {@link OffsetDateTime} property of a Forge object as the text it was read from. */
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
                    if (property.getType().hasRawClass(OffsetDateTime.class)) {
                        properties.set(i, new KeptTextWriter(property));
                    } else if (listOfDateTimes(property.getType())) {
                        properties.set(i, new KeptTextsWriter(property));
                    }
                }
                return properties;
            }
        };
    }

    private static boolean listOfDateTimes(JavaType type) {
        return type.isCollectionLikeType()
                && List.class.isAssignableFrom(type.getRawClass())
                && type.getContentType() != null
                && type.getContentType().hasRawClass(OffsetDateTime.class);
    }

    /** The value of one string token, read as {@link LenientProperty} reads a single field. */
    private record Read(OffsetDateTime value, String keptText) {}

    private static Read readOne(JsonParser p, DeserializationContext ctxt) {
        String text = p.getString().trim();
        OffsetDateTime value = parse(text);
        if (value != null) {
            return new Read(value, text);
        }
        value = ctxt.readValue(p, OffsetDateTime.class);
        return new Read(value, text.equals(WRITTEN.format(value)) ? null : text);
    }

    private static final class LenientListProperty extends SettableBeanProperty.Delegating {

        private static final long serialVersionUID = 1L;

        LenientListProperty(SettableBeanProperty delegate) {
            super(delegate);
        }

        @Override
        protected SettableBeanProperty withDelegate(SettableBeanProperty delegate) {
            return new LenientListProperty(delegate);
        }

        @Override
        public void deserializeAndSet(JsonParser p, DeserializationContext ctxt, Object instance) {
            delegate.set(ctxt, instance, read(p, ctxt, instance));
        }

        @Override
        public Object deserializeSetAndReturn(JsonParser p, DeserializationContext ctxt, Object instance) {
            return delegate.setAndReturn(ctxt, instance, read(p, ctxt, instance));
        }

        /** The values of an array of {@code dateTime}, each read as a single field is. */
        private Object read(JsonParser p, DeserializationContext ctxt, Object instance) {
            if (!p.hasToken(JsonToken.START_ARRAY)) {
                ((Any) instance).setPrimitiveTexts(getName(), null, null);
                return delegate.deserialize(p, ctxt);
            }
            List<OffsetDateTime> values = new ArrayList<>();
            List<String> texts = new ArrayList<>();
            boolean keep = false;
            for (JsonToken token = p.nextToken(); token != JsonToken.END_ARRAY; token = p.nextToken()) {
                if (token == JsonToken.VALUE_NULL) {
                    values.add(null);
                    texts.add(null);
                    continue;
                }
                if (token != JsonToken.VALUE_STRING) {
                    return ctxt.handleUnexpectedToken(getType(), p);
                }
                Read one = readOne(p, ctxt);
                values.add(one.value());
                texts.add(one.keptText());
                keep |= one.keptText() != null;
            }
            ((Any) instance).setPrimitiveTexts(getName(), keep ? texts : null, values);
            return values;
        }
    }

    private static final class KeptTextsWriter extends BeanPropertyWriter {

        private static final long serialVersionUID = 1L;

        KeptTextsWriter(BeanPropertyWriter base) {
            super(base);
        }

        private KeptTextsWriter(KeptTextsWriter base, PropertyName name) {
            super(base, name);
        }

        @Override
        protected BeanPropertyWriter _new(PropertyName newName) {
            return new KeptTextsWriter(this, newName);
        }

        @Override
        public void serializeAsProperty(Object bean, JsonGenerator gen, SerializationContext prov) throws Exception {
            Object value = get(bean);
            List<String> texts = value instanceof List<?> list ? ((Any) bean).getPrimitiveTexts(getName(), list) : null;
            if (texts == null) {
                super.serializeAsProperty(bean, gen, prov);
                return;
            }
            List<?> values = (List<?>) value;
            gen.writeName(_name);
            gen.writeStartArray();
            for (int i = 0; i < values.size(); i++) {
                Object one = values.get(i);
                if (one == null) {
                    gen.writeNull();
                } else if (!texts.get(i).isEmpty()) {
                    gen.writeString(texts.get(i));
                } else {
                    gen.writeString(WRITTEN.format((OffsetDateTime) one));
                }
            }
            gen.writeEndArray();
        }
    }

    private static final class LenientProperty extends SettableBeanProperty.Delegating {

        private static final long serialVersionUID = 1L;

        LenientProperty(SettableBeanProperty delegate) {
            super(delegate);
        }

        @Override
        protected SettableBeanProperty withDelegate(SettableBeanProperty delegate) {
            return new LenientProperty(delegate);
        }

        @Override
        public void deserializeAndSet(JsonParser p, DeserializationContext ctxt, Object instance) {
            delegate.set(ctxt, instance, read(p, ctxt, instance));
        }

        @Override
        public Object deserializeSetAndReturn(JsonParser p, DeserializationContext ctxt, Object instance) {
            return delegate.setAndReturn(ctxt, instance, read(p, ctxt, instance));
        }

        /**
         * The value of the current token, with its text remembered on {@code instance} when the
         * value alone would not be written back as that text: a partial value, and a full
         * timestamp the standard deserializer moved to UTC or whose fraction it shortened.
         */
        private Object read(JsonParser p, DeserializationContext ctxt, Object instance) {
            String text = p.hasToken(JsonToken.VALUE_STRING) ? p.getString().trim() : null;
            Object value = text == null ? null : parse(text);
            boolean keep = value != null;
            if (value == null) {
                value = delegate.deserialize(p, ctxt);
                keep = text != null && value instanceof OffsetDateTime read && !text.equals(WRITTEN.format(read));
            }
            // Also forgets a text kept by an earlier read into the same object.
            ((Any) instance).setPrimitiveText(getName(), keep ? text : null, value);
            return value;
        }
    }

    private static final class KeptTextWriter extends BeanPropertyWriter {

        private static final long serialVersionUID = 1L;

        KeptTextWriter(BeanPropertyWriter base) {
            super(base);
        }

        private KeptTextWriter(KeptTextWriter base, PropertyName name) {
            super(base, name);
        }

        @Override
        protected BeanPropertyWriter _new(PropertyName newName) {
            return new KeptTextWriter(this, newName);
        }

        @Override
        public void serializeAsProperty(Object bean, JsonGenerator gen, SerializationContext prov) throws Exception {
            Object value = get(bean);
            String text = value == null ? null : ((Any) bean).getPrimitiveText(getName(), value);
            if (text == null) {
                super.serializeAsProperty(bean, gen, prov);
            } else {
                gen.writeName(_name);
                gen.writeString(text);
            }
        }
    }
}
