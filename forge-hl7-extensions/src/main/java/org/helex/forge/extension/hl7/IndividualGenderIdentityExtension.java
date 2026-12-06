package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An individual's personal sense of being a man, woman, boy, girl, nonbinary, or something else. This represents an individual’s identity, ascertained by asking them what that identity is. In the case where the gender identity is communicated by a third party, for example, if a spouse indicates the gender identity of their partner on an intake form, a Provenance resource can be used with a Provenance.target referring to the Patient, with a targetElement extension identifying the gender identity
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/individual-genderIdentity}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/individual-genderIdentity")
public class IndividualGenderIdentityExtension extends ExtensionModel {

    /** {@code extension[value]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Value value;
    /** {@code extension[period]} (0..1) — value[x] = {@code Period}. */
    private Period period;
    /** {@code extension[comment]} (0..1) — value[x] = {@code string}. */
    private Comment comment;

    /** {@code extension[value].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[period].value[x]} ({@code Period}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Period extends ExtensionModel {
        private Period value;
    }

    /** {@code extension[comment].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Comment extends ExtensionModel {
        private String value;
    }
}
