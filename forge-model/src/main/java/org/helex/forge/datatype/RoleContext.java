package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * Non-FHIR performance extension carried on a {@link Reference} to a {@code PractitionerRole}: a
 * denormalized, snapshot-at-write copy of the role's practitioner / organization / role / specialty,
 * so a consumer holding the reference can render and match <em>who / where / which-role / which-specialty</em>
 * without dereferencing the role.
 *
 * <p>Same staleness contract as {@link Reference#display} — a snapshot taken at write time, refreshed
 * when the owning row is re-saved. It is <strong>internal-only</strong>: stripped from the FHIR wire
 * format by the FHIR projection layer; when the carrying {@link Reference} has no literal
 * {@code reference}, the projection emits this snapshot as a <em>contained</em> {@code PractitionerRole}
 * instead. See {@code architecture/data/11-reference-role-context.md}.
 */
@Getter
@Setter
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class RoleContext {

    /** The practitioner filling the role — Reference to {@code Practitioner}. */
    private Reference practitioner;

    /** The organization the role is at — Reference to {@code Organization}. */
    private Reference organization;

    /** The role(s) — FHIR {@code PractitionerRole.code}. */
    private List<CodeableConcept> role;

    /** The specialty(ies) — FHIR {@code PractitionerRole.specialty}. */
    private List<CodeableConcept> specialty;

    public RoleContext addRole(CodeableConcept r) {
        if (role == null) {
            role = new ArrayList<>();
        }
        role.add(r);
        return this;
    }

    public RoleContext addSpecialty(CodeableConcept s) {
        if (specialty == null) {
            specialty = new ArrayList<>();
        }
        specialty.add(s);
        return this;
    }

    /** True when no snapshot data is present (used by the FHIR projection to decide whether to emit). */
    public boolean isEmpty() {
        return practitioner == null
                && organization == null
                && (role == null || role.isEmpty())
                && (specialty == null || specialty.isEmpty());
    }
}
