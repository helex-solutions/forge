package org.helex.forge.jackson;

import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.registry.ForgeVersionRegistry;
import org.helex.forge.resource.Resource;

/**
 * The link between a FHIR {@code resourceType} and the Forge class that models it: the class of
 * that name in {@code org.helex.forge.resource}, or else a resource-like logical model a Forge
 * model jar names through a {@link ResourceTypeProvider}.
 *
 * <p>No registry and no list to keep in step for FHIR resources. A resource Forge models is a
 * concrete {@link Resource} in that package, generated or hand-written, and that is exactly the set
 * a {@code resourceType} may name. A logical model is added by its own jar, never by forge-core.
 *
 * <p>A type's shape in another FHIR release is the class nested in it and named after the release
 * ({@code Encounter.R4}), whether or not it extends the class it is nested in. It has the same
 * {@code resourceType}, and is the class read into when that release is asked for — except for
 * the few types a release names otherwise ({@link #RENAMED}): R4's {@code DeviceUseStatement} is
 * R5's {@code DeviceUsage}, and its class {@code DeviceUsage.R4} is read from and written as {@code
 * "resourceType": "DeviceUseStatement"}.
 */
final class ResourceTypes {

    private static final String PACKAGE = Resource.class.getPackageName();

    /**
     * The resource types a release names otherwise than the release Forge is generated from: the
     * release's name → the class's name. From HL7's cross-version element maps.
     */
    private static final Map<FhirVersion, Map<String, String>> RENAMED =
            Map.of(FhirVersion.R4, Map.of("DeviceUseStatement", "DeviceUsage", "RequestGroup", "RequestOrchestration"));

    /** Names that resolved. Unknown names are not kept: they come from the input and are unbounded. */
    private static final Map<String, Class<? extends Resource>> BY_NAME = new ConcurrentHashMap<>();

    private static final ClassValue<String> NAMES = new ClassValue<>() {
        @Override
        protected String computeValue(Class<?> type) {
            for (Class<?> c = type; c != null; c = c.getSuperclass()) {
                if (isModelled(c)) {
                    return c.getSimpleName();
                }
                if (isReleaseClass(c)) {
                    return releaseName(c);
                }
                for (Map.Entry<String, Class<? extends Resource>> e : provided().entrySet()) {
                    if (e.getValue() == c) {
                        return e.getKey();
                    }
                }
            }
            return "";
        }
    };

    /** The providers' names, read once; a FHIR resource of the same name is never shadowed. */
    private static volatile Map<String, Class<? extends Resource>> provided;

    private ResourceTypes() {}

    private static Map<String, Class<? extends Resource>> provided() {
        Map<String, Class<? extends Resource>> p = provided;
        if (p == null) {
            synchronized (ResourceTypes.class) {
                p = provided;
                if (p == null) {
                    Map<String, Class<? extends Resource>> all = new HashMap<>();
                    for (ResourceTypeProvider provider :
                            ServiceLoader.load(ResourceTypeProvider.class, ResourceTypes.class.getClassLoader())) {
                        provider.resourceTypes().forEach((name, type) -> {
                            Class<? extends Resource> before = all.putIfAbsent(name, type);
                            if (before != null && before != type) {
                                throw new IllegalStateException("resourceType " + name + " is named by two providers: "
                                        + before.getName() + " and " + type.getName());
                            }
                        });
                    }
                    p = Map.copyOf(all);
                    provided = p;
                }
            }
        }
        return p;
    }

    /** The Forge class for {@code resourceType}, or {@code null} when Forge models no such resource. */
    static Class<? extends Resource> classOf(String resourceType) {
        if (!isTypeName(resourceType)) {
            return null;
        }
        Class<? extends Resource> known = BY_NAME.get(resourceType);
        if (known != null) {
            return known;
        }
        try {
            Class<?> found = Class.forName(PACKAGE + '.' + resourceType, false, Resource.class.getClassLoader());
            if (!isModelled(found)) {
                return providedClassOf(resourceType);
            }
            Class<? extends Resource> resolved = found.asSubclass(Resource.class);
            BY_NAME.put(resourceType, resolved);
            return resolved;
        } catch (ClassNotFoundException | LinkageError e) {
            // LinkageError: a name that differs only in case from a class file, on a file system
            // that does not tell the two apart.
            return providedClassOf(resourceType);
        }
    }

    /**
     * The Forge class for {@code resourceType} as {@code release} has it: the class nested in the
     * type's class and named after the release, or the type's class itself when it has none —
     * because the release is the one Forge is generated from, or because that shape is not
     * modelled yet. {@code null} when Forge models no such resource.
     */
    static Class<? extends Resource> classOf(String resourceType, FhirVersion release) {
        String renamed =
                release == null ? null : RENAMED.getOrDefault(release, Map.of()).get(resourceType);
        Class<? extends Resource> type = classOf(renamed != null ? renamed : resourceType);
        if (type == null || release == null) {
            return type;
        }
        if (renamed == null && RENAMED.getOrDefault(release, Map.of()).containsValue(resourceType)) {
            // R4 has no DeviceUsage: the name is not one of that release.
            return null;
        }
        Class<? extends Resource> inRelease = ForgeVersionRegistry.releaseClass(type, release);
        return inRelease == null ? type : inRelease;
    }

    /**
     * A release class: a concrete resource nested in a resource Forge models and named after a
     * release ({@code Encounter.R4}), by {@link ForgeVersionRegistry#releaseClass}.
     */
    private static boolean isReleaseClass(Class<?> c) {
        Class<?> outer = c.getEnclosingClass();
        return outer != null && isModelled(outer) && ForgeVersionRegistry.releaseOf(c) != null;
    }

    /** The name a release class's own release gives its type: the type its definition is of. */
    private static String releaseName(Class<?> c) {
        String outer = c.getEnclosingClass().getSimpleName();
        FhirVersion release = ForgeVersionRegistry.releaseOf(c);
        for (Map.Entry<String, String> e :
                RENAMED.getOrDefault(release, Map.of()).entrySet()) {
            if (e.getValue().equals(outer)) {
                return e.getKey();
            }
        }
        return outer;
    }

    private static Class<? extends Resource> providedClassOf(String resourceType) {
        Class<? extends Resource> type = provided().get(resourceType);
        if (type != null) {
            BY_NAME.put(resourceType, type);
        }
        return type;
    }

    /**
     * The {@code resourceType} of {@code type}, or {@code null} when it is not a resource Forge
     * models. A release class ({@code Patient.R4}, {@code Encounter.R4}) is named after the resource
     * it is nested in, and a consumer's own subclass after the Forge resource it extends.
     */
    static String nameOf(Class<?> type) {
        String name = NAMES.get(type);
        return name.isEmpty() ? null : name;
    }

    private static boolean isModelled(Class<?> c) {
        return Resource.class.isAssignableFrom(c)
                && PACKAGE.equals(c.getPackageName())
                && c.getEnclosingClass() == null
                && (!Modifier.isAbstract(c.getModifiers()) || hasReleaseClass(c));
    }

    /**
     * A type's abstract class is modelled when it nests the class of a release ({@code Observation}
     * and {@code Observation.R5}): its objects are of those classes. {@code Resource} and {@code
     * DomainResource} nest none.
     */
    private static boolean hasReleaseClass(Class<?> c) {
        for (FhirVersion version : FhirVersion.values()) {
            if (ForgeVersionRegistry.releaseClass(c, version) != null) {
                return true;
            }
        }
        return false;
    }

    /** Letters and digits only, so a {@code resourceType} can never reach into another package. */
    private static boolean isTypeName(String name) {
        if (name == null || name.isEmpty() || name.length() > 64) {
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            boolean letter = (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
            if (!(letter || (i > 0 && c >= '0' && c <= '9'))) {
                return false;
            }
        }
        return true;
    }
}
