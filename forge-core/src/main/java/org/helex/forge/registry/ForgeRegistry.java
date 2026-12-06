package org.helex.forge.registry;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import org.helex.forge.validation.ForgeDescriptor;

/**
 * Unified Forge registry — holds type descriptors, entity descriptors and FHIR resource
 * registrations.
 *
 * <p>Merged from the {@code TypeForge} and {@code ModelRegistry} concepts described in {@code
 * docs/architecture/fhir/13-model-registry.md}. This registry is consumed by {@code
 * ForgeValidator} (phase 1) and by the JSONB bridge in {@code commons-anvil} (via {@code
 * AnvilBeanProcessor}).
 *
 * <p>Bootstrap skeleton — storage only, no lookup helpers beyond the basics.
 */
public class ForgeRegistry {

    private final Map<Class<?>, ForgeDescriptor<?>> typeDescriptors = new HashMap<>();
    private final Map<String, ForgeDescriptor<?>> entityDescriptors = new HashMap<>();

    public <T> ForgeRegistry register(Class<T> type, Consumer<ForgeDescriptor<T>> configure) {
        ForgeDescriptor<T> descriptor = new ForgeDescriptor<>(type);
        configure.accept(descriptor);
        typeDescriptors.put(type, descriptor);
        return this;
    }

    public ForgeRegistry registerEntity(String entityPath, Consumer<ForgeDescriptor<Object>> configure) {
        ForgeDescriptor<Object> descriptor = new ForgeDescriptor<>(Object.class);
        configure.accept(descriptor);
        entityDescriptors.put(entityPath, descriptor);
        return this;
    }

    /**
     * The descriptor of {@code type}, or of its nearest superclass that has one: a descriptor
     * registered for a type's own class ({@code Patient}) applies to every release's
     * ({@code Patient.R5}), and one registered for a release's class wins for that release.
     */
    public Optional<ForgeDescriptor<?>> getTypeDescriptor(Class<?> type) {
        for (Class<?> c = type; c != null && c != Object.class; c = c.getSuperclass()) {
            ForgeDescriptor<?> found = typeDescriptors.get(c);
            if (found != null) {
                return Optional.of(found);
            }
        }
        return Optional.empty();
    }

    public Optional<ForgeDescriptor<?>> getEntityDescriptor(String entityPath) {
        return Optional.ofNullable(entityDescriptors.get(entityPath));
    }
}
