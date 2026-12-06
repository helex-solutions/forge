package org.helex.forge.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Pattern constraint for FHIR primitives — for example an ISO date format or a URI pattern.
 *
 * <p>The {@link #value()} is a standard Java regular expression ({@link java.util.regex.Pattern}
 * syntax).
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ForgePattern {
    String value();

    String message() default "Value does not match expected pattern";
}
