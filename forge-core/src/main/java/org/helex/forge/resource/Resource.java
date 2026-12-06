package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Any;
import org.helex.forge.datatype.Meta;

/**
 * Base class for all FHIR resources.
 *
 * <p>Holds the common fields present on every FHIR resource ({@code id}, {@code meta},
 * {@code implicitRules}, {@code language}). Extends {@link Any} so resources inherit
 * primitive-extension support.
 */
@Getter
@Setter
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public abstract class Resource extends Any {

    private String id;
    private Meta meta;
    private String implicitRules;
    private String language;
}
