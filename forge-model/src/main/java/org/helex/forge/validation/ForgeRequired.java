package org.helex.forge.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a FHIR field as required in the HelexEMR context.
 *
 * <p>This is FHIR cardinality enforcement, deliberately separate from Jakarta Bean Validation's
 * {@code @NotNull}. {@code ForgeValidator} inspects this annotation during phase-1 validation.
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ForgeRequired {
    String message() default "Field is required";
}
