package org.helex.forge.resource;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.LocalizedName;
import org.helex.forge.validation.TypeForged;

/**
 * Space — a Helex-original FHIR resource describing a terminology authoring workspace: the unit
 * that groups the CodeSystems, ValueSets and MapSets an editorial team works on together, and that
 * every wiki page in Owliki belongs to. It has no HL7 FHIR equivalent — base FHIR has no notion of
 * an authoring workspace at all — whereas the terminology suite needs a first-class, referenceable
 * one so that a page's {@code space} ({@code {"reference":"Space/123","type":"Space"}}) resolves.
 *
 * <p>This is a Helex-internal resource (canonical namespace {@code helex.org}); it is not a
 * standard FHIR resource type and is not intended for external interop. The authoritative model is
 * the TEDY {@code tedy.space} entity — this resource is its FHIR projection, and TEDY remains its
 * sole writer. Consumers (Owliki) hold a {@code Reference} to it rather than a foreign key, so a
 * deployment may run them against separate databases.
 *
 * <p>Deliberately a projection and not a mirror: {@code tedy.space.integration} (git/DevOps sync
 * credentials and directory overrides) is TEDY's own operational configuration and has no place in
 * a resource other services read.
 *
 * <p>Registered URL-only in {@link org.helex.forge.registry.ForgeCoreBootstrap} (like
 * {@code LocalizedName} and {@link SlotType}): it belongs to no HL7 FHIR version bucket.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/Space")
public class Space extends DomainResource {

    /** Installation-unique workspace code — the stable handle URLs and git directories use. */
    private String code;

    /** Multi-lingual display name. At least one locale entry is expected. */
    private LocalizedName names;

    /** Multi-lingual long description shown on the space's landing page. */
    private LocalizedName description;

    /** Whether the space is in active use; inactive spaces stay readable but are not offered. */
    private Boolean active;

    /** Whether the space's content is visible outside the team that owns it. */
    private Boolean shared;

    /** Whether the space's resources take part in cross-space global search. */
    private Boolean globalSearch;

    /**
     * Terminology server ids this space authors against. Mirrors {@code tedy.space.servers} — note
     * the column was named {@code terminology_servers} before the schema recreation.
     */
    private List<String> servers;
}
