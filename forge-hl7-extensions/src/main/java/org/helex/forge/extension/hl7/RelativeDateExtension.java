package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies that a date is relative to some event. The event happens [Duration] after [Event]. DEPRECATED: This extension has been deprecated in favor of the new relative-time extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/relative-date}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/relative-date")
public class RelativeDateExtension extends ExtensionModel {

    /** {@code extension[targetReference]} (1..1) — value[x] = {@code Reference}. */
    private TargetReference targetReference;
    /** {@code extension[targetCode]} (1..1) — value[x] = {@code CodeableConcept}. */
    private TargetCode targetCode;
    /** {@code extension[targetPath]} (0..1) — value[x] = {@code string}. */
    private TargetPath targetPath;
    /** {@code extension[relationship]} (1..1) — value[x] = {@code code}. */
    private Relationship relationship;
    /** {@code extension[offset]} (1..1) — value[x] = {@code Duration}. */
    private Offset offset;

    /** {@code extension[targetReference].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class TargetReference extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[targetCode].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class TargetCode extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[targetPath].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class TargetPath extends ExtensionModel {
        private String value;
    }

    /** {@code extension[relationship].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Relationship extends ExtensionModel {
        private String value;
    }

    /** {@code extension[offset].value[x]} ({@code Duration}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Offset extends ExtensionModel {
        private Duration value;
    }
}
