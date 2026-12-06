package org.helex.forge.datatype;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR ProdCharacteristic — the physical characteristics of a medicinal product item or
 * container: dimensions, shape, colour, imprint, images.
 *
 * <p>An R4 datatype; R5 has no such type.
 *
 * <p>See https://hl7.org/fhir/R4/prodcharacteristic.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ProdCharacteristic")
public class ProdCharacteristic extends BackboneElement {

    private Quantity height;
    private Quantity width;
    private Quantity depth;
    private Quantity weight;
    private Quantity nominalVolume;
    private Quantity externalDiameter;

    /** Shape, in text or from a controlled vocabulary. */
    private String shape;

    /** Colours, in text or from a controlled vocabulary. */
    private List<String> color;

    /** Imprints. */
    private List<String> imprint;

    /** Images of the product or its packaging. */
    private List<Attachment> image;

    /** The scoring (for example, for tablets). */
    private CodeableConcept scoring;

    public ProdCharacteristic addColor(String value) {
        this.color = Lists.add(this.color, value);
        return this;
    }

    public ProdCharacteristic addImprint(String value) {
        this.imprint = Lists.add(this.imprint, value);
        return this;
    }

    public ProdCharacteristic addImage(Attachment value) {
        this.image = Lists.add(this.image, value);
        return this;
    }
}
