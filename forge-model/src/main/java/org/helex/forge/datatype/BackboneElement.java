package org.helex.forge.datatype;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR BackboneElement — an {@link Element} that can carry modifier extensions.
 *
 * <p>In FHIR, {@code BackboneElement} is the base for nested in-line element structures (for
 * example {@code Patient.contact}, {@code Encounter.participant}). Hand-written datatypes and
 * resources use this as the base class for their typed inner classes; the MVP generator still
 * emits {@code BackboneElement} directly for nested paths it cannot flatten.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/BackboneElement")
public class BackboneElement extends Element {

    /** Extensions that cannot be ignored even if unrecognized. */
    private List<Extension> modifierExtension;

    @SuppressWarnings("unchecked")
    public <T extends BackboneElement> T addModifierExtension(Extension ext) {
        this.modifierExtension = Lists.add(this.modifierExtension, ext);
        return (T) this;
    }
}
