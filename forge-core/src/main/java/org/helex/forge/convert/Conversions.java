package org.helex.forge.convert;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import org.helex.forge.datatype.Any;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Element;
import org.helex.forge.datatype.Extension;
import org.helex.forge.datatype.Reference;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.jackson.ForgeModule;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.resource.DomainResource;
import org.helex.forge.resource.Resource;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

/**
 * What every converter between R4 and R5 is made of: a copy to work on, the two forms a
 * cross-version extension takes, and the carrying of what {@link Any} keeps beside a primitive.
 */
final class Conversions {

    /** Where an R4 element is kept in an R5 resource: this, then the element's path. */
    static final String R4_IN_R5 = "http://hl7.org/fhir/4.0/StructureDefinition/extension-";

    /** Where an R5 element is kept in an R4 resource (the extensions of {@code hl7.fhir.uv.xver-r5.r4}). */
    static final String R5_IN_R4 = "http://hl7.org/fhir/5.0/StructureDefinition/extension-";

    /**
     * Where an R6 element is kept in an R5 resource. HL7 publishes no cross-version package for R6
     * yet (6.0.0-snapshot1); this is the URL its pattern gives, {@code http://hl7.org/fhir/6.0/…}.
     */
    static final String R6_IN_R5 = "http://hl7.org/fhir/6.0/StructureDefinition/extension-";

    /** The sub-extension that names the datatype a complex extension stands for. */
    static final String DATATYPE = "http://hl7.org/fhir/StructureDefinition/_datatype";

    private Conversions() {}

    // ---------------------------------------------------------------------------------------
    // Copies
    // ---------------------------------------------------------------------------------------

    /**
     * A copy that shares nothing with {@code value}: written and read again by {@link ForgeMapper},
     * so it holds exactly what the classes hold — primitive extensions and the kept text of a
     * {@code dateTime} included — and the resources contained in it stay of its release.
     */
    @SuppressWarnings("unchecked")
    static <T> T copy(T value) {
        if (value == null) {
            return null;
        }
        JsonMapper mapper = ForgeMapper.instance();
        try {
            return (T) mapper.readerFor(value.getClass())
                    .withAttribute(
                            ForgeModule.FHIR_VERSION,
                            value instanceof Resource resource ? ReleaseConverter.releaseOf(resource) : null)
                    .readValue(mapper.writeValueAsBytes(value));
        } catch (JacksonException e) {
            throw new IllegalStateException(
                    "Could not copy a " + value.getClass().getName(), e);
        }
    }

    /**
     * Moves every element from {@code from} to {@code to}, two objects of one shape: both are a
     * {@code shape}, and hold nothing but what it declares. What {@link Any} keeps beside the
     * primitives goes too.
     */
    static <S> void sameShape(Class<S> shape, S from, S to) {
        for (Class<?> c = shape; c != null && c != Object.class; c = c.getSuperclass()) {
            for (Field field : c.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) {
                    continue;
                }
                try {
                    field.setAccessible(true);
                    field.set(to, field.get(from));
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Could not move " + c.getSimpleName() + "." + field.getName(), e);
                }
            }
        }
    }

    /** The elements every resource has, moved; the resources it contains, converted. */
    static void base(
            DomainResource from, DomainResource to, FhirVersion source, FhirVersion target, ConversionReport report) {
        to.setId(from.getId());
        to.setMeta(from.getMeta());
        to.setImplicitRules(from.getImplicitRules());
        to.setLanguage(from.getLanguage());
        to.setText(from.getText());
        to.setContained(contained(from.getContained(), source, target, report));
        to.setExtension(from.getExtension());
        to.setModifierExtension(from.getModifierExtension());
        primitive(from, "id", to, "id", from.getId());
        primitive(from, "implicitRules", to, "implicitRules", from.getImplicitRules());
        primitive(from, "language", to, "language", from.getLanguage());
    }

    /** The elements every backbone element has. */
    static <T extends BackboneElement> T base(BackboneElement from, T to) {
        to.setId(from.getId());
        to.setExtension(from.getExtension());
        to.setModifierExtension(from.getModifierExtension());
        return to;
    }

    /** Each contained resource in the target release; {@code null} for none. */
    static List<Resource> contained(
            List<Resource> contained, FhirVersion source, FhirVersion target, ConversionReport report) {
        if (contained == null || contained.isEmpty()) {
            return null;
        }
        List<Resource> converted = new ArrayList<>(contained.size());
        for (Resource resource : contained) {
            converted.add(resource == null ? null : ReleaseConverter.convert(resource, source, target, report));
        }
        return converted;
    }

    /**
     * What {@link Any} keeps beside a primitive goes with its value: the companion ({@code
     * _status}) and, for a {@code dateTime}, the text it was read from.
     */
    static void primitive(Any from, String field, Any to, String toField, Object value) {
        Element companion = from.getPrimitiveElement(field);
        if (companion != null) {
            to.setPrimitiveElement(toField, companion);
        }
        List<Element> companions = from.getPrimitiveElements(field);
        if (companions != null) {
            to.setPrimitiveElements(toField, companions);
        }
        String text = value == null ? null : from.getPrimitiveText(field, value);
        if (text != null) {
            to.setPrimitiveText(toField, text, value);
        }
    }

    // ---------------------------------------------------------------------------------------
    // Extensions
    // ---------------------------------------------------------------------------------------

    static Extension extension(String url) {
        return new Extension(url);
    }

    static <T> List<T> add(List<T> list, T value) {
        List<T> out = list == null ? new ArrayList<>() : list;
        out.add(value);
        return out;
    }

    /** {@code list}, or {@code null} when it holds nothing: an empty list is not written, and is not FHIR. */
    static <T> List<T> orNull(List<T> list) {
        return list == null || list.isEmpty() ? null : list;
    }

    /** The extensions of {@code url} taken out of a list, in their order. */
    static List<Extension> take(List<Extension> extensions, String url) {
        return take(extensions, url, Integer.MAX_VALUE, extension -> true);
    }

    /**
     * The first {@code limit} extensions of {@code url} that {@code ours} accepts, taken out of a
     * list, in their order. What is not accepted stays where it is: a converter takes back only
     * what it would have written, and leaves an extension in another form an extension.
     */
    static List<Extension> take(List<Extension> extensions, String url, int limit, Predicate<Extension> ours) {
        List<Extension> taken = new ArrayList<>();
        if (extensions != null) {
            extensions.removeIf(extension -> {
                boolean match = taken.size() < limit
                        && extension != null
                        && url.equals(extension.getUrl())
                        && ours.test(extension);
                if (match) {
                    taken.add(extension);
                }
                return match;
            });
        }
        return taken;
    }

    /** The first sub-extension of {@code name}, or {@code null}. */
    static Extension sub(Extension extension, String name) {
        return subs(extension, name).stream().findFirst().orElse(null);
    }

    static List<Extension> subs(Extension extension, String name) {
        List<Extension> found = new ArrayList<>();
        if (extension.getExtension() != null) {
            for (Extension sub : extension.getExtension()) {
                if (sub != null && name.equals(sub.getUrl())) {
                    found.add(sub);
                }
            }
        }
        return found;
    }

    static boolean plain(Element element) {
        return element.getId() == null
                && (element.getExtension() == null || element.getExtension().isEmpty());
    }

    // ---------------------------------------------------------------------------------------
    // CodeableReference, which R4 has not
    // ---------------------------------------------------------------------------------------

    /**
     * A {@code CodeableReference} as R4 can hold it: a complex extension with the datatype named
     * and one sub-extension per part ({@code concept}, {@code reference}), as HL7's cross-version
     * extensions write a datatype the release lacks.
     */
    static Extension carried(String url, CodeableReference value) {
        Extension extension = extension(url);
        fill(extension, value);
        return extension;
    }

    /** Writes {@code value} into {@code extension} as sub-extensions, after what it already holds. */
    static void fill(Extension extension, CodeableReference value) {
        List<Extension> subs = new ArrayList<>();
        subs.add(extension(DATATYPE).setValueString("CodeableReference"));
        if (value.getConcept() != null) {
            subs.add(extension("concept").setValueCodeableConcept(value.getConcept()));
        }
        if (value.getReference() != null) {
            subs.add(extension("reference").setValueReference(value.getReference()));
        }
        if (value.getExtension() != null) {
            subs.addAll(value.getExtension());
        }
        if (extension.getExtension() != null) {
            subs.addAll(extension.getExtension());
        }
        extension.setExtension(subs);
        if (value.getId() != null && extension.getId() == null) {
            extension.setId(value.getId());
        }
    }

    /** Whether {@code extension} stands for a value of {@code datatype}. */
    static boolean stands(Extension extension, String datatype) {
        Extension named = sub(extension, DATATYPE);
        return named != null && datatype.equals(named.getValueString());
    }

    /**
     * The {@code CodeableReference} a complex extension stands for, taken out of it: what is left
     * in {@code extension} afterwards is what it held besides.
     */
    static CodeableReference codeableReference(Extension extension) {
        CodeableReference value = new CodeableReference();
        Extension concept = sub(extension, "concept");
        Extension reference = sub(extension, "reference");
        if (concept != null) {
            value.setConcept(concept.getValueCodeableConcept());
        }
        if (reference != null) {
            value.setReference(reference.getValueReference());
        }
        List<Extension> rest = new ArrayList<>();
        for (Extension sub : extension.getExtension()) {
            if (sub != concept && sub != reference && !(sub != null && DATATYPE.equals(sub.getUrl()))) {
                rest.add(sub);
            }
        }
        extension.setExtension(orNull(rest));
        return value;
    }

    static boolean empty(CodeableConcept concept) {
        return concept == null
                || (plain(concept)
                        && concept.getText() == null
                        && (concept.getCoding() == null || concept.getCoding().isEmpty()));
    }

    static boolean empty(Reference reference) {
        return reference == null
                || (plain(reference)
                        && reference.getReference() == null
                        && reference.getType() == null
                        && reference.getIdentifier() == null
                        && reference.getDisplay() == null);
    }

    // ---------------------------------------------------------------------------------------
    // Values of extensions, anywhere in a resource
    // ---------------------------------------------------------------------------------------

    /**
     * An extension's value of a type R4 has not — a {@code CodeableReference} — becomes the complex
     * extension that stands for it, wherever in {@code root} the extension is.
     */
    static void valuesToR4(Any root, ConversionReport report) {
        for (Any node : reachable(root)) {
            if (node instanceof Extension extension && extension.getValueCodeableReference() != null) {
                CodeableReference value = extension.getValueCodeableReference();
                extension.setValueCodeableReference(null);
                if (value.getId() != null) {
                    // The extension's own id is where an id could go, and it is the extension's.
                    report.dropped(
                            "Extension.valueCodeableReference.id",
                            "an extension that stands for a CodeableReference has no place for the value's id");
                    value.setId(null);
                }
                String own = extension.getId();
                fill(extension, value);
                extension.setId(own);
                report.carried("Extension.valueCodeableReference", "as sub-extensions of " + extension.getUrl());
            }
        }
    }

    /**
     * The way back of {@link #valuesToR4}: the parts become the value again, and what else the
     * extension held — it had a value, so nothing of its own — the value's own extensions.
     */
    static void valuesToR5(Any root) {
        for (Any node : reachable(root)) {
            if (node instanceof Extension extension
                    && extension.getExtension() != null
                    && extension.getUrl() != null
                    && !extension.getUrl().startsWith(R5_IN_R4)
                    && stands(extension, "CodeableReference")) {
                CodeableReference value = codeableReference(extension);
                value.setExtension(extension.getExtension());
                extension.setExtension(null);
                extension.setValueCodeableReference(value);
            }
        }
    }

    /** Every Forge object reachable from {@code root}, itself first; the resources it contains are left out. */
    static List<Any> reachable(Any root) {
        List<Any> found = new ArrayList<>();
        collect(root, found, new IdentityHashMap<>(), true);
        return found;
    }

    private static void collect(Object node, List<Any> found, Map<Object, Boolean> seen, boolean top) {
        if (node instanceof Collection<?> many) {
            many.forEach(one -> collect(one, found, seen, false));
            return;
        }
        if (node instanceof Map<?, ?> map) {
            map.values().forEach(one -> collect(one, found, seen, false));
            return;
        }
        if (!(node instanceof Any any) || seen.put(any, Boolean.TRUE) != null) {
            return;
        }
        if (any instanceof Resource && !top) {
            return; // a contained resource is converted by its own converter
        }
        found.add(any);
        for (Class<?> c = any.getClass(); c != null && c != Object.class; c = c.getSuperclass()) {
            for (Field field : c.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers())
                        || field.isSynthetic()
                        || field.getType().isPrimitive()
                        || field.getType() == String.class) {
                    continue;
                }
                try {
                    field.setAccessible(true);
                    collect(field.get(any), found, seen, false);
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Could not read " + c.getSimpleName() + "." + field.getName(), e);
                }
            }
        }
    }
}
