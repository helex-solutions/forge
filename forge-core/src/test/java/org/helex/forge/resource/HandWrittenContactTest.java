package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.ExtendedContactDetail;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.jackson.ForgeElementOrder;
import org.helex.forge.jackson.ForgeMapper;
import org.junit.jupiter.api.Test;

/**
 * {@code contact} on the two hand-written resources that used to defer it.
 *
 * <p>{@code Patient} and {@code Organization} are hand-written in forge-core, so the generator's
 * nested backbones never reach them: closing their {@code contact} gap is this file's subject, and
 * it is the one thing forge-gen could not do. The two are not the same shape — R5 made
 * {@code Organization.contact} an {@link ExtendedContactDetail} while {@code Patient.contact} is
 * still a backbone element — which is exactly why both were deferred together and have to be
 * asserted apart.
 *
 * <p>Field declaration order is the serialisation order ({@code ForgeElementOrder} reads declared
 * fields in order), so where each new field sits among its siblings is load-bearing, not cosmetic.
 * The position assertions are here for that reason.
 */
class HandWrittenContactTest {

    @Test
    void patientContactIsABackboneElementHoldingItsOwnFields() {
        Patient.R5.Contact contact = new Patient.R5.Contact()
                .setRelationship(List.of(new CodeableConcept()
                        .setCoding(List.of(new Coding()
                                .setSystem("http://terminology.hl7.org/CodeSystem/v2-0131")
                                .setCode("C")))))
                .setName(new HumanName().setFamily("Tamm").setGiven(List.of("Mari")))
                .setTelecom(List.of(new ContactPoint().setSystem("phone").setValue("+372 5555 0000")))
                .setGender("female");

        assertThat(contact).isInstanceOf(BackboneElement.class);
        assertThat(contact.getName().getFamily()).isEqualTo("Tamm");
        assertThat(contact.getRelationship().get(0).getCoding().get(0).getCode())
                .isEqualTo("C");
        assertThat(contact.getTelecom().get(0).getValue()).isEqualTo("+372 5555 0000");
        assertThat(contact.getGender()).isEqualTo("female");
    }

    @Test
    void aPatientContactSurvivesAJsonRoundTrip() {
        String json = """
                {
                  "resourceType": "Patient",
                  "active": true,
                  "contact": [
                    {
                      "relationship": [ { "coding": [ { "code": "C" } ] } ],
                      "name": { "family": "Tamm", "given": [ "Mari" ] },
                      "telecom": [ { "system": "phone", "value": "+372 5555 0000" } ],
                      "gender": "female",
                      "organization": { "reference": "Organization/1" },
                      "period": { "start": "2024-01-01T00:00:00Z" }
                    }
                  ]
                }
                """;

        Patient.R5 read = ForgeMapper.fromJson(json, Patient.R5.class);

        assertThat(read.getContact()).hasSize(1);
        Patient.R5.Contact contact = read.getContact().get(0);
        assertThat(contact.getName().getGiven()).containsExactly("Mari");
        assertThat(contact.getGender()).isEqualTo("female");
        assertThat(contact.getOrganization().getReference()).isEqualTo("Organization/1");
        assertThat(contact.getPeriod().getStart()).isNotNull();

        String written = ForgeMapper.toJson(read);
        assertThat(written).contains("Tamm").contains("+372 5555 0000").contains("Organization/1");
        assertThat(ForgeMapper.toJson(ForgeMapper.fromJson(written, Patient.class)))
                .as("write→read→write is stable")
                .isEqualTo(written);
    }

    @Test
    void patientContactSitsBetweenPhotoAndCommunication() {
        // https://hl7.org/fhir/patient.html, in its own order.
        List<String> order = ForgeElementOrder.of(Patient.R5.class);

        assertThat(order).contains("contact");
        assertThat(ForgeElementOrder.indexOf(Patient.R5.class, "contact"))
                .isGreaterThan(ForgeElementOrder.indexOf(Patient.R5.class, "photo"))
                .isLessThan(ForgeElementOrder.indexOf(Patient.R5.class, "communication"));
    }

    @Test
    void organizationContactIsAnExtendedContactDetailNotABackbone() {
        // R5 replaced the R4 backbone with the datatype, which carries the same four fields plus a
        // coded purpose. Forge's generated resources are R5, and so is this hand-written one.
        String json = """
                {
                  "resourceType": "Organization",
                  "name": "Helex Clinic",
                  "contact": [
                    {
                      "purpose": { "coding": [ { "code": "BILL" } ] },
                      "telecom": [ { "system": "email", "value": "billing@example.org" } ]
                    }
                  ]
                }
                """;

        Organization.R5 read = ForgeMapper.fromJson(json, Organization.R5.class);

        assertThat(read.getContact()).hasSize(1);
        ExtendedContactDetail contact = read.getContact().get(0);
        assertThat(contact).isNotInstanceOf(BackboneElement.class);
        assertThat(contact.getPurpose().getCoding().get(0).getCode()).isEqualTo("BILL");
        assertThat(contact.getTelecom().get(0).getValue()).isEqualTo("billing@example.org");

        String written = ForgeMapper.toJson(read);
        assertThat(ForgeMapper.toJson(ForgeMapper.fromJson(written, Organization.class)))
                .as("write→read→write is stable")
                .isEqualTo(written);
    }

    @Test
    void organizationQualificationIsABackboneElementAndComesLast() {
        // The only other element R5 Organization has and this class did not. Typing contact while
        // leaving it out would have left the resource one field short of the spec, in a file nobody
        // reads twice.
        String json = """
                {
                  "resourceType": "Organization",
                  "name": "Helex Clinic",
                  "qualification": [
                    {
                      "code": { "coding": [ { "code": "L1" } ] },
                      "issuer": { "reference": "Organization/issuer-1" }
                    }
                  ]
                }
                """;

        Organization.R5 read = ForgeMapper.fromJson(json, Organization.R5.class);

        assertThat(read.getQualification()).hasSize(1);
        Organization.R5.Qualification qualification = read.getQualification().get(0);
        assertThat(qualification).isInstanceOf(BackboneElement.class);
        assertThat(qualification.getCode().getCoding().get(0).getCode()).isEqualTo("L1");
        assertThat(qualification.getIssuer().getReference()).isEqualTo("Organization/issuer-1");

        List<String> order = ForgeElementOrder.of(Organization.R5.class);
        assertThat(order.get(order.size() - 1)).isEqualTo("qualification");
        assertThat(ForgeElementOrder.indexOf(Organization.R5.class, "contact"))
                .as("contact comes after description and before partOf")
                .isGreaterThan(ForgeElementOrder.indexOf(Organization.R5.class, "description"))
                .isLessThan(ForgeElementOrder.indexOf(Organization.R5.class, "partOf"));
    }
}
