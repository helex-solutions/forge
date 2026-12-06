package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Recorded sex or gender (RSG) information includes the various sex and gender concepts that are often used in existing systems but are known NOT to represent a gender identity, sex parameter for clinical use, or attributes related to sexuality, such as sexual orientation, sexual activity, or sexual attraction. Examples of recorded sex or gender concepts include administrative gender, administrative sex, and sex assigned at birth. When exchanging this concept, refer to the guidance in the [Gender
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/individual-recordedSexOrGender}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/individual-recordedSexOrGender")
public class IndividualRecordedSexOrGenderExtension extends ExtensionModel {

    /** {@code extension[value]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Value value;
    /** {@code extension[type]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Type type;
    /** {@code extension[effectivePeriod]} (0..1) — value[x] = {@code Period}. */
    private EffectivePeriod effectivePeriod;
    /** {@code extension[acquisitionDate]} (0..1) — value[x] = {@code dateTime}. */
    private AcquisitionDate acquisitionDate;
    /** {@code extension[source]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Source source;
    /** {@code extension[sourceDocument]} (0..1) — value[x] = {@code CodeableConcept}. */
    private SourceDocument sourceDocument;
    /** {@code extension[sourceField]} (0..1) — value[x] = {@code string}. */
    private SourceField sourceField;
    /** {@code extension[jurisdiction]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Jurisdiction jurisdiction;
    /** {@code extension[comment]} (0..1) — value[x] = {@code string}. */
    private Comment comment;
    /** {@code extension[genderElementQualifier]} (0..1) — value[x] = {@code boolean}. */
    private GenderElementQualifier genderElementQualifier;

    /** {@code extension[value].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[effectivePeriod].value[x]} ({@code Period}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class EffectivePeriod extends ExtensionModel {
        private Period value;
    }

    /** {@code extension[acquisitionDate].value[x]} ({@code dateTime}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class AcquisitionDate extends ExtensionModel {
        private OffsetDateTime value;
    }

    /** {@code extension[source].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Source extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[sourceDocument].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class SourceDocument extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[sourceField].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class SourceField extends ExtensionModel {
        private String value;
    }

    /** {@code extension[jurisdiction].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Jurisdiction extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[comment].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Comment extends ExtensionModel {
        private String value;
    }

    /** {@code extension[genderElementQualifier].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class GenderElementQualifier extends ExtensionModel {
        private Boolean value;
    }
}
