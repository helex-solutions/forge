package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The measure criteria that resulted in the resource being included in the result of a measure evaluation. The extension can be used on the resource directly, or it can be used on a Reference element such as MeasureReport.evaluatedResource to identify the measure criteria in the reference (i.e. without requiring the referenced resource to be changed by adding an extension).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-measureInfo}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-measureInfo")
public class CqfMeasureInfoExtension extends ExtensionModel {

    /** {@code extension[measure]} (0..1) — value[x] = {@code canonical}. */
    private Measure measure;
    /** {@code extension[groupId]} (0..1) — value[x] = {@code string}. */
    private GroupId groupId;
    /** {@code extension[populationId]} (0..1) — value[x] = {@code string}. */
    private PopulationId populationId;

    /** {@code extension[measure].value[x]} ({@code canonical}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Measure extends ExtensionModel {
        private String value;
    }

    /** {@code extension[groupId].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class GroupId extends ExtensionModel {
        private String value;
    }

    /** {@code extension[populationId].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PopulationId extends ExtensionModel {
        private String value;
    }
}
