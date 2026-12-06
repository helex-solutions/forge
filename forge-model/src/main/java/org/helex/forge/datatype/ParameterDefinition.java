package org.helex.forge.datatype;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR ParameterDefinition — the parameters to the module that describe its capabilities.
 *
 * <p>See https://hl7.org/fhir/metadatatypes.html#ParameterDefinition.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ParameterDefinition")
public class ParameterDefinition extends Element {

    private String name;
    private String use; // in | out
    private Integer min;
    private String max;
    private String documentation;
    private String type;
    private String profile;
}
