package org.helex.forge.gen;

import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.TypeName;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.Set;

/**
 * Maps FHIR type names to JavaPoet {@link TypeName}s in the Forge type universe.
 *
 * <p>Primitives go to java.lang / java.time. Complex types default to
 * {@code org.helex.forge.datatype.*} so generated code transparently references the
 * hand-written base datatypes. A short override list routes resource base classes
 * ({@code Resource}, {@code DomainResource}) into {@code org.helex.forge.resource.*}
 * instead — they live on the resource side of the package split.
 */
final class FhirTypeMap {

    private static final String DT = "org.helex.forge.datatype";
    private static final String RES = "org.helex.forge.resource";

    /**
     * FHIR type names that resolve to the {@code org.helex.forge.resource} package instead of
     * the default {@code org.helex.forge.datatype}. Keep in sync with the hand-written resource
     * base classes and the hand-written terminology, security and conformance resources.
     */
    private static final Set<String> RESOURCE_PACKAGE_TYPES = Set.of(
            // Base resource types
            "Resource",
            "DomainResource",
            "CanonicalResource",
            "MetadataResource",
            // Hand-written clinical resources (Phase 1)
            "Patient",
            "Practitioner",
            "PractitionerRole",
            "Organization",
            "Location",
            // terminology resources
            "CodeSystem",
            "ValueSet",
            "ConceptMap",
            "NamingSystem",
            "TerminologyCapabilities",
            // security / audit resources
            "Provenance",
            "Consent",
            "AuditEvent",
            "Permission",
            // structural / conformance resources
            "StructureDefinition",
            "CapabilityStatement",
            "ImplementationGuide",
            "SearchParameter",
            "MessageDefinition",
            "OperationDefinition",
            "CompartmentDefinition",
            "StructureMap",
            "GraphDefinition",
            // Wire-format containers (hand-written)
            "Bundle",
            "OperationOutcome",
            "Parameters");

    private static final Map<String, TypeName> PRIMITIVES = Map.ofEntries(
            Map.entry("boolean", TypeName.get(Boolean.class)),
            Map.entry("integer", TypeName.get(Integer.class)),
            Map.entry("integer64", TypeName.get(Long.class)),
            Map.entry("positiveInt", TypeName.get(Integer.class)),
            Map.entry("unsignedInt", TypeName.get(Integer.class)),
            Map.entry("decimal", TypeName.get(BigDecimal.class)),
            Map.entry("string", TypeName.get(String.class)),
            Map.entry("code", TypeName.get(String.class)),
            Map.entry("id", TypeName.get(String.class)),
            Map.entry("uri", TypeName.get(String.class)),
            Map.entry("url", TypeName.get(String.class)),
            Map.entry("canonical", TypeName.get(String.class)),
            Map.entry("oid", TypeName.get(String.class)),
            Map.entry("uuid", TypeName.get(String.class)),
            Map.entry("markdown", TypeName.get(String.class)),
            Map.entry("base64Binary", TypeName.get(String.class)),
            Map.entry("xhtml", TypeName.get(String.class)),
            Map.entry("date", TypeName.get(LocalDate.class)),
            Map.entry("dateTime", TypeName.get(OffsetDateTime.class)),
            Map.entry("instant", TypeName.get(OffsetDateTime.class)),
            Map.entry("time", TypeName.get(LocalTime.class)));

    private FhirTypeMap() {}

    /** Return the JavaPoet {@link TypeName} for a FHIR type name. Returns {@code null} if unknown. */
    static TypeName resolve(String fhirType) {
        if (fhirType == null) {
            return null;
        }
        TypeName primitive = PRIMITIVES.get(fhirType);
        if (primitive != null) {
            return primitive;
        }
        if (Character.isUpperCase(fhirType.charAt(0))) {
            if (RESOURCE_PACKAGE_TYPES.contains(fhirType)) {
                return ClassName.get(RES, fhirType);
            }
            // Default: complex types live under org.helex.forge.datatype.
            return ClassName.get(DT, fhirType);
        }
        // Fallback for specialized primitive variants (e.g. "http://hl7.org/fhirpath/System.String")
        return TypeName.get(String.class);
    }
}
