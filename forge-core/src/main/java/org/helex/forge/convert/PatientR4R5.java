package org.helex.forge.convert;

import org.helex.forge.registry.FhirVersion;
import org.helex.forge.resource.Patient;

/**
 * Patient between R4 and R5.
 *
 * <p>The two releases give a Patient the same elements, each with the same type, so every element
 * goes across under its own name. What differs is inside the datatypes: an extension may hold a
 * {@code CodeableReference} in R5, a type R4 has not. Going to R4 it becomes the complex extension
 * that stands for it; coming back it is a value again.
 *
 * <p>{@code Attachment.size} is a number in R4's JSON and a string in R5's; Forge holds a {@code
 * Long} and writes a number in both (question 11 of {@code docs/release-conversion.md}).
 */
public final class PatientR4R5 {

    private PatientR4R5() {}

    public static Patient.R5 toR5(Patient.R4 source, ConversionReport report) {
        Patient.R4 from = Conversions.copy(source);
        Patient.R5 to = new Patient.R5();
        Conversions.sameShape(Patient.class, from, to);
        // contact is a class of each release's own (R6 adds to it), with what R4 and R5 have alike.
        to.setContact(contacts(from.getContact(), Patient.R5.Contact::new));
        to.setContained(Conversions.contained(from.getContained(), FhirVersion.R4, FhirVersion.R5, report));
        Conversions.valuesToR5(to);
        return to;
    }

    public static Patient.R4 toR4(Patient.R5 source, ConversionReport report) {
        Patient.R5 from = Conversions.copy(source);
        Patient.R4 to = new Patient.R4();
        Conversions.sameShape(Patient.class, from, to);
        to.setContact(contacts(from.getContact(), Patient.R4.Contact::new));
        to.setContained(Conversions.contained(from.getContained(), FhirVersion.R5, FhirVersion.R4, report));
        Conversions.valuesToR4(to, report);
        return to;
    }

    /** Each contact in the other release's class: R4 and R5 give it the same elements. */
    private static <C extends Patient.Contact> java.util.List<C> contacts(
            java.util.List<? extends Patient.Contact> from, java.util.function.Supplier<C> make) {
        if (from == null) {
            return null;
        }
        java.util.List<C> to = new java.util.ArrayList<>(from.size());
        for (Patient.Contact contact : from) {
            C copy = make.get();
            Conversions.sameShape(Patient.Contact.class, contact, copy);
            to.add(copy);
        }
        return to;
    }
}
