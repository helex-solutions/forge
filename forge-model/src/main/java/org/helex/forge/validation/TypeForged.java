package org.helex.forge.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a class or field as a Forge FHIR type.
 *
 * <p>Used by {@code AnvilBeanProcessor} (in {@code commons-anvil}) to auto-register JSONB column
 * processors for fields whose type is annotated here, and by {@code ForgeValidator} to apply
 * FHIR-specific validation rules.
 *
 * <p>The optional {@link #url()} attribute records the canonical StructureDefinition URL for the
 * type, which is used by {@code ForgeUrls} for bidirectional URL ↔ class lookup.
 */
@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface TypeForged {

    /**
     * FHIR data type name (e.g. {@code "Identifier"}, {@code "HumanName"}). Auto-derived from the
     * class name when empty.
     */
    String value() default "";

    /**
     * Canonical StructureDefinition URL for this type (e.g. {@code
     * "http://hl7.org/fhir/StructureDefinition/Identifier"}).
     */
    String url() default "";

    /**
     * The FHIR release this class is the shape of ({@code "4.0.1"}), on a class that models a type
     * as another release than Forge's own has it: {@code Encounter.R4}. Empty on every other class,
     * which is of the release Forge is generated from.
     */
    String fhirVersion() default "";
}
