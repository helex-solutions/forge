package org.helex.forge.extension;

import static org.assertj.core.api.Assertions.assertThat;

import org.helex.forge.extension.helex.AnonymousServiceCategoryExtension;
import org.helex.forge.extension.helex.MotherGivenNameExtension;
import org.helex.forge.extension.helex.PatientGpStatusExtension;
import org.helex.forge.extension.helex.PatientIdentificationExtension;
import org.helex.forge.extension.helex.PatientInsuranceExtension;
import org.helex.forge.extension.helex.PatientRegistrationCommentExtension;
import org.helex.forge.extension.helex.PatientResidencyExtension;
import org.helex.forge.extension.helex.PatientTypeExtension;
import org.helex.forge.extension.helex.PatronymicNameExtension;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeCoreBootstrap;
import org.helex.forge.registry.ForgeUrls;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Jackson round-trip + {@link ForgeUrls} registration tests for the HelexEMR-specific Patient
 * extensions (the Estonian ones are covered in forge-ee). Extensions with an authoritative HL7-UV definition (e.g.
 * {@code patient-animal}) are NOT duplicated here — consumers use the corresponding class under
 * {@code org.helex.forge.extension.hl7} and the coverage lives in
 * {@code UvExtensionRegistrationTest}.
 */
@DisplayName("HelexEMR Patient extensions — round-trip + registration")
class PatientExtensionRoundTripTest {

    @BeforeAll
    static void bootstrap() {
        ForgeCoreBootstrap.init();
    }

    // ---- registration ----------------------------------------------------------------------

    @Test
    @DisplayName("HelexEMR Patient extensions are registered in ForgeUrls")
    void registration() {
        assertThat(ForgeUrls.getUrl(PatientTypeExtension.class))
                .contains("https://helex.org/fhir/StructureDefinition/patient-type");
        assertThat(ForgeUrls.getUrl(AnonymousServiceCategoryExtension.class))
                .contains("https://helex.org/fhir/StructureDefinition/patient-anonymous-service-category");
        assertThat(ForgeUrls.getUrl(MotherGivenNameExtension.class))
                .contains("https://helex.org/fhir/StructureDefinition/patient-mother-given-name");
        assertThat(ForgeUrls.getUrl(PatronymicNameExtension.class))
                .contains("https://helex.org/fhir/StructureDefinition/human-name-patronymic");
    }

    @Test
    @DisplayName("ExtensionModel.getUrl() resolves through the registry")
    void extensionModelGetUrl() {
        assertThat(new PatientTypeExtension().getUrl())
                .isEqualTo("https://helex.org/fhir/StructureDefinition/patient-type");
        assertThat(new AnonymousServiceCategoryExtension().getUrl())
                .isEqualTo("https://helex.org/fhir/StructureDefinition/patient-anonymous-service-category");
        assertThat(new PatientResidencyExtension().getUrl())
                .isEqualTo("https://helex.org/fhir/StructureDefinition/patient-residency");
        assertThat(new PatientIdentificationExtension().getUrl())
                .isEqualTo("https://helex.org/fhir/StructureDefinition/patient-identification");
        assertThat(new PatientInsuranceExtension().getUrl())
                .isEqualTo("https://helex.org/fhir/StructureDefinition/patient-insurance");
        assertThat(new PatientGpStatusExtension().getUrl())
                .isEqualTo("https://helex.org/fhir/StructureDefinition/patient-gp-status");
        assertThat(new PatientRegistrationCommentExtension().getUrl())
                .isEqualTo("https://helex.org/fhir/StructureDefinition/patient-registration-comment");
    }

    // ---- round-trip ------------------------------------------------------------------------

    @Test
    @DisplayName("PatientTypeExtension — simple code value, as mpi's patient-type-sd.fsh declares it")
    void patientTypeRoundTrip() {
        PatientTypeExtension ext = new PatientTypeExtension().setValue("resident");
        assertRoundTrip(ext, PatientTypeExtension.class);
    }

    @Test
    @DisplayName("PatientResidencyExtension — residence country is its own extension, not a patient-type child")
    void patientResidencyRoundTrip() {
        PatientResidencyExtension ext = new PatientResidencyExtension().setValue("EE");
        assertRoundTrip(ext, PatientResidencyExtension.class);
    }

    @Test
    @DisplayName("PatientIdentificationExtension — method + the document it was established with")
    void patientIdentificationRoundTrip() {
        PatientIdentificationExtension ext = new PatientIdentificationExtension()
                .setMethod(new PatientIdentificationExtension.Method().setValue("document"))
                .setDocumentType(new PatientIdentificationExtension.DocumentType().setValue("id-card"))
                .setDocumentNumber(new PatientIdentificationExtension.DocumentNumber().setValue("AA1234567"))
                .setDocumentValidFrom(new PatientIdentificationExtension.DocumentValidFrom()
                        .setValue(java.time.LocalDate.of(2020, 1, 1)))
                .setDocumentValidUntil(new PatientIdentificationExtension.DocumentValidUntil()
                        .setValue(java.time.LocalDate.of(2030, 1, 1)));
        assertRoundTrip(ext, PatientIdentificationExtension.class);
    }

    @Test
    @DisplayName("PatientIdentificationExtension — method only (identity accepted on the patient's word)")
    void patientIdentificationMethodOnly() {
        PatientIdentificationExtension ext = new PatientIdentificationExtension()
                .setMethod(new PatientIdentificationExtension.Method().setValue("statement"));
        assertRoundTrip(ext, PatientIdentificationExtension.class);
    }

    @Test
    @DisplayName("PatientInsuranceExtension — cached status + when it was checked")
    void patientInsuranceRoundTrip() {
        PatientInsuranceExtension ext = new PatientInsuranceExtension()
                .setStatus(new PatientInsuranceExtension.Status().setValue("covered"))
                .setCheckedAt(new PatientInsuranceExtension.CheckedAt()
                        .setValue(java.time.OffsetDateTime.parse("2026-09-18T07:00:00Z")));
        assertRoundTrip(ext, PatientInsuranceExtension.class);
    }

    @Test
    @DisplayName("PatientGpStatusExtension — simple code value")
    void patientGpStatusRoundTrip() {
        PatientGpStatusExtension ext = new PatientGpStatusExtension().setValue("enrolled-to-practice");
        assertRoundTrip(ext, PatientGpStatusExtension.class);
    }

    @Test
    @DisplayName("PatientRegistrationCommentExtension — simple string value")
    void patientRegistrationCommentRoundTrip() {
        PatientRegistrationCommentExtension ext =
                new PatientRegistrationCommentExtension().setValue("Registered at the front desk.");
        assertRoundTrip(ext, PatientRegistrationCommentExtension.class);
    }

    @Test
    @DisplayName("AnonymousServiceCategoryExtension — simple code value")
    void anonymousCategoryRoundTrip() {
        AnonymousServiceCategoryExtension ext = new AnonymousServiceCategoryExtension().setValue("hiv");
        assertRoundTrip(ext, AnonymousServiceCategoryExtension.class);
    }

    @Test
    @DisplayName("MotherGivenNameExtension — simple string value (IL ben/bat identification)")
    void motherGivenNameRoundTrip() {
        // Distinct from hl7.PatientMothersMaidenNameExtension which carries the mother's
        // maiden FAMILY name; this one carries the mother's GIVEN name.
        MotherGivenNameExtension ext = new MotherGivenNameExtension().setValue("Sarah");
        assertRoundTrip(ext, MotherGivenNameExtension.class);
    }

    @Test
    @DisplayName("PatronymicNameExtension — simple string on HumanName (UZ/RU/BY/UA/KZ cultures)")
    void patronymicNameRoundTrip() {
        PatronymicNameExtension ext = new PatronymicNameExtension().setValue("Ivanovna");
        assertRoundTrip(ext, PatronymicNameExtension.class);
    }

    // ---- helper ---------------------------------------------------------------------------

    private static <T> void assertRoundTrip(T value, Class<T> type) {
        String json = ForgeMapper.toJson(value);
        T back = ForgeMapper.fromJson(json, type);
        String json2 = ForgeMapper.toJson(back);
        assertThat(json2).isEqualTo(json);
    }
}
