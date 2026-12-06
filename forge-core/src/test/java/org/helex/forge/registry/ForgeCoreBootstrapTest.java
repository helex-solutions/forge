package org.helex.forge.registry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ServiceLoader;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Extension;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.LocalizedName;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.resource.Encounter;
import org.helex.forge.resource.EpisodeOfCare;
import org.helex.forge.resource.HealthcareService;
import org.helex.forge.resource.Location;
import org.helex.forge.resource.Observation;
import org.helex.forge.resource.Organization;
import org.helex.forge.resource.Patient;
import org.helex.forge.resource.Practitioner;
import org.helex.forge.resource.PractitionerRole;
import org.helex.forge.resource.RelatedPerson;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Checks that {@link ForgeCoreBootstrap#init()} populates {@link ForgeUrls} and
 * {@link ForgeVersionRegistry} for every built-in hand-written type.
 */
class ForgeCoreBootstrapTest {

    @BeforeEach
    void resetAndInit() {
        ForgeCoreBootstrap.reset();
        ForgeCoreBootstrap.init();
    }

    @Test
    void urlsAreRegisteredForDatatypes() {
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/Identifier"))
                .contains(Identifier.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/HumanName"))
                .contains(HumanName.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/Address"))
                .contains(Address.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/CodeableConcept"))
                .contains(CodeableConcept.class);
    }

    @Test
    void urlsAreRegisteredForResources() {
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/Patient"))
                .contains(Patient.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/Practitioner"))
                .contains(Practitioner.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/PractitionerRole"))
                .contains(PractitionerRole.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/Organization"))
                .contains(Organization.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/Location"))
                .contains(Location.class);
    }

    @Test
    void urlsAreRegisteredForProfileBaseResources() {
        // These five generated resources are registered so that a national IG's profile URLs
        // (forge-ee's, for one) can resolve to a concrete base class — profile-specific
        // constraints are a ForgeValidator concern, not a registry one.
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/Encounter"))
                .contains(Encounter.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/EpisodeOfCare"))
                .contains(EpisodeOfCare.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/HealthcareService"))
                .contains(HealthcareService.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/Observation"))
                .contains(Observation.class);
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/RelatedPerson"))
                .contains(RelatedPerson.class);
    }

    @Test
    void localizedNameIsRegistered() {
        assertThat(ForgeUrls.getClass("https://helex.org/fhir/StructureDefinition/LocalizedName"))
                .contains(LocalizedName.class);
    }

    @Test
    void versionRegistryKnowsAllFhirVersions() {
        assertThat(ForgeVersionRegistry.exists(Patient.class, FhirVersion.R4)).isTrue();
        assertThat(ForgeVersionRegistry.exists(Patient.class, FhirVersion.R5)).isTrue();
        assertThat(ForgeVersionRegistry.exists(Patient.class, FhirVersion.R6)).isTrue();
    }

    @Test
    void coreAloneRegistersNoNationalUrl() {
        // forge-core is country-neutral: with no ForgeBootstrapContribution on the classpath —
        // forge-core's tests have none — init() registers no national IG's URL. The Estonian IGs'
        // URLs (https://fhir.ee/...) come from forge-ee's EeBootstrap.
        assertThat(ServiceLoader.load(ForgeBootstrapContribution.class)).isEmpty();
        assertThat(ForgeUrls.all().keySet())
                .isNotEmpty()
                .noneMatch(url -> url.contains("fhir.ee") || url.contains(".ee/"));
        assertThat(ForgeUrls.getUrl(Patient.class)).contains("http://hl7.org/fhir/StructureDefinition/Patient");
    }

    @Test
    void coreAloneRegistersNoHl7Extension() {
        // The HL7 standard extensions ship in forge-hl7-extensions, which forge-core's tests do not
        // have: init() registers none of their URLs, and no class of their package.
        assertThatThrownBy(() -> Class.forName("org.helex.forge.extension.hl7.HL7ExtensionsBootstrap"))
                .isInstanceOf(ClassNotFoundException.class);
        assertThat(ForgeUrls.all().values())
                .isNotEmpty()
                .noneMatch(c -> c.getPackageName().startsWith("org.helex.forge.extension.hl7"));
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/patient-religion"))
                .isEmpty();
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/patient-animal"))
                .isEmpty();
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/11179-objectClass"))
                .isEmpty();
    }

    @Test
    void unregisteredHl7ExtensionReadsAsAnUntypedExtension() {
        // Without forge-hl7-extensions an HL7 extension is just an unregistered URL: the resource
        // reads it as the generic Extension it carries, and writes it back unchanged. A consumer
        // that resolves extension URLs to models finds no class for it, as for any unregistered
        // extension (the case UnknownExtension is for).
        String url = "http://hl7.org/fhir/StructureDefinition/patient-religion";
        String json = "{\"resourceType\":\"Patient\",\"extension\":[{\"url\":\"" + url
                + "\",\"valueCodeableConcept\":{\"coding\":[{\"system\":"
                + "\"http://terminology.hl7.org/CodeSystem/v3-ReligiousAffiliation\",\"code\":\"1013\"}]}}]}";
        Patient.R5 patient = ForgeMapper.fromJson(json, Patient.R5.class);

        Extension religion = patient.getExtension(url).orElseThrow();
        assertThat(religion.getValueCodeableConcept().getCoding().get(0).getCode())
                .isEqualTo("1013");
        assertThat(ForgeUrls.getClass(url)).isEmpty();
        assertThat(ForgeMapper.fromJson(ForgeMapper.toJson(patient), Patient.class)
                        .getExtension(url)
                        .orElseThrow()
                        .getValueCodeableConcept()
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("1013");
    }

    @Test
    void initIsIdempotent() {
        int before = ForgeUrls.all().size();
        ForgeCoreBootstrap.init();
        ForgeCoreBootstrap.init();
        int after = ForgeUrls.all().size();
        assertThat(after).isEqualTo(before);
    }
}
