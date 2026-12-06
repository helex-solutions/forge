package org.helex.forge.datatype;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR VirtualServiceDetail — connection details for a virtual meeting / telehealth session.
 * Introduced in FHIR R5.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#VirtualServiceDetail.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/VirtualServiceDetail")
public class VirtualServiceDetail extends Element {

    private Coding channelType;
    private String addressUrl;
    private String addressString;
    private ContactPoint addressContactPoint;
    private ExtendedContactDetail addressExtendedContactDetail;
    private List<String> additionalInfo;
    private Integer maxParticipants;
    private String sessionKey;
}
