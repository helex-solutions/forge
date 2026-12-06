package org.helex.forge.validation;

/**
 * Strength of a terminology binding attached to a field via {@link ForgeBinding}.
 *
 * <p>Mirrors the FHIR binding strength enumeration. See
 * https://hl7.org/fhir/valueset-binding-strength.html.
 */
public enum BindingStrength {
    /** Code MUST be from the ValueSet. */
    REQUIRED,

    /** Code SHOULD be from the ValueSet; others allowed if none fits. */
    EXTENSIBLE,

    /** Code recommended from ValueSet. */
    PREFERRED,

    /** Illustrative only, not validated. */
    EXAMPLE
}
