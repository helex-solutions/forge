/**
 * Conversion of a resource between FHIR releases, between the Forge classes of the two: {@code
 * Encounter.R4} to {@code Encounter} and back. {@link org.helex.forge.convert.ReleaseConverter} is
 * the entry point; there is one converter class per type and pair of releases.
 *
 * <p>The rules are those of {@code docs/release-conversion.md}: an element the other release has not
 * is carried as the cross-version extension HL7 defines for it and put back on the way home, a
 * renamed element is mapped, and nothing is left out without a line in the {@link
 * org.helex.forge.convert.ConversionReport}.
 */
package org.helex.forge.convert;
