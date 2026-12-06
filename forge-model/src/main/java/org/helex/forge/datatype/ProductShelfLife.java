package org.helex.forge.datatype;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR ProductShelfLife — the shelf-life and storage information of a medicinal product item or
 * container.
 *
 * <p>R5 shape, plus the two R4 elements whose JSON names R5 does not use: R4's {@code
 * identifier}, which R5 dropped, and R4's {@code period} (a {@link Quantity}), which R5 made the
 * choice {@code period[x]} ({@code periodDuration} / {@code periodString}). One class serves both
 * releases, so an R4 shelf life reads without losing either.
 *
 * <p>See https://hl7.org/fhir/productshelflife.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ProductShelfLife")
public class ProductShelfLife extends BackboneElement {

    /** R4 only: unique identifier for the packaged medicinal product. */
    private Identifier identifier;

    /** The type of shelf life (for example, after opening). */
    private CodeableConcept type;

    /** The shelf life time period, as a duration. R5 and later. */
    private Duration periodDuration;

    /** The shelf life time period, as text. R5 and later. */
    private String periodString;

    /** R4 only: the shelf life time period, as a quantity ({@code period} in R4, 1..1 there). */
    private Quantity period;

    /** Special precautions for storage, if any. */
    private List<CodeableConcept> specialPrecautionsForStorage;

    public ProductShelfLife addSpecialPrecautionsForStorage(CodeableConcept precaution) {
        this.specialPrecautionsForStorage = Lists.add(this.specialPrecautionsForStorage, precaution);
        return this;
    }
}
