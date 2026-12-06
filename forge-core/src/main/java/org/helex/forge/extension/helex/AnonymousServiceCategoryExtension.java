package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.TypeForged;

/**
 * Anonymous service category — sensitive service axis attached to a Patient of type
 * {@code anonymous} (Montenegro IHIS blueprint; MPI.02.5). Carries one of:
 * {@code hiv | mental-health | reproductive | substance | other}.
 *
 * <p>Canonical URL:
 * {@code https://helex.org/fhir/StructureDefinition/patient-anonymous-service-category}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-anonymous-service-category")
public class AnonymousServiceCategoryExtension extends ExtensionModel {

    @ForgeBinding(
            valueSet = "https://tx.helex.org/fhir/ValueSet/mpi/anonymous-service",
            strength = BindingStrength.REQUIRED)
    private String value;
}
