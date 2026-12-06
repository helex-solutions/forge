package org.helex.forge.validation;

import java.util.List;

/**
 * Marker interface for hand-written Forge datatypes and resources that carry their own
 * validation rules (mandatory fields, terminology bindings, cross-field invariants).
 *
 * <p>{@code ForgeValidator} discovers implementations via {@code instanceof} during its walk
 * and calls {@link #validate(TerminologyClient)} with the validator's injected terminology
 * client. The errors returned are aggregated into the overall result with their field paths
 * prefixed by the walker's current path.
 *
 * <p>Classes with no rules don't need to implement this interface; {@code ForgeValidator}
 * still runs annotation-based rules ({@code @ForgeRequired}, {@code @ForgeBinding},
 * {@code @ForgePattern}) and descriptor-based rules registered in {@code ForgeRegistry}.
 * Hand-written classes use {@code validate()} because the method body can express things
 * annotations cannot — cross-field checks, inherited rules, and conditional validation.
 *
 * <p>Contract:
 *
 * <ul>
 *   <li>Return a non-null list; an empty list means "no errors".
 *   <li>Never throw. Collect errors and return them.
 *   <li>Do not recurse into child elements — the walker handles nested recursion.
 *   <li>Field paths in the returned errors are relative to the implementing class; the walker
 *       prepends the outer path.
 *   <li>Honour {@link TerminologyClient#NOOP} semantics when no terminology server is wired up
 *       — NOOP always returns {@code true}, so any binding check against NOOP passes.
 * </ul>
 */
public interface Validatable {

    List<ValidationError> validate(TerminologyClient tc);
}
