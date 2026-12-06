package org.helex.forge.modelgen;

import java.util.List;

/**
 * What one generation run did.
 *
 * @param emitted      models written to disk
 * @param preserved    models skipped because the target file is hand-written (it carries no
 *                     {@code @Generated} marker for this generator)
 * @param notLogical   SDs skipped because {@code kind != "logical"}
 * @param urlMismatch  URLs of logical SDs skipped because they do not match the run's URL pattern.
 *                     Reported rather than counted: a mismatch is usually a typo in a canonical,
 *                     and the URL is the only thing that identifies which one.
 */
public record GenerationReport(List<String> emitted, List<String> preserved, int notLogical, List<String> urlMismatch) {

    public int total() {
        return emitted.size() + preserved.size();
    }
}
