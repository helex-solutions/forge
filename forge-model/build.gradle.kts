// forge-model — the FHIR datatypes (org.helex.forge.datatype), org.helex.forge.util and the
// phase-1 validation annotations and types (org.helex.forge.validation), as a jar with one
// runtime dependency, jackson-annotations. For a consumer that stores or passes Forge datatypes
// (a Period, a Reference, a LocalizedName) and never reads or writes a FHIR resource.
//
// What stays in forge-core: the resources, the registry and its bootstrap, the Jackson module
// (ForgeMapper), release conversion, the extension base classes and the Helex extensions, and
// ForgeValidator (org.helex.forge.validator), the one validation class that reads the registry.
// forge-core depends on this module via `api`, so a consumer of forge-core sees no difference.
//
// Keep it that way: the datatypes import com.fasterxml.jackson.annotation and nothing else of
// Jackson. A class here that needs jackson-databind, the registry or a resource belongs in
// forge-core instead.

dependencies {
    api(libs.jackson.annotations)
}
