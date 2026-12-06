package org.helex.forge.registry;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Bidirectional lookup between canonical FHIR StructureDefinition URLs and Forge classes.
 *
 * <p>Populated at class-load time by generated code (see {@code forge-gen}), and augmented at
 * runtime for tenant-specific extensions loaded from the terminology server.
 *
 * <p>This class is thread-safe for the common case where the map is populated once during
 * startup and then read many times.
 */
public final class ForgeUrls {

    private static final Map<String, Class<?>> URL_TO_CLASS = new HashMap<>();
    private static final Map<Class<?>, String> CLASS_TO_URL = new HashMap<>();

    private ForgeUrls() {}

    public static synchronized void register(String url, Class<?> clazz) {
        URL_TO_CLASS.put(url, clazz);
        CLASS_TO_URL.put(clazz, url);
    }

    public static Optional<Class<?>> getClass(String url) {
        return Optional.ofNullable(URL_TO_CLASS.get(url));
    }

    public static Optional<String> getUrl(Class<?> clazz) {
        return Optional.ofNullable(CLASS_TO_URL.get(clazz));
    }

    public static Map<String, Class<?>> all() {
        return Collections.unmodifiableMap(URL_TO_CLASS);
    }
}
