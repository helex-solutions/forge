package org.helex.forge;

import static org.assertj.core.api.Assertions.assertThat;

import org.helex.forge.datatype.LocalizedName;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.registry.ForgeUrls;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeDescriptor;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validator.ForgeValidator;
import org.junit.jupiter.api.Test;

/**
 * End-to-end smoke test that wires the main forge-core components together. Its purpose is to
 * catch wiring regressions during the bootstrap phase — not to exercise validation semantics.
 */
class ForgeCoreSmokeTest {

    @Test
    void localizedNameRoundTripsThroughForgeMapper() {
        LocalizedName name = new LocalizedName().add("en", "John Doe").add("et", "Juhan Tamm");

        String json = ForgeMapper.toJson(name);
        LocalizedName back = ForgeMapper.fromJson(json, LocalizedName.class);

        assertThat(back.get("en", "et")).isEqualTo("John Doe");
        assertThat(back.get("ru", "et")).isEqualTo("Juhan Tamm");
        assertThat(back.get("fr", "ja")).isNotEmpty();
    }

    @Test
    void forgeUrlsIsBidirectional() {
        // Use a scratch class outside the built-in registry so this test cannot collide with
        // ForgeCoreBootstrap's registrations. Bidirectional lookup is the contract under test.
        String url = "http://example.org/forge-test/Sample";
        ForgeUrls.register(url, SampleType.class);

        assertThat(ForgeUrls.getClass(url)).contains(SampleType.class);
        assertThat(ForgeUrls.getUrl(SampleType.class)).contains(url);
    }

    /** Local fixture — kept inside the test so it cannot pollute production classpath lookups. */
    private static final class SampleType {}

    @Test
    void fhirVersionEnumCoversR4R5R6() {
        assertThat(FhirVersion.values()).containsExactly(FhirVersion.R4, FhirVersion.R5, FhirVersion.R6);
    }

    @Test
    void registryAcceptsTypeDescriptorsAndDescribesThem() {
        ForgeRegistry registry = new ForgeRegistry();

        registry.register(
                LocalizedName.class,
                desc -> desc.required("en")
                        .binding("en", "http://example.org/ValueSet/lang", BindingStrength.PREFERRED));

        ForgeDescriptor<?> descriptor =
                registry.getTypeDescriptor(LocalizedName.class).orElseThrow();
        assertThat(descriptor.getType()).isEqualTo(LocalizedName.class);
        assertThat(descriptor.rules()).hasSize(2);
    }

    @Test
    void validatorReturnsEmptyListForUnknownValue() {
        ForgeValidator validator = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);
        assertThat(validator.validate(new LocalizedName().add("en", "x"), null)).isEmpty();
    }
}
