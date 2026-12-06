package org.helex.forge.modelgen;

import java.io.IOException;

/** Emits one resolved {@link LogicalModel} as a Java source file. */
public interface ModelWriter {

    /** Write {@code model} under the spec's output directory. */
    void write(LogicalModel model) throws IOException;
}
