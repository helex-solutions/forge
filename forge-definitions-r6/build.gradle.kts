// forge-definitions-r6 — resources only: the subset of FHIR R6 core
// (hl7.fhir.r6.core#6.0.0-snapshot1) StructureDefinitions / ValueSets /
// CodeSystems that an instance validator needs for the resource types in
// roots.txt. Generated, never hand-edited:
//
//   python3 scripts/generators/gen-base-definitions.py \
//     <hl7.fhir.r6.core#6.0.0-snapshot1 package dir> \
//     forge-definitions-r6/roots.txt \
//     forge-definitions-r6/src/main/resources/org/helex/forge/definitions/r6 \
//     --terminology <hl7.terminology.r5#7.4.0 package dir> \
//     --extra-terminology forge-definitions-r6/extra-terminology.txt
//
// No HL7 extensions and no cross-version extensions: HL7 publishes neither for R6
// yet (see docs/r6-base-definitions.md). Consumers load
// `org/helex/forge/definitions/r6/index.txt` from the classpath and parse each
// listed file, as for forge-definitions-r5.

dependencies {
    testImplementation(libs.jackson.databind)
}

// roots.txt and extra-terminology.txt are the generator's inputs; the test reads both to check the
// shipped subset still covers them.
tasks.withType<Test> {
    systemProperty("forge.definitions.roots", file("roots.txt").absolutePath)
    systemProperty("forge.extra.terminology", file("extra-terminology.txt").absolutePath)
}
