package org.helex.forge.validator;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.resource.Patient;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.ValidationError;
import org.junit.jupiter.api.Test;

/**
 * Exercises every code path in {@link ForgeValidator}: field annotations, type descriptors,
 * entity descriptors, terminology binding, recursive walks, and empty-value detection.
 */
class ForgeValidatorTest {

    @Test
    void typeDescriptorRequiredFields_flagMissingOnes() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.register(Identifier.class, desc -> desc.required("system").required("value"));

        ForgeValidator validator = new ForgeValidator(registry, TerminologyClient.NOOP);

        List<ValidationError> errors = validator.validate(new Identifier().setValue("42"), null);

        assertThat(errors).hasSize(1);
        assertThat(errors.get(0).path()).isEqualTo("system");
        assertThat(errors.get(0).code()).isEqualTo("required");
    }

    @Test
    void typeDescriptorRequiredFields_passWhenPresent() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.register(Identifier.class, desc -> desc.required("system").required("value"));

        ForgeValidator validator = new ForgeValidator(registry, TerminologyClient.NOOP);

        List<ValidationError> errors =
                validator.validate(new Identifier().setSystem("http://ni").setValue("42"), null);

        assertThat(errors).isEmpty();
    }

    @Test
    void typeDescriptorPattern_failsOnNonMatchingValue() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.register(Identifier.class, desc -> desc.pattern("value", "\\d+"));

        ForgeValidator validator = new ForgeValidator(registry, TerminologyClient.NOOP);

        List<ValidationError> errors = validator.validate(new Identifier().setValue("abc"), null);

        assertThat(errors).hasSize(1);
        assertThat(errors.get(0).code()).isEqualTo("pattern");
    }

    @Test
    void recursion_walksIntoListsOfForgeTypes() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.register(HumanName.class, desc -> desc.required("family"));

        ForgeValidator validator = new ForgeValidator(registry, TerminologyClient.NOOP);

        Patient.R5 patient = new Patient.R5();
        patient.setName(List.of(
                new HumanName().addGiven("John").setFamily("Doe"),
                new HumanName().addGiven("Anonymous") // missing family
                ));

        List<ValidationError> errors = validator.validate(patient, "mpi.patient");

        assertThat(errors).hasSize(1);
        assertThat(errors.get(0).path()).isEqualTo("mpi.patient.name[1].family");
    }

    @Test
    void recursion_walksIntoNestedReferences() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.register(Identifier.class, desc -> desc.required("system"));

        ForgeValidator validator = new ForgeValidator(registry, TerminologyClient.NOOP);

        Patient.R5 patient = new Patient.R5();
        patient.setIdentifier(List.of(new Identifier().setValue("42"))); // no system

        List<ValidationError> errors = validator.validate(patient, null);

        assertThat(errors).hasSize(1);
        assertThat(errors.get(0).path()).isEqualTo("identifier[0].system");
    }

    @Test
    void entityDescriptor_appliesOnTopOfTypeRules() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.registerEntity("mpi.patient", desc -> desc.required("gender"));

        ForgeValidator validator = new ForgeValidator(registry, TerminologyClient.NOOP);

        Patient.R5 patient = new Patient.R5().setActive(true); // no gender

        List<ValidationError> errors = validator.validate(patient, "mpi.patient");

        assertThat(errors).extracting(ValidationError::path).containsExactly("mpi.patient.gender");
    }

    @Test
    void terminologyBinding_failsWhenCodeRejected() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.registerEntity(
                "mpi.patient",
                desc -> desc.binding(
                        "gender", "http://hl7.org/fhir/ValueSet/administrative-gender", BindingStrength.REQUIRED));

        TerminologyClient strict = (valueSet, system, code) -> "male".equals(code) || "female".equals(code);
        ForgeValidator validator = new ForgeValidator(registry, strict);

        Patient.R5 rejected = new Patient.R5().setGender("banana");
        assertThat(validator.validate(rejected, "mpi.patient")).hasSize(1);

        Patient.R5 accepted = new Patient.R5().setGender("male");
        assertThat(validator.validate(accepted, "mpi.patient")).isEmpty();
    }

    @Test
    void terminologyBinding_onCodeableConceptValidatesAllCodingsForRequiredStrength() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.registerEntity(
                "mpi.patient",
                desc -> desc.binding(
                        "maritalStatus",
                        "http://terminology.hl7.org/CodeSystem/v3-MaritalStatus",
                        BindingStrength.REQUIRED));

        TerminologyClient strict = (valueSet, system, code) -> "M".equals(code);
        ForgeValidator validator = new ForgeValidator(registry, strict);

        Patient.R5 ok = new Patient.R5()
                .setMaritalStatus(new CodeableConcept()
                        .addCoding(new Coding().setSystem("v3-MaritalStatus").setCode("M")));
        assertThat(validator.validate(ok, "mpi.patient")).isEmpty();

        Patient.R5 bad = new Patient.R5()
                .setMaritalStatus(new CodeableConcept()
                        .addCoding(new Coding().setSystem("v3-MaritalStatus").setCode("M"))
                        .addCoding(new Coding().setSystem("v3-MaritalStatus").setCode("X")));
        assertThat(validator.validate(bad, "mpi.patient")).hasSize(1);
    }

    @Test
    void bindingStrengthExample_isNeverValidated() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.registerEntity(
                "mpi.patient", desc -> desc.binding("gender", "http://example.org/vs", BindingStrength.EXAMPLE));

        TerminologyClient rejectAll = (vs, sys, code) -> false;
        ForgeValidator validator = new ForgeValidator(registry, rejectAll);

        List<ValidationError> errors = validator.validate(new Patient.R5().setGender("whatever"), "mpi.patient");

        assertThat(errors).isEmpty();
    }

    @Test
    void nullValueReturnsEmptyErrorList() {
        ForgeValidator validator = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);
        assertThat(validator.validate(null, "mpi.patient")).isEmpty();
    }

    @Test
    void typeDescriptorRequired_detectsEmptyLists() {
        ForgeRegistry registry = new ForgeRegistry();
        registry.register(Patient.class, desc -> desc.required("identifier"));

        ForgeValidator validator = new ForgeValidator(registry, TerminologyClient.NOOP);

        List<ValidationError> errors = validator.validate(new Patient.R5().setIdentifier(List.of()), null);

        assertThat(errors).hasSize(1);
        assertThat(errors.get(0).path()).isEqualTo("identifier");
    }
}
