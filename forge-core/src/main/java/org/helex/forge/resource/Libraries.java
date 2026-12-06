package org.helex.forge.resource;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Optional;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;

/**
 * Factory helpers for {@link Library}.
 *
 * <p>{@link #cql(String, String)} is the shape a guideline's L4 logic is served in: a
 * {@code logic-library} whose single {@code content} attachment carries the CQL source as
 * base64 {@code text/cql}. The caller sets {@code status}, {@code version}, {@code name} and the
 * rest of the metadata — the factory only fixes what the content type dictates.
 */
public final class Libraries {

    public static final String LIBRARY_TYPE_SYSTEM = "http://terminology.hl7.org/CodeSystem/library-type";
    public static final String LOGIC_LIBRARY = "logic-library";
    public static final String CONTENT_TYPE_CQL = "text/cql";

    private Libraries() {}

    /** A {@code logic-library} with {@code url} and one base64 {@code text/cql} content attachment. */
    public static Library.R5 cql(String url, String cqlText) {
        return new Library.R5().setUrl(url).setType(logicLibrary()).addContent(cqlAttachment(cqlText));
    }

    /** {@code type = logic-library}. */
    public static CodeableConcept logicLibrary() {
        return new CodeableConcept()
                .addCoding(new Coding().setSystem(LIBRARY_TYPE_SYSTEM).setCode(LOGIC_LIBRARY));
    }

    /** A {@code text/cql} attachment carrying {@code cqlText} as base64 UTF-8. */
    public static Attachment cqlAttachment(String cqlText) {
        return new Attachment()
                .setContentType(CONTENT_TYPE_CQL)
                .setData(Base64.getEncoder().encodeToString(cqlText.getBytes(StandardCharsets.UTF_8)));
    }

    /** The decoded CQL source of the first {@code text/cql} content attachment, if any. */
    public static Optional<String> cqlText(Library.R5 library) {
        if (library == null || library.getContent() == null) {
            return Optional.empty();
        }
        return library.getContent().stream()
                .filter(a -> a != null && CONTENT_TYPE_CQL.equals(a.getContentType()) && a.getData() != null)
                .findFirst()
                .map(a -> new String(Base64.getDecoder().decode(a.getData()), StandardCharsets.UTF_8));
    }
}
