package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension declares that the data in a resource was authored (collected/handled/created/transformed) by an application that conformed to the set of element level obligations described in the referenced profile. Note that 'authoring' is often a client function, but that is not always the case. The declaration may optionally reference a particular ActorDefinition to select which set of obligations applied. Note that although the focus of this extension is declaring which obligations applied
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/obligations-profile}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/obligations-profile")
public class ObligationsProfileExtension extends ExtensionModel {

    /** {@code extension[profile]} (1..1) — value[x] = {@code canonical}. */
    private Profile profile;
    /** {@code extension[actor]} (0..1) — value[x] = {@code uri}. */
    private Actor actor;

    /** {@code extension[profile].value[x]} ({@code canonical}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Profile extends ExtensionModel {
        private String value;
    }

    /** {@code extension[actor].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Actor extends ExtensionModel {
        private String value;
    }
}
