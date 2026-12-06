package org.helex.forge.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Terminology binding annotation — declares that a coded value on a field must come from the
 * specified ValueSet.
 *
 * <p>Validation is performed by {@code ForgeValidator} via {@link TerminologyClient}, which
 * typically calls a terminology server's {@code $validate-code} operation.
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ForgeBinding {

    /** Canonical ValueSet URL. */
    String valueSet();

    /** Binding strength — controls whether codes outside the ValueSet are allowed. */
    BindingStrength strength();
}
