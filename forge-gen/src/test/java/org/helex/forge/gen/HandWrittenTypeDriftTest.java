package org.helex.forge.gen;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Set;
import org.helex.forge.registry.ForgeCoreBootstrap;
import org.helex.forge.registry.ForgeUrls;
import org.junit.jupiter.api.Test;

/**
 * Drift guard: the {@link ForgeGenerator#HAND_WRITTEN_TYPES} allow-list is maintained by hand,
 * but it must stay in sync with whatever {@link ForgeCoreBootstrap} registers. This test
 * initializes the bootstrap and asserts that every hand-written type known at runtime is also
 * present in the generator's static set.
 */
class HandWrittenTypeDriftTest {

    @Test
    void generatorAllowListMatchesBootstrapRegistrations() {
        ForgeCoreBootstrap.reset();
        ForgeCoreBootstrap.init();

        Set<String> runtime = new HashSet<>();
        for (Class<?> c : ForgeUrls.all().values()) {
            // Extensions are emitted per-IG under org.helex.forge.extension.* and live outside
            // the scope of the generator's field-type allow-list — the generator never resolves
            // a field against an extension type. Skip them in the drift comparison.
            if (c.getPackageName().startsWith("org.helex.forge.extension.")) {
                continue;
            }
            runtime.add(c.getSimpleName());
        }
        // Element / Resource / DomainResource are base classes — ForgeCoreBootstrap does not
        // register them (they are never emitted or referenced by URL). The generator's
        // allow-list includes them because fields referencing them would otherwise be dropped.
        runtime.add("Element");
        runtime.add("Resource");
        runtime.add("DomainResource");

        assertThat(ForgeGenerator.HAND_WRITTEN_TYPES)
                .as("ForgeGenerator.HAND_WRITTEN_TYPES must cover every hand-written type in the bootstrap")
                .containsAll(runtime);
    }
}
