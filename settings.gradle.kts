rootProject.name = "forge"

// The datatypes, org.helex.forge.util and the validation annotations, formerly in forge-core: a
// jar whose only dependency is jackson-annotations. forge-core depends on it via api.
include(":forge-model")
include(":forge-core")
// The HL7 standard extensions (org.helex.forge.extension.hl7), formerly in forge-core: a jar of
// their own, registered through ForgeBootstrapContribution like the Estonian layer's forge-ee.
include(":forge-hl7-extensions")
include(":forge-gen")
include(":forge-model-gen")
include(":forge-wearable")
include(":forge-wearable-import")
include(":forge-definitions-r5")
include(":forge-definitions-r6")
// The Estonian layer (forge-ee, forge-ee-xsl, the X-Road client forge-xroad, the IG model
// generator forge-ig-gen and the forge-ig conformance sources) lives in its own repository,
// helex-solutions/forge-ee, and builds against this repository's published artifacts.

// `comm-client/` is a TypeScript sibling — published to GitHub Packages npm
// as @helex-solutions/comm-client. It builds with npm/Vite and is intentionally NOT
// wired into Gradle. CI publishes via .github/workflows/publish-comm-client.yml.
// See comm-client/README.md and comm-client/PUBLISHING.md.
