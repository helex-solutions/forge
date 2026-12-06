/**
 * FHIR data types for Forge: the hand-written R5 complex types ({@link org.helex.forge.datatype.Identifier},
 * {@link org.helex.forge.datatype.HumanName}, {@link org.helex.forge.datatype.CodeableConcept}, ...), their
 * {@link org.helex.forge.datatype.Element} base class, the primitive helpers ({@code FhirDate},
 * {@code FhirDateTime}) and the HelexEMR-specific types such as {@link org.helex.forge.datatype.LocalizedName}.
 *
 * <p>Ships in {@code forge-model}, whose only runtime dependency is {@code jackson-annotations}; the
 * resources, the registry and the Jackson module that reads and writes these types are in
 * {@code forge-core}.
 */
package org.helex.forge.datatype;
