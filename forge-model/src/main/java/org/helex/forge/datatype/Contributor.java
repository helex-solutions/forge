package org.helex.forge.datatype;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Contributor — a contributor to the content of a knowledge asset, with contact details.
 *
 * <p>An R4 datatype: R5 keeps its definition but no element has it as its type, so it appears
 * only as an R4 {@code value[x]} ({@link Extension#getValueContributor()}, {@code
 * Parameters.parameter.valueContributor}).
 *
 * <p>See https://hl7.org/fhir/R4/metadatatypes.html#Contributor.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Contributor")
public class Contributor extends Element {

    /** author | editor | reviewer | endorser (1..1). */
    private String type;

    /** Who contributed the content (1..1). */
    private String name;

    /** Contact details of the contributor. */
    private List<ContactDetail> contact;

    public Contributor addContact(ContactDetail detail) {
        this.contact = Lists.add(this.contact, detail);
        return this;
    }
}
