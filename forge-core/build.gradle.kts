dependencies {
    // The datatypes, org.helex.forge.util and the validation annotations. `api`, so a consumer of
    // forge-core keeps getting them with unchanged imports.
    api(project(":forge-model"))
    api(libs.jackson.databind)
    api(libs.jackson.annotations)

    compileOnly(libs.jakarta.validation.api)
}

// The corpus measurements of docs/release-conversion.md § 7. Run by hand, never by `build` or CI:
// they read HL7's example packages from the FHIR package cache (~/.fhir/packages, or
// -Dforge.fhirPackages=<dir>), download nothing, and rewrite the tables under docs/corpus.
//
//   ./gradlew :forge-core:readWriteCorpus -Prelease=R5
tasks.register<JavaExec>("readWriteCorpus") {
    group = "verification"
    description = "Read every HL7 example of a release into Forge classes, write it back, and table what came back."
    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("org.helex.forge.corpus.ReadWriteCorpus")
    workingDir = rootProject.projectDir
    args(providers.gradleProperty("release").getOrElse("R5"))
    providers.systemProperty("forge.fhirPackages").orNull?.let { systemProperty("forge.fhirPackages", it) }
}

//   ./gradlew :forge-core:roundTripCorpus
tasks.register<JavaExec>("roundTripCorpus") {
    group = "verification"
    description =
        "Convert every HL7 example of the types Forge converts to the other release and back, and table what came back."
    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("org.helex.forge.corpus.RoundTripCorpus")
    workingDir = rootProject.projectDir
    providers.systemProperty("forge.fhirPackages").orNull?.let { systemProperty("forge.fhirPackages", it) }
}

//   ./gradlew :forge-core:modelCoverage -Prelease=R5
// Every element of a release a Forge class does not hold as the release defines it, from the shape
// tables alone: reads no package.
tasks.register<JavaExec>("modelCoverage") {
    group = "verification"
    description = "Compare every Forge class with the shape of its type in a release, element by element."
    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("org.helex.forge.convert.ModelCoverage")
    workingDir = rootProject.projectDir
    args(providers.gradleProperty("release").getOrElse("R5"))
}

//   ./gradlew :forge-core:convertExample -Pfile=<a resource as JSON> -Pfrom=R4 -Pto=R5
// Prints what one resource becomes in the other release, what the conversion reported, and what of
// the result is not of that release in shape. For looking into a line of the round-trip tables.
tasks.register<JavaExec>("convertExample") {
    group = "verification"
    description = "Convert one resource (JSON) to another FHIR release and print the result and the report."
    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("org.helex.forge.corpus.ConvertExample")
    workingDir = rootProject.projectDir
    args(
        providers.gradleProperty("file").getOrElse(""),
        providers.gradleProperty("from").getOrElse("R4"),
        providers.gradleProperty("to").getOrElse("R5"),
    )
    providers.systemProperty("forge.fhirPackages").orNull?.let { systemProperty("forge.fhirPackages", it) }
}
