package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Annotation — a text note with author and time attribution.
 *
 * <p>The author can be either a {@link Reference} (author was another resource) or a
 * free-text string — Forge exposes both as separate fields.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Annotation.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Annotation")
public class Annotation extends Element {

    private Reference authorReference;
    private String authorString;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime time;

    /** Markdown text of the annotation. */
    private String text;
}
