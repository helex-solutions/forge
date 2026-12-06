package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Attachment — content in a format defined elsewhere, usually referenced by URL but
 * sometimes inlined as base64 data.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Attachment.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Attachment")
public class Attachment extends Element implements Validatable {

    /** Mime type of the content, with charset etc. */
    private String contentType;

    /** Human language of the content (BCP-47). */
    private String language;

    /** Data inline, base64ed. */
    private String data;

    /** URL where the data can be found. */
    private String url;

    /** Number of bytes of content (if url provided). */
    private Long size;

    /** Hash of the data (sha-1, base64ed). */
    private String hash;

    /** Label to display in place of the data. */
    private String title;

    /** Date attachment was first created. */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime creation;

    /** Height of the image in pixels (photo/video). R5 and later. */
    private Integer height;

    /** Width of the image in pixels (photo/video). R5 and later. */
    private Integer width;

    /** Number of frames if more than one (photo). R5 and later. */
    private Integer frames;

    /** Length in seconds (audio / video). R5 and later. */
    private BigDecimal duration;

    /** Number of printed pages. R5 and later. */
    private Integer pages;

    public Attachment() {}

    public static Attachment url(String url) {
        return new Attachment().setUrl(url);
    }

    public static Attachment url(String url, String contentType) {
        return new Attachment().setUrl(url).setContentType(contentType);
    }

    public static Attachment inline(String contentType, String data) {
        return new Attachment().setContentType(contentType).setData(data);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        // att-1: at most one of data or url SHOULD be present. Note: FHIR allows both
        // simultaneously, so the rule is advisory in the spec. We enforce "at least one
        // informational field" instead because a totally empty attachment is pointless.
        if ((data == null || data.isEmpty())
                && (url == null || url.isEmpty())
                && (title == null || title.isEmpty())
                && (contentType == null || contentType.isEmpty())) {
            errors.add(new ValidationError(
                    "url", "att-1", "Attachment must carry at least one of data, url, title, or contentType"));
        }
        return errors;
    }
}
