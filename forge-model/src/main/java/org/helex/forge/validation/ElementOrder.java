package org.helex.forge.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * The elements of a release's class, in the order that release defines them, where the fields are
 * split between two classes and their declaration order cannot say it.
 *
 * <p>A type's abstract class declares the elements every release shares ({@code Observation}), and
 * the class of a release declares the rest ({@code Observation.R6}); a backbone shared in part is
 * split the same way ({@code Observation.R6.ReferenceRange extends Observation.ReferenceRange}). The
 * class of the release carries this annotation, naming every element of that level: those it
 * inherits from the type's class and its own, as FHIR JSON names them. What the two classes inherit
 * from above the type's class ({@code Resource}, {@code DomainResource}, {@code BackboneElement})
 * comes first, in declaration order, as on every other class. {@code ForgeElementOrder} reads it.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ElementOrder {

    /** The element names of this level of the type, in the release's order. */
    String[] value();
}
