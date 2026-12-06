package org.helex.forge.datatype;

import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * The qualitative results one laboratory writes in its reference ranges, for
 * {@link ReferenceRangeParser}: which expressions are qualitative at all, which SNOMED CT qualifier
 * value each word stands for, and the local code system for the words it has no SNOMED CT code for.
 *
 * <p>The words are language- and laboratory-specific, so Forge ships none. A jar
 * registers its own with {@link ReferenceRangeParser#registerQualitativeVocabulary} — typically from
 * its {@code ForgeBootstrapContribution} (forge-core), so the vocabulary is there once
 * {@code ForgeCoreBootstrap.init()} has run.
 *
 * @param name identifies the vocabulary; registering another under the same name replaces it
 * @param trigger found anywhere in the trimmed expression, marks it as one of this vocabulary's
 *     qualitative results
 * @param snomed SNOMED CT qualifier-value code by key, where the key is the expression's ASCII
 *     letters lowercased ({@code "Neg."} → {@code neg})
 * @param localSystem the code system of a qualitative result the trigger matched but {@code snomed}
 *     has no key for; the code is the key
 */
public record QualitativeResultVocabulary(
        String name, Pattern trigger, Map<String, String> snomed, String localSystem) {

    public QualitativeResultVocabulary {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(trigger, "trigger");
        Objects.requireNonNull(localSystem, "localSystem");
        snomed = Map.copyOf(snomed);
    }
}
