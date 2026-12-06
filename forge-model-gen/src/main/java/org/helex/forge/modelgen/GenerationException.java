package org.helex.forge.modelgen;

/**
 * Thrown when a generation run cannot be trusted.
 *
 * <p>Exists because the failure mode of a code generator is silence: an input directory that moved,
 * a URL convention that changed under it, a {@code kind} that is no longer {@code logical} — each
 * of them yields zero models, zero diagnostics and exit 0, and the stale committed output goes on
 * compiling. {@link LogicalModelEmitter} therefore treats "emitted nothing" as an error, not as an
 * empty success.
 */
public class GenerationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public GenerationException(String message) {
        super(message);
    }
}
