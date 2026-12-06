package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.Optional;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Narrative;
import org.helex.forge.datatype.Reference;

/**
 * Factory helpers for {@link Composition} — a document built from nested sections.
 *
 * <p>{@link #document} fixes the four mandatory header fields ({@code status}, {@code type},
 * {@code date}, {@code title}) plus the first author; {@link #section}, {@link #narrativeSection}
 * and {@link #emptySection} build sections that satisfy {@code cmp-1} / {@code cmp-2} by
 * construction (entries, narrative, or an {@code emptyReason} with narrative); {@link #attester}
 * builds an attestation with a {@code composition-attestation-mode} code.
 *
 * <p>{@link #guideline} is the shape a guideline document is served in: a {@code Composition} of
 * type {@link #GUIDELINE_TYPE} (LOINC 70949-4, <i>Guideline</i>) with one section per part —
 * {@link #recommendationsSection} listing the recommendation {@code PlanDefinition}s and {@link
 * #evidenceSection} listing the {@code Evidence} / {@code Citation} / {@code ArtifactAssessment}
 * resources behind them. Section codes are LOINC document-section codes; {@link #findSection}
 * reads a section back by code.
 */
public final class Compositions {

    public static final String ATTESTATION_MODE_SYSTEM = "http://hl7.org/fhir/composition-attestation-mode";
    public static final String LIST_EMPTY_REASON_SYSTEM = "http://terminology.hl7.org/CodeSystem/list-empty-reason";
    public static final String LOINC_SYSTEM = "http://loinc.org";

    public static final String MODE_PERSONAL = "personal";
    public static final String MODE_PROFESSIONAL = "professional";
    public static final String MODE_LEGAL = "legal";
    public static final String MODE_OFFICIAL = "official";

    /** LOINC 70949-4 — Guideline document. */
    public static final String GUIDELINE_TYPE = "70949-4";

    /** LOINC 69730-0 — Instructions (the recommendations section of a guideline document). */
    public static final String RECOMMENDATIONS_SECTION = "69730-0";

    /** LOINC 51848-0 — Evaluation note (the evidence section of a guideline document). */
    public static final String EVIDENCE_SECTION = "51848-0";

    private Compositions() {}

    /** A composition with the mandatory header: {@code status}, {@code type}, {@code date}, {@code title}, first {@code author}. */
    public static Composition.R5 document(
            String status, CodeableConcept type, OffsetDateTime date, String title, Reference author) {
        Composition.R5 c = new Composition.R5()
                .setStatus(status)
                .setType(type)
                .setDate(date)
                .setTitle(title);
        if (author != null) {
            c.addAuthor(author);
        }
        return c;
    }

    /** A section with {@code title}, {@code code} and the given entries (cmp-1 by construction when non-empty). */
    public static Composition.R5.Section section(String title, CodeableConcept code, Reference... entries) {
        Composition.R5.Section s = new Composition.R5.Section().setTitle(title).setCode(code);
        for (Reference entry : entries) {
            s.addEntry(entry);
        }
        return s;
    }

    /** A narrative-only section: {@code text} is a generated {@link Narrative} over {@code xhtmlDiv}. */
    public static Composition.R5.Section narrativeSection(String title, CodeableConcept code, String xhtmlDiv) {
        return new Composition.R5.Section().setTitle(title).setCode(code).setText(narrative(xhtmlDiv));
    }

    /**
     * A section with no entries and a {@code list-empty-reason} code (nilknown | notasked |
     * withheld | unavailable | notstarted | closed); the narrative states the reason so cmp-1 holds.
     */
    public static Composition.R5.Section emptySection(
            String title, CodeableConcept code, String emptyReason, String xhtmlDiv) {
        return narrativeSection(title, code, xhtmlDiv)
                .setEmptyReason(new CodeableConcept(new Coding(LIST_EMPTY_REASON_SYSTEM, emptyReason)));
    }

    /** An attester with a {@code composition-attestation-mode} code. */
    public static Composition.R5.Attester attester(String mode, Reference party, OffsetDateTime time) {
        return new Composition.R5.Attester()
                .setMode(new CodeableConcept(new Coding(ATTESTATION_MODE_SYSTEM, mode)))
                .setParty(party)
                .setTime(time);
    }

    /** A LOINC-coded {@code type} / section {@code code}. */
    public static CodeableConcept loinc(String code, String display) {
        return new CodeableConcept(new Coding(LOINC_SYSTEM, code, display));
    }

    /**
     * A guideline document: {@code type} LOINC {@link #GUIDELINE_TYPE}, {@code status} as given,
     * with a recommendations section and an evidence section. Either list may be empty; an empty
     * part is emitted as an {@code unavailable} section so the document still validates.
     */
    public static Composition.R5 guideline(
            String status,
            OffsetDateTime date,
            String title,
            Reference author,
            Iterable<Reference> recommendations,
            Iterable<Reference> evidence) {
        return document(status, loinc(GUIDELINE_TYPE, "Guideline"), date, title, author)
                .addSection(recommendationsSection(recommendations))
                .addSection(evidenceSection(evidence));
    }

    /** The recommendations section: LOINC {@link #RECOMMENDATIONS_SECTION}, one entry per {@code PlanDefinition}. */
    public static Composition.R5.Section recommendationsSection(Iterable<Reference> recommendations) {
        return entriesOrUnavailable("Recommendations", loinc(RECOMMENDATIONS_SECTION, "Instructions"), recommendations);
    }

    /** The evidence section: LOINC {@link #EVIDENCE_SECTION}, one entry per evidence resource. */
    public static Composition.R5.Section evidenceSection(Iterable<Reference> evidence) {
        return entriesOrUnavailable("Evidence", loinc(EVIDENCE_SECTION, "Evaluation note"), evidence);
    }

    /** The first section (depth-first) whose {@code code} carries {@code code}, if any. */
    public static Optional<Composition.Section> findSection(Composition composition, String code) {
        if (composition == null || composition.getSection() == null) {
            return Optional.empty();
        }
        return findSection(composition.getSection(), code);
    }

    private static Optional<Composition.Section> findSection(
            Iterable<? extends Composition.Section> sections, String code) {
        for (Composition.Section s : sections) {
            if (s == null) {
                continue;
            }
            if (hasCode(s.getCode(), code)) {
                return Optional.of(s);
            }
            if (s.getSection() != null) {
                Optional<Composition.Section> nested = findSection(s.getSection(), code);
                if (nested.isPresent()) {
                    return nested;
                }
            }
        }
        return Optional.empty();
    }

    private static Composition.R5.Section entriesOrUnavailable(
            String title, CodeableConcept code, Iterable<Reference> entries) {
        Composition.R5.Section s = section(title, code);
        if (entries != null) {
            for (Reference entry : entries) {
                s.addEntry(entry);
            }
        }
        if (s.getEntry() == null || s.getEntry().isEmpty()) {
            s.setText(narrative("<div xmlns=\"http://www.w3.org/1999/xhtml\">" + title + ": none</div>"))
                    .setEmptyReason(new CodeableConcept(new Coding(LIST_EMPTY_REASON_SYSTEM, "unavailable")));
        }
        return s;
    }

    private static Narrative narrative(String xhtmlDiv) {
        return new Narrative().setStatus("generated").setDiv(xhtmlDiv);
    }

    private static boolean hasCode(CodeableConcept cc, String code) {
        if (cc == null || cc.getCoding() == null) {
            return false;
        }
        return cc.getCoding().stream().anyMatch(c -> c != null && code.equals(c.getCode()));
    }
}
