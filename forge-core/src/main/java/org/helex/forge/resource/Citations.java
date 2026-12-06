package org.helex.forge.resource;

import java.util.Optional;
import org.helex.forge.datatype.Identifier;

/**
 * Factory helpers for {@link Citation}.
 *
 * <p>{@link #fromDoi(String, String)} and {@link #fromPmid(String, String)} are the shape a
 * guideline's reference list is served in: the identifier on {@code citedArtifact.identifier}
 * under the DOI / PubMed system, and the reference as written on both {@code
 * citedArtifact.title[0].text} and {@code summary[0].text}. The caller sets {@code status} (a
 * citation nobody verified stays {@code draft}), {@code name} and the rest of the metadata — the
 * factories only fix what the identifier dictates.
 */
public final class Citations {

    public static final String DOI_SYSTEM = "https://doi.org";
    public static final String PMID_SYSTEM = "https://www.ncbi.nlm.nih.gov/pubmed";

    private Citations() {}

    /** A citation identified by a DOI ({@code 10.…}), with {@code text} as its title and summary. */
    public static Citation.R5 fromDoi(String doi, String text) {
        return fromIdentifier(new Identifier(DOI_SYSTEM, doi), text);
    }

    /** A citation identified by a PubMed id, with {@code text} as its title and summary. */
    public static Citation.R5 fromPmid(String pmid, String text) {
        return fromIdentifier(new Identifier(PMID_SYSTEM, pmid), text);
    }

    /** A citation whose cited artifact carries {@code identifier}, with {@code text} as its title and summary. */
    public static Citation.R5 fromIdentifier(Identifier identifier, String text) {
        Citation.CitedArtifact artifact = new Citation.CitedArtifact().addIdentifier(identifier);
        Citation.R5 citation = new Citation.R5().setCitedArtifact(artifact);
        if (text != null) {
            artifact.addTitle(new Citation.CitedArtifact.Title().setText(text));
            citation.addSummary(new Citation.Summary().setText(text));
        }
        return citation;
    }

    /** The DOI on {@code citedArtifact.identifier}, if any. */
    public static Optional<String> doi(Citation.R5 citation) {
        return identifier(citation, DOI_SYSTEM);
    }

    /** The PubMed id on {@code citedArtifact.identifier}, if any. */
    public static Optional<String> pmid(Citation.R5 citation) {
        return identifier(citation, PMID_SYSTEM);
    }

    private static Optional<String> identifier(Citation.R5 citation, String system) {
        if (citation == null
                || citation.getCitedArtifact() == null
                || citation.getCitedArtifact().getIdentifier() == null) {
            return Optional.empty();
        }
        return citation.getCitedArtifact().getIdentifier().stream()
                .filter(i -> i != null && system.equals(i.getSystem()) && i.getValue() != null)
                .map(Identifier::getValue)
                .findFirst();
    }
}
