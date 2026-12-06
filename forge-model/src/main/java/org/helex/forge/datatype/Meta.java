package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Meta — metadata about a resource, present on every FHIR resource.
 *
 * <p>See https://hl7.org/fhir/resource.html#Meta.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Meta")
public class Meta extends Element {

    /** Version-specific identifier of this version of the resource. */
    private String versionId;

    /** When the resource version last changed. */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime lastUpdated;

    /** A URI that identifies the source system of the resource. */
    private String source;

    /** Profiles this resource claims to conform to. */
    private List<String> profile;

    /** Security labels applied to this resource. */
    private List<Coding> security;

    /** Tags applied to this resource. */
    private List<Coding> tag;
}
