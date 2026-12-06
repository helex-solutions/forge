package org.helex.forge.jackson;

import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.helex.forge.registry.FhirVersion;
import tools.jackson.databind.AbstractTypeResolver;
import tools.jackson.databind.DeserializationConfig;
import tools.jackson.databind.JavaType;

/**
 * What a type's abstract class is read as when no release is named: its class of R5, the release
 * Forge is generated from.
 *
 * <p>A type's own class holds what its releases share and is abstract ({@code Observation}); an
 * object is of one release ({@code Observation.R5}). {@code readResource(json, release)} names the
 * release, and {@code readResource(json)} reads R5. This is the same default for a reader that asks
 * for the abstract class itself, {@code fromJson(json, Observation.class)}, and for a field declared
 * as one, and it holds for a backbone shared in part as well ({@code Observation.Component} is read
 * as {@code Observation.R5.Component}). A class with no class of R5 is left as it is.
 */
final class ReleaseDefaults extends AbstractTypeResolver {

    private static final FhirVersion DEFAULT = FhirVersion.R5;
    private static final Map<Class<?>, Class<?>> CACHE = new ConcurrentHashMap<>();
    private static final Class<?> NONE = Void.class;

    @Override
    public JavaType findTypeMapping(DeserializationConfig config, JavaType type) {
        Class<?> raw = type.getRawClass();
        if (!Modifier.isAbstract(raw.getModifiers()) || !raw.getPackageName().startsWith("org.helex.forge")) {
            return null;
        }
        Class<?> mapped = CACHE.computeIfAbsent(raw, ReleaseDefaults::defaultOf);
        return mapped == NONE ? null : config.getTypeFactory().constructType(mapped);
    }

    /** The class of {@link #DEFAULT} for {@code type}, or {@link #NONE}. */
    static Class<?> defaultOf(Class<?> type) {
        // Observation.Component: from the outermost class, the path of nested names to it.
        Deque<String> path = new ArrayDeque<>();
        Class<?> outer = type;
        while (outer.getEnclosingClass() != null) {
            path.push(outer.getSimpleName());
            outer = outer.getEnclosingClass();
        }
        Class<?> found = nested(outer, DEFAULT.name());
        for (String name : path) {
            if (found == null) {
                break;
            }
            found = nested(found, name);
        }
        return found != null && type.isAssignableFrom(found) && !Modifier.isAbstract(found.getModifiers())
                ? found
                : NONE;
    }

    private static Class<?> nested(Class<?> in, String name) {
        for (Class<?> c : in.getDeclaredClasses()) {
            if (c.getSimpleName().equals(name) && Modifier.isStatic(c.getModifiers())) {
                return c;
            }
        }
        return null;
    }
}
