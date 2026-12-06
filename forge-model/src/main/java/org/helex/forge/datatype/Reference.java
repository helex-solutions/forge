package org.helex.forge.datatype;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Reference — a reference from one resource to another.
 *
 * <p>See https://hl7.org/fhir/references.html#Reference.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Reference")
public class Reference extends Element implements Validatable {

    /** Literal reference — relative (e.g. {@code Patient/123}), internal (#id) or absolute URL. */
    private String reference;

    /** Logical type of the target resource (e.g. {@code Patient}). */
    private String type;

    /** Logical identifier of the target resource when no literal reference is available. */
    private Identifier identifier;

    /** Display string for the reference. */
    private String display;

    /**
     * Non-FHIR Helex performance extension: a denormalized snapshot of a {@code Reference<PractitionerRole>}'s
     * practitioner / organization / role / specialty, so consumers can render and match without
     * dereferencing the role. Internal / jsonb only — the FHIR projection strips it (or, when
     * {@link #reference} is absent, emits it as a <em>contained</em> {@code PractitionerRole}). Snapshot
     * at write, refreshed on re-save. See {@code architecture/data/11-reference-role-context.md}.
     */
    private RoleContext contained;

    public Reference() {}

    public Reference(String reference) {
        this.reference = reference;
    }

    public Reference(String type, String id) {
        Objects.requireNonNull(type);
        this.type = type;
        this.reference = type + "/" + id;
    }

    public Reference(Identifier identifier) {
        this.identifier = identifier;
    }

    public static Reference to(String type, String id) {
        return new Reference(type, id);
    }

    public static Reference literal(String reference) {
        return new Reference(reference);
    }

    /** Extract the resource type from the reference string, e.g. "Patient" from "Patient/123". */
    public String extractTypeFromReference() {
        if (reference == null) {
            return null;
        }
        String[] tokens = reference.split("/");
        return tokens.length > 1 ? tokens[tokens.length - 2] : null;
    }

    /** Extract the logical id from the reference string. */
    public String extractIdFromReference() {
        if (reference == null) {
            return null;
        }
        return reference.substring(reference.lastIndexOf('/') + 1);
    }

    /** Extract the id from a reference that may point at a contained resource ("#id"). */
    public String extractContainedIdFromReference() {
        if (reference == null) {
            return null;
        }
        int slashIndex = reference.lastIndexOf('/');
        if (slashIndex >= 0) {
            return extractIdFromReference();
        }
        if (reference.startsWith("#")) {
            return reference.substring(1);
        }
        return reference;
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        // ref-1: at least one of reference, identifier, or display must be present.
        boolean hasRef = reference != null && !reference.isEmpty();
        boolean hasIdent = identifier != null;
        boolean hasDisplay = display != null && !display.isEmpty();
        if (!hasRef && !hasIdent && !hasDisplay) {
            errors.add(new ValidationError(
                    "reference", "ref-1", "Reference must have at least one of reference, identifier, or display"));
        }
        return errors;
    }
}
