package org.helex.forge.datatype;

import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR RelatedArtifact — a related artifact such as a citation, predecessor, or composed-of.
 *
 * <p>See https://hl7.org/fhir/metadatatypes.html#RelatedArtifact.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RelatedArtifact")
public class RelatedArtifact extends Element {

    private String type;
    private List<CodeableConcept> classifier;
    private String label;
    private String display;
    private String citation;
    /** R6 (and R4: {@link R4}); not in R5. */
    private String url;

    private Attachment document;
    private String resource;
    private Reference resourceReference;
    private String publicationStatus;
    private LocalDate publicationDate;

    /**
     * The R4 shape of RelatedArtifact. Not a {@code RelatedArtifact}: R4 has {@code url}, which R5
     * has not, and none of R5's {@code classifier}, {@code resourceReference}, {@code
     * publicationStatus} and {@code publicationDate}.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RelatedArtifact", fhirVersion = "4.0.1")
    public static class R4 extends Element {

        private String type;
        private String label;
        private String display;
        private String citation;
        private String url;
        private Attachment document;
        private String resource;
    }
}
