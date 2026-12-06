package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/BodyStructure")
public abstract class BodyStructure extends DomainResource {
    private List<Identifier> identifier;

    private Boolean active;

    private String description;

    private List<Attachment> image;

    private Reference patient;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/BodyStructure", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "active",
        "morphology",
        "location",
        "locationQualifier",
        "description",
        "image",
        "patient"
    })
    public static class R4 extends BodyStructure {
        private CodeableConcept morphology;

        private CodeableConcept location;

        private List<CodeableConcept> locationQualifier;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setImage(List<Attachment> image) {
            super.setImage(image);
            return this;
        }

        @Override
        public R4 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/BodyStructure", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "active",
        "morphology",
        "includedStructure",
        "excludedStructure",
        "description",
        "image",
        "patient"
    })
    public static class R5 extends BodyStructure {
        private CodeableConcept morphology;

        private List<IncludedStructure> includedStructure;

        private List<IncludedStructure> excludedStructure;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setImage(List<Attachment> image) {
            super.setImage(image);
            return this;
        }

        @Override
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class IncludedStructure extends BackboneElement {
            private CodeableConcept structure;

            private CodeableConcept laterality;

            private List<BodyLandmarkOrientation> bodyLandmarkOrientation;

            private List<Reference> spatialReference;

            private List<CodeableConcept> qualifier;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class BodyLandmarkOrientation extends BackboneElement {
                private List<CodeableConcept> landmarkDescription;

                private List<CodeableConcept> clockFacePosition;

                private List<DistanceFromLandmark> distanceFromLandmark;

                private List<CodeableConcept> surfaceOrientation;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class DistanceFromLandmark extends BackboneElement {
                    private List<CodeableReference> device;

                    private List<Quantity> value;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/BodyStructure", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({"identifier", "active", "includedStructure", "excludedStructure", "description", "image", "patient"})
    public static class R6 extends BodyStructure {
        private List<IncludedStructure> includedStructure;

        private List<IncludedStructure> excludedStructure;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setImage(List<Attachment> image) {
            super.setImage(image);
            return this;
        }

        @Override
        public R6 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class IncludedStructure extends BackboneElement {
            private CodeableConcept structure;

            private CodeableConcept laterality;

            private List<BodyLandmarkOrientation> bodyLandmarkOrientation;

            private List<Reference> spatialReference;

            private List<Attachment> image;

            private List<CodeableConcept> qualifier;

            private List<CodeableConcept> morphology;

            private List<CodeableConcept> origin;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class BodyLandmarkOrientation extends BackboneElement {
                private List<CodeableConcept> landmarkDescription;

                private List<CodeableConcept> clockFacePosition;

                private List<DistanceFromLandmark> distanceFromLandmark;

                private List<CodeableConcept> surfaceOrientation;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class DistanceFromLandmark extends BackboneElement {
                    private List<CodeableReference> device;

                    private List<Quantity> value;
                }
            }
        }
    }
}
