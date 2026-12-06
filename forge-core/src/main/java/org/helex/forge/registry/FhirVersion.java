package org.helex.forge.registry;

/**
 * Supported FHIR versions for Forge models.
 *
 * <p>Forge models use a base class + version-specific subclass pattern. Types that do not exist in
 * a given FHIR version simply have no subclass for that version (for example {@code
 * CodeableReference} has no {@code .R4} subclass because the type was introduced in R5).
 */
public enum FhirVersion {
    R4,
    R5,
    R6
}
