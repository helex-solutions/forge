package org.helex.forge.registry;

import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.helex.forge.resource.Resource;

/**
 * Tracks which Forge types exist in which FHIR version.
 *
 * <p>Each type is registered against every FHIR version in which it is defined. At runtime,
 * consumers ask whether a type exists in a given version, or obtain the class of that version for
 * a type: the type's own class, or its <em>release class</em> ({@link #releaseClass}). A release
 * class is a subclass of the type only where the two shapes allow it ({@code Patient.R4}); {@code
 * Encounter.R4} is not an {@code Encounter}, so what {@link #getVersionClass} returns is a {@code
 * Class<?>} and not a subclass of its argument.
 */
public final class ForgeVersionRegistry {

    private static final Map<FhirVersion, Set<Class<?>>> TYPES_BY_VERSION = new EnumMap<>(FhirVersion.class);
    private static final Map<Class<?>, Map<FhirVersion, Class<?>>> VERSION_SUBCLASSES = new HashMap<>();

    static {
        for (FhirVersion v : FhirVersion.values()) {
            TYPES_BY_VERSION.put(v, new HashSet<>());
        }
    }

    private ForgeVersionRegistry() {}

    public static synchronized void register(Class<?> baseType, FhirVersion version, Class<?> versionSubclass) {
        TYPES_BY_VERSION.get(version).add(baseType);
        VERSION_SUBCLASSES
                .computeIfAbsent(baseType, k -> new EnumMap<>(FhirVersion.class))
                .put(version, versionSubclass);
    }

    public static Set<Class<?>> getTypes(FhirVersion version) {
        return Collections.unmodifiableSet(TYPES_BY_VERSION.get(version));
    }

    public static boolean exists(Class<?> baseType, FhirVersion version) {
        return TYPES_BY_VERSION.get(version).contains(baseType);
    }

    /**
     * The release class of a resource type: the class nested in it and named after the release
     * ({@code Encounter.R4}) — static, concrete and a {@link Resource} — or {@code null} when the
     * type declares none. This is the one definition of the convention: {@code ForgeCoreBootstrap}
     * registers by it and {@code ForgeMapper} reads by it, so a release class needs no list.
     */
    public static Class<? extends Resource> releaseClass(Class<?> type, FhirVersion version) {
        if (type == null || version == null || !Resource.class.isAssignableFrom(type)) {
            return null;
        }
        for (Class<?> nested : type.getDeclaredClasses()) {
            if (nested.getSimpleName().equals(version.name())
                    && Resource.class.isAssignableFrom(nested)
                    && Modifier.isStatic(nested.getModifiers())
                    && !Modifier.isAbstract(nested.getModifiers())) {
                return nested.asSubclass(Resource.class);
            }
        }
        return null;
    }

    /** The release a release class is of ({@code Encounter.R4} → R4); {@code null} for any other class. */
    public static FhirVersion releaseOf(Class<?> type) {
        Class<?> outer = type == null ? null : type.getEnclosingClass();
        if (outer == null) {
            return null;
        }
        for (FhirVersion version : FhirVersion.values()) {
            if (releaseClass(outer, version) == type) {
                return version;
            }
        }
        return null;
    }

    public static Class<?> getVersionClass(Class<?> baseType, FhirVersion version) {
        Map<FhirVersion, Class<?>> byVersion = VERSION_SUBCLASSES.get(baseType);
        return byVersion == null ? null : byVersion.get(version);
    }
}
