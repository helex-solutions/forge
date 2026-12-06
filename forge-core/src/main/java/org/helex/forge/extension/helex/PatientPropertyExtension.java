package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Patient property — HelexEMR repeating complex extension projecting one {@code mpi.patient_property}
 * row onto a Patient resource. Each repetition (one instance of this class) carries three
 * sub-extensions:
 *
 * <ul>
 *   <li>{@code key} (1..1 code) — property key in {@code ${namespace}:${name}} form, e.g.
 *       {@code mpi:vip}, {@code mpi:prisoner}, {@code org:benefit-code}.
 *   <li>{@code value} (1..1 string) — property value as free text.
 *   <li>{@code source} (0..1 code) — provenance hint (manual / imported / synced).
 * </ul>
 *
 * <p>Per MPI.00 § "Field mapping — Patient" line 615: privileged keys ({@code mpi:prisoner},
 * {@code mpi:vip}) are filtered server-side based on {@code mpi.patient.property.read-sensitive}.
 * The privilege check lives in the mapper; this model imposes no privilege-aware constraint.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-property}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-property")
public class PatientPropertyExtension extends ExtensionModel {

    private Key key;
    private Value value;
    private Source source;

    /** {@code extension[key].valueCode} — property key in {@code ${namespace}:${name}} form. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Key extends ExtensionModel {
        /** FHIR {@code valueCode}. */
        private String value;
    }

    /** {@code extension[value].valueString} — the property's value, free text. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        /** FHIR {@code valueString}. */
        private String value;
    }

    /** {@code extension[source].valueCode} — provenance hint (manual / imported / synced). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Source extends ExtensionModel {
        /** FHIR {@code valueCode}. */
        private String value;
    }
}
