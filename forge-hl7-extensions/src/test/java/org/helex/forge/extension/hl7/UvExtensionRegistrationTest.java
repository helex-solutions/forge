package org.helex.forge.extension.hl7;

import static org.assertj.core.api.Assertions.assertThat;

import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeCoreBootstrap;
import org.helex.forge.registry.ForgeUrls;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Smoke tests for the {@code hl7.fhir.uv.extensions.r5} (v5.2.0) extension bundle generated
 * under {@code org.helex.forge.extension.hl7}.
 *
 * <p>This suite does not exhaustively round-trip every one of the 631 emitted classes — that
 * would be spec-level coverage and defeat the point of the generator. Instead we sample the
 * four "shape families" (simple primitive, simple FHIR datatype, complex with sub-extensions,
 * and a couple of the sharp-edged cases discovered during generation) to prove the machinery.
 */
@DisplayName("hl7.fhir.uv.extensions.r5 — registration + sampled round-trip")
class UvExtensionRegistrationTest {

    @BeforeAll
    static void bootstrap() {
        ForgeCoreBootstrap.reset();
        ForgeCoreBootstrap.init();
    }

    @Test
    @DisplayName("bootstrap registers at least 600 hl7-uv extensions")
    void bulkRegistration() {
        long count = ForgeUrls.all().values().stream()
                .filter(c -> c.getPackageName().equals("org.helex.forge.extension.hl7"))
                .count();
        assertThat(count).isGreaterThanOrEqualTo(600);
    }

    @Test
    @DisplayName("canonical URLs round-trip through ForgeUrls")
    void urlLookup() {
        assertThat(ForgeUrls.getUrl(PatientBirthPlaceExtension.class))
                .contains("http://hl7.org/fhir/StructureDefinition/patient-birthPlace");
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/patient-animal"))
                .contains(PatientAnimalExtension.class);
        // Digit-prefixed IDs get the X- mitigation
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/11179-objectClass"))
                .contains(X11179ObjectClassExtension.class);
    }

    // ---- simple shape: FHIR datatype value -----------------------------------------------

    @Test
    @DisplayName("simple extension — value is a Forge datatype (Address)")
    void simpleDatatypeValue() {
        PatientBirthPlaceExtension ext = new PatientBirthPlaceExtension().setValue(new Address().setCity("Tallinn"));
        assertRoundTrip(ext, PatientBirthPlaceExtension.class);
    }

    // ---- simple shape: primitive value ---------------------------------------------------

    @Test
    @DisplayName("simple extension — primitive String value (markdown)")
    void simplePrimitiveStringValue() {
        ArtifactDescriptionExtension ext = new ArtifactDescriptionExtension().setValue("a long description");
        assertRoundTrip(ext, ArtifactDescriptionExtension.class);
    }

    @Test
    @DisplayName("simple extension — primitive boolean value")
    void simplePrimitiveBoolean() {
        ArtifactIsOwnedExtension ext = new ArtifactIsOwnedExtension().setValue(true);
        assertRoundTrip(ext, ArtifactIsOwnedExtension.class);
    }

    // ---- complex shape: sub-extensions as inner classes ----------------------------------

    @Test
    @DisplayName("complex extension — patient-animal with species + breed + genderStatus")
    void complexWithSubExtensions() {
        PatientAnimalExtension animal = new PatientAnimalExtension()
                .setSpecies(new PatientAnimalExtension.Species()
                        .setValue(new CodeableConcept().setCoding(java.util.List.of(new Coding().setCode("canislf")))))
                .setBreed(new PatientAnimalExtension.Breed()
                        .setValue(new CodeableConcept().setCoding(java.util.List.of(new Coding().setCode("labrador")))))
                .setGenderStatus(new PatientAnimalExtension.GenderStatus()
                        .setValue(
                                new CodeableConcept().setCoding(java.util.List.of(new Coding().setCode("neutered")))));
        assertRoundTrip(animal, PatientAnimalExtension.class);
    }

    // ---- sharp edge: sub-extension named "url" renamed to "urlSub" ------------------------

    @Test
    @DisplayName("complex extension — sub-extension 'url' renamed to avoid ExtensionModel.getUrl()")
    void urlSubExtensionRename() {
        HlaGenotypingResultsGlstringExtension ext = new HlaGenotypingResultsGlstringExtension();
        ext.setUrlSub(new HlaGenotypingResultsGlstringExtension.UrlSub().setValue("http://example.org"));
        ext.setText(new HlaGenotypingResultsGlstringExtension.Text().setValue("glstring"));
        assertRoundTrip(ext, HlaGenotypingResultsGlstringExtension.class);
    }

    // ---- helper -------------------------------------------------------------------------

    private static <T> void assertRoundTrip(T value, Class<T> type) {
        String json = ForgeMapper.toJson(value);
        T back = ForgeMapper.fromJson(json, type);
        String json2 = ForgeMapper.toJson(back);
        assertThat(json2).isEqualTo(json);
    }
}
