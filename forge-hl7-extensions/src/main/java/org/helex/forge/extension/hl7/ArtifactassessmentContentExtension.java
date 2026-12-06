package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A Content containing additional documentation, a review Content, usage guidance, or other relevant information from a particular user.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifactassessment-content}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifactassessment-content")
public class ArtifactassessmentContentExtension extends ExtensionModel {

    /** {@code extension[informationType]} (0..1) — value[x] = {@code code}. */
    private InformationType informationType;
    /** {@code extension[summary]} (0..1) — value[x] = {@code markdown}. */
    private Summary summary;
    /** {@code extension[type]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Type type;
    /** {@code extension[classifier]} (0..*) — value[x] = {@code CodeableConcept}. */
    private Classifier classifier;
    /** {@code extension[quantity]} (0..1) — value[x] = {@code Quantity}. */
    private Quantity quantity;
    /** {@code extension[author]} (0..1) — value[x] = {@code Reference}. */
    private Author author;
    /** {@code extension[path]} (0..*) — value[x] = {@code uri}. */
    private Path path;
    /** {@code extension[relatedArtifact]} (0..*) — value[x] = {@code RelatedArtifact}. */
    private RelatedArtifact relatedArtifact;
    /** {@code extension[freeToShare]} (0..1) — value[x] = {@code boolean}. */
    private FreeToShare freeToShare;

    /** {@code extension[informationType].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class InformationType extends ExtensionModel {
        private String value;
    }

    /** {@code extension[summary].value[x]} ({@code markdown}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Summary extends ExtensionModel {
        private String value;
    }

    /** {@code extension[type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[classifier].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Classifier extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[quantity].value[x]} ({@code Quantity}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Quantity extends ExtensionModel {
        private Quantity value;
    }

    /** {@code extension[author].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Author extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[path].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Path extends ExtensionModel {
        private String value;
    }

    /** {@code extension[relatedArtifact].value[x]} ({@code RelatedArtifact}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class RelatedArtifact extends ExtensionModel {
        private RelatedArtifact value;
    }

    /** {@code extension[freeToShare].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class FreeToShare extends ExtensionModel {
        private Boolean value;
    }
}
