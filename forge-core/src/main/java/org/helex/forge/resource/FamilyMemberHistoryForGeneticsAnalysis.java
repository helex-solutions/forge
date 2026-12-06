package org.helex.forge.resource;

import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/familymemberhistory-genetic")
public abstract class FamilyMemberHistoryForGeneticsAnalysis extends DomainResource {
    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/familymemberhistory-genetic", fhirVersion = "5.0.0")
    @ElementOrder({})
    public static class R5 extends FamilyMemberHistoryForGeneticsAnalysis {}
}
