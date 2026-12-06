package org.helex.forge.datatype;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR ContactDetail — contact information for a person or organization, with name and
 * multiple telecom details.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#ContactDetail.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ContactDetail")
public class ContactDetail extends Element {

    private String name;
    private List<ContactPoint> telecom;

    public ContactDetail addTelecom(ContactPoint cp) {
        this.telecom = Lists.add(this.telecom, cp);
        return this;
    }
}
