package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Extension for processing of a biologically derived product.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/biologicallyderivedproduct-processing}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/biologicallyderivedproduct-processing")
public class BiologicallyderivedproductProcessingExtension extends ExtensionModel {

    /** {@code extension[description]} (0..1) — value[x] = {@code string}. */
    private Description description;
    /** {@code extension[procedure]} (0..1) — value[x] = {@code CodeableReference}. */
    private Procedure procedure;
    /** {@code extension[additive]} (0..1) — value[x] = {@code Reference}. */
    private Additive additive;
    /** {@code extension[time[x]]} (0..1) — value[x] = {@code dateTime}. */
    private TimeX timeX;

    /** {@code extension[description].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Description extends ExtensionModel {
        private String value;
    }

    /** {@code extension[procedure].value[x]} ({@code CodeableReference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Procedure extends ExtensionModel {
        private CodeableReference value;
    }

    /** {@code extension[additive].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Additive extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[time[x]].value[x]} ({@code dateTime}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class TimeX extends ExtensionModel {
        private OffsetDateTime value;
    }
}
