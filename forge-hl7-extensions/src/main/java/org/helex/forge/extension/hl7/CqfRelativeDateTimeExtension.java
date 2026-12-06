package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A date/time value that is determined based on a duration offset from a target event. DEPRECATED: This extension has been deprecated in favor of the new relative-time extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-relativeDateTime}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-relativeDateTime")
public class CqfRelativeDateTimeExtension extends ExtensionModel {

    /** {@code extension[target]} (1..1) — value[x] = {@code Reference}. */
    private Target target;
    /** {@code extension[targetPath]} (1..1) — value[x] = {@code string}. */
    private TargetPath targetPath;
    /** {@code extension[relationship]} (1..1) — value[x] = {@code code}. */
    private Relationship relationship;
    /** {@code extension[offset]} (1..1) — value[x] = {@code Duration}. */
    private Offset offset;

    /** {@code extension[target].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Target extends ExtensionModel {
        private Reference value;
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
