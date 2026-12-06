package org.helex.forge.extension.helex;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.TypeForged;

/**
 * How the patient's identity was established at registration, and the document it was established
 * with — HelexEMR complex extension on {@code Patient}.
 *
 * <p>Applied as {@code Patient.extension[patient-identification]} with four sub-extensions:
 *
 * <ul>
 *   <li>{@code method} (1..1 code) — {@code document | statement | unknown}, backed by
 *       {@code mpi.patient.identification_method}. The verification basis: {@code document} = checked
 *       against an identity document, {@code statement} = accepted on the patient's own word.
 *   <li>{@code documentType} (0..1 code) — the kind of document, backed by
 *       {@code mpi.patient.document_type}.
 *   <li>{@code documentNumber} (0..1 string) — backed by {@code mpi.patient.document_number}.
 *   <li>{@code documentValidFrom} / {@code documentValidUntil} (0..1 date each) — the validity
 *       window, backed by {@code mpi.patient.document_valid_from} / {@code _valid_until}. Two
 *       {@code valueDate} members rather than one {@code valuePeriod}: the columns are whole
 *       calendar dates, and a FHIR {@code Period} is a date-<em>time</em> interval, so folding them
 *       into one would invent a time of day and a timezone that were never recorded.
 * </ul>
 *
 * <p>The three {@code document*} members are populated only when {@code method = document}, which is
 * why this is one extension rather than five: apart from the method they say nothing. Shape follows
 * {@link PatientDataFreshnessExtension}, which groups {@code verifiedAt} + {@code verifiedBy} the same
 * way.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-identification}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-identification")
public class PatientIdentificationExtension extends ExtensionModel {

    private Method method;
    private DocumentType documentType;
    private DocumentNumber documentNumber;
    private DocumentValidFrom documentValidFrom;
    private DocumentValidUntil documentValidUntil;

    /** {@code extension[method].valueCode} — how identity was established. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Method extends ExtensionModel {
        @ForgeBinding(
                valueSet = "https://tx.helex.org/fhir/ValueSet/mpi/patient-identification-method",
                strength = BindingStrength.REQUIRED)
        private String value;
    }

    /** {@code extension[documentType].valueCode} — the kind of identity document. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DocumentType extends ExtensionModel {
        @ForgeBinding(
                valueSet = "https://tx.helex.org/fhir/ValueSet/mpi/patient-document-type",
                strength = BindingStrength.REQUIRED)
        private String value;
    }

    /** {@code extension[documentNumber].valueString} — the document's number. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DocumentNumber extends ExtensionModel {
        private String value;
    }

    /** {@code extension[documentValidFrom].valueDate} — first day the document is valid. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DocumentValidFrom extends ExtensionModel {
        private LocalDate value;
    }

    /** {@code extension[documentValidUntil].valueDate} — last day the document is valid. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DocumentValidUntil extends ExtensionModel {
        private LocalDate value;
    }
}
