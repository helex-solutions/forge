// forge-hl7-extensions — the HL7 standard extensions (hl7.fhir.uv.extensions.r5 5.2.0), one class
// per extension, in the package org.helex.forge.extension.hl7 they had in forge-core. Only the
// Maven coordinates changed (org.helex.forge:forge-hl7-extensions).
//
// HL7ExtensionsBootstrap registers them through forge-core's ForgeBootstrapContribution service,
// declared in META-INF/services, so adding this jar to a classpath is all a consumer does: with it,
// ForgeCoreBootstrap.init() maps every extension URL to its class. Without it, an HL7 extension in
// a resource stays the generic Extension it was read as and its URL resolves to no class, as for
// every unregistered extension (an UnknownExtension to a consumer that maps URLs to models).
//
// The classes are generated and committed:
//
//   python3 scripts/generators/gen-hl7-uv-extensions.py \
//     <hl7.fhir.uv.extensions.r5#5.2.0 package dir> \
//     forge-hl7-extensions/src/main/java/org/helex/forge/extension/hl7 <manifest>
//   python3 scripts/generators/gen-hl7-uv-bootstrap.py <manifest> \
//     forge-hl7-extensions/src/main/java/org/helex/forge/extension/hl7/HL7ExtensionsBootstrap.java
//   ./gradlew spotlessApply

dependencies {
    // The extensions extend forge-core's ExtensionModel and carry forge-model datatypes, and the
    // bootstrap registers into forge-core's registry. `api` so consumers get the base types.
    api(project(":forge-core"))
}
