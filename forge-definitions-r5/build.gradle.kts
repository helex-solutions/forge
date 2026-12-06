// forge-definitions-r5 — resources only: the subset of FHIR R5 core
// StructureDefinitions / ValueSets / CodeSystems that a HAPI instance validator
// needs for the resource types in roots.txt. Generated, never hand-edited:
//
//   python3 scripts/generators/gen-base-definitions.py \
//     <definitions.json.zip | hl7.fhir.r5.core package dir> \
//     forge-definitions-r5/roots.txt \
//     forge-definitions-r5/src/main/resources/org/helex/forge/definitions/r5 \
//     --extensions <hl7.fhir.uv.extensions.r5#5.2.0 package dir> \
//     --forge-hl7 forge-hl7-extensions/src/main/java/org/helex/forge/extension/hl7 \
//     --terminology <hl7.terminology.r5#7.4.0 package dir> \
//     --cross-version forge-definitions-r5/cross-version \
//     --extra-terminology forge-definitions-r5/extra-terminology.txt
//
// Consumers load `org/helex/forge/definitions/r5/index.txt` from the classpath
// and parse each listed file. See docs/r5-base-definitions.md.

dependencies {
    testImplementation(libs.jackson.databind)
}

// roots.txt and forge-hl7-extensions' extension/hl7 sources are the generator's inputs;
// the test reads both to check the shipped subset still covers them.
tasks.withType<Test> {
    systemProperty("forge.definitions.roots", file("roots.txt").absolutePath)
    // forge-hl7-extensions' HL7 extension classes — every one must have its definition shipped.
    systemProperty(
        "forge.hl7.extensions",
        rootProject.file("forge-hl7-extensions/src/main/java/org/helex/forge/extension/hl7").absolutePath,
    )
    // Hand-authored HL7 cross-version extensions (no HL7 R5-target package yet) — every one must ship.
    systemProperty("forge.cross.version", file("cross-version").absolutePath)
    // ValueSets/CodeSystems no required binding reaches but an emr module emits — every one must ship.
    systemProperty("forge.extra.terminology", file("extra-terminology.txt").absolutePath)
}
