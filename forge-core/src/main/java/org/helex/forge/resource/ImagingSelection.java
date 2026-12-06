package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImagingSelection")
public abstract class ImagingSelection extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private Reference subject;

    private OffsetDateTime issued;

    private List<Performer> performer;

    private List<Reference> basedOn;

    private List<CodeableConcept> category;

    private CodeableConcept code;

    private String studyUid;

    private List<Reference> endpoint;

    private String seriesUid;

    private Integer seriesNumber;

    private String frameOfReferenceUid;

    private List<Reference> focus;

    public abstract List<? extends Instance> getInstance();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Performer extends BackboneElement {
        private CodeableConcept function;

        private Reference actor;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Instance extends BackboneElement {
        private String uid;

        private Integer number;

        private List<ImageRegion2D> imageRegion2D;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ImageRegion2D extends BackboneElement {
            private String regionType;

            private List<BigDecimal> coordinate;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImagingSelection", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "subject",
        "issued",
        "performer",
        "basedOn",
        "category",
        "code",
        "studyUid",
        "derivedFrom",
        "endpoint",
        "seriesUid",
        "seriesNumber",
        "frameOfReferenceUid",
        "bodySite",
        "focus",
        "instance"
    })
    public static class R5 extends ImagingSelection {
        private List<Reference> derivedFrom;

        private CodeableReference bodySite;

        private List<Instance> instance;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R5 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setStudyUid(String studyUid) {
            super.setStudyUid(studyUid);
            return this;
        }

        @Override
        public R5 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Override
        public R5 setSeriesUid(String seriesUid) {
            super.setSeriesUid(seriesUid);
            return this;
        }

        @Override
        public R5 setSeriesNumber(Integer seriesNumber) {
            super.setSeriesNumber(seriesNumber);
            return this;
        }

        @Override
        public R5 setFrameOfReferenceUid(String frameOfReferenceUid) {
            super.setFrameOfReferenceUid(frameOfReferenceUid);
            return this;
        }

        @Override
        public R5 setFocus(List<Reference> focus) {
            super.setFocus(focus);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"uid", "number", "sopClass", "subset", "imageRegion2D", "imageRegion3D"})
        public static class Instance extends ImagingSelection.Instance {
            private Coding sopClass;

            private List<String> subset;

            private List<ImageRegion3D> imageRegion3D;

            @Override
            public Instance setUid(String uid) {
                super.setUid(uid);
                return this;
            }

            @Override
            public Instance setNumber(Integer number) {
                super.setNumber(number);
                return this;
            }

            @Override
            public Instance setImageRegion2D(List<ImagingSelection.Instance.ImageRegion2D> imageRegion2D) {
                super.setImageRegion2D(imageRegion2D);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ImageRegion3D extends BackboneElement {
                private String regionType;

                private List<BigDecimal> coordinate;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImagingSelection", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "modality",
        "code",
        "subject",
        "issued",
        "performer",
        "basedOn",
        "derivedFrom",
        "studyUid",
        "seriesUid",
        "seriesNumber",
        "frameOfReferenceUid",
        "bodySite",
        "focus",
        "endpoint",
        "instance",
        "imageRegion3D"
    })
    public static class R6 extends ImagingSelection {
        private CodeableConcept modality;

        private Reference derivedFrom;

        private List<CodeableReference> bodySite;

        private List<Instance> instance;

        private List<ImageRegion3D> imageRegion3D;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R6 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R6 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setStudyUid(String studyUid) {
            super.setStudyUid(studyUid);
            return this;
        }

        @Override
        public R6 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Override
        public R6 setSeriesUid(String seriesUid) {
            super.setSeriesUid(seriesUid);
            return this;
        }

        @Override
        public R6 setSeriesNumber(Integer seriesNumber) {
            super.setSeriesNumber(seriesNumber);
            return this;
        }

        @Override
        public R6 setFrameOfReferenceUid(String frameOfReferenceUid) {
            super.setFrameOfReferenceUid(frameOfReferenceUid);
            return this;
        }

        @Override
        public R6 setFocus(List<Reference> focus) {
            super.setFocus(focus);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "uid",
            "number",
            "sopClass",
            "frameNumber",
            "referencedContentItemIdentifier",
            "segmentNumber",
            "regionOfInterest",
            "waveFormChannel",
            "imageRegion2D"
        })
        public static class Instance extends ImagingSelection.Instance {
            private String sopClass;

            private List<Integer> frameNumber;

            private List<Integer> referencedContentItemIdentifier;

            private List<Integer> segmentNumber;

            private List<Integer> regionOfInterest;

            private List<Integer> waveFormChannel;

            @Override
            public Instance setUid(String uid) {
                super.setUid(uid);
                return this;
            }

            @Override
            public Instance setNumber(Integer number) {
                super.setNumber(number);
                return this;
            }

            @Override
            public Instance setImageRegion2D(List<ImagingSelection.Instance.ImageRegion2D> imageRegion2D) {
                super.setImageRegion2D(imageRegion2D);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ImageRegion3D extends BackboneElement {
            private String regionType;

            private List<BigDecimal> coordinate;
        }
    }
}
