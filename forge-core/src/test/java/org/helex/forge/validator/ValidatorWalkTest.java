package org.helex.forge.validator;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.helex.forge.datatype.DateTimeWithPrecision;
import org.helex.forge.datatype.Element;
import org.helex.forge.datatype.Extension;
import org.helex.forge.datatype.FhirDate;
import org.helex.forge.datatype.FhirDateTime;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.resource.Patient;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;
import org.junit.jupiter.api.Test;

/**
 * Proves that {@link ForgeValidator} discovers {@link Validatable} instances during the walk
 * and aggregates their errors with correctly-prefixed paths.
 */
class ValidatorWalkTest {

    /** Throwaway {@link Validatable} datatype used as a reflection-walked fixture. */
    static class Flag extends Element implements Validatable {
        public String value;

        @Override
        public List<ValidationError> validate(TerminologyClient tc) {
            List<ValidationError> errors = new ArrayList<>();
            if (value == null || value.isEmpty()) {
                errors.add(new ValidationError("value", "flag-1", "Flag.value is required"));
            }
            return errors;
        }
    }

    @Test
    void validatableClassErrorIsAggregatedWithEmptyPath() {
        ForgeValidator validator = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);
        List<ValidationError> errors = validator.validate(new Flag(), "");
        assertThat(errors).hasSize(1);
        assertThat(errors.get(0).path()).isEqualTo("value");
        assertThat(errors.get(0).code()).isEqualTo("flag-1");
    }

    @Test
    void validatableClassErrorIsAggregatedWithEntityPathPrefix() {
        ForgeValidator validator = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);
        List<ValidationError> errors = validator.validate(new Flag(), "mpi.patient");
        assertThat(errors).hasSize(1);
        assertThat(errors.get(0).path()).isEqualTo("mpi.patient.value");
    }

    @Test
    void extensionExt1InvariantCatchesMultipleValueSlots() {
        ForgeValidator validator = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);
        Extension ext =
                new Extension("http://example.org/x").setValueString("foo").setValueInteger(42);

        List<ValidationError> errors = validator.validate(ext, null);
        assertThat(errors).extracting(ValidationError::code).contains("ext-1");
    }

    @Test
    void walkRecursesThroughPatientIntoExtensionAndCollectsErrors() {
        // Patient carries an extension with two value[x] slots — the walker should find the
        // Extension inside the list, call its validate(), and path-prefix the error into
        // patient.extension[0].value.
        ForgeValidator validator = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);

        Patient.R5 patient = new Patient.R5();
        patient.setExtension(List.of(
                new Extension("http://example.org/x").setValueString("foo").setValueBoolean(true)));

        List<ValidationError> errors = validator.validate(patient, "mpi.patient");
        assertThat(errors).extracting(ValidationError::code).contains("ext-1");
        assertThat(errors).extracting(ValidationError::path).anyMatch(p -> p.startsWith("mpi.patient.extension[0]"));
    }

    /** An entity as a module writes it: plain fields, one of them a {@link DateTimeWithPrecision}. */
    static class Person extends Element {
        public DateTimeWithPrecision birth;
    }

    @Test
    void walkFindsTheRulesOfADateTimeWithPrecision() {
        ForgeValidator validator = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);
        Person person = new Person();
        person.birth = new DateTimeWithPrecision().setYear(1973).setMonth(2).setPrecision("year");

        List<ValidationError> errors = validator.validate(person, "mpi.patient");

        assertThat(errors).extracting(ValidationError::code).containsExactly("dtp-4");
        assertThat(errors).extracting(ValidationError::path).containsExactly("mpi.patient.birth.month");
    }

    @Test
    void walkPassesThroughDatesThatKeepTheirPrecision() {
        // FhirDate and FhirDateTime are values, not Elements: the walker meets them as fields of a
        // resource and has nothing to find in them.
        ForgeValidator validator = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);
        Patient.R5 patient = new Patient.R5()
                .setBirthDate(FhirDate.parse("1973"))
                .setDeceasedDateTime(FhirDateTime.parse("2026-01-01T00:30:00+02:00"));

        assertThat(validator.validate(patient, "mpi.patient")).isEmpty();
    }
}
