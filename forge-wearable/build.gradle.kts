// forge-wearable — Java POJOs generated from the wearable IG's StructureDefinitions
// (kind: logical). One subpackage per vendor: org.helex.forge.wearable.{apple,fitbit,google,polar,samsung}.
//
// The emitter lives in :forge-model-gen and is shared with any other module that
// authors logical models; org.helex.forge.wearable.gen.WearableGenerator is the
// wearable configuration of it (marker, base package, URL convention) and is exposed
// as the :forge-wearable:generateModels Gradle task. Generated sources are committed
// to Git per Forge's convention — `generateModels` is a maintainer-only step,
// not a build-time hook.
//
// Build only this module:
//   ./gradlew :forge-wearable:build
// Regenerate from the IG output:
//   ./gradlew :forge-wearable:generateModels \
//     -PwearableInput=$HOME/source/fhir/apple/output

plugins {
    application
}

application {
    mainClass.set("org.helex.forge.wearable.gen.WearableGenerator")
}

// Pin run's working directory to the repo root so relative --output paths behave
// the same way they do for forge-gen.
tasks.named<JavaExec>("run") {
    workingDir = rootProject.projectDir
}

dependencies {
    // Models extend forge-model's Element / BackboneElement and may reference its
    // datatypes (e.g., a future R5 Quantity). Keep this as `api` so consumers of
    // forge-wearable get the base types transitively. forge-model, not forge-core:
    // the models use the datatypes and the validation annotations only, never a
    // resource, the registry or ForgeMapper.
    api(project(":forge-model"))

    // Generator-only dep. It sits on the runtime classpath because we do not
    // currently fence the gen package out of the published jar — it's small,
    // and shipping it lets downstream pipelines re-run generation without
    // rebuilding forge-wearable from source. jackson-databind and javapoet come
    // with it transitively at run time; WearableGenerator itself touches neither.
    implementation(project(":forge-model-gen"))

    // WearableOutputByteIdentityTest reconstructs the input SDs from the committed
    // output, so it writes SD JSONs; and it puts the regenerated sources through the
    // same formatter spotless applies, because that is what produced the committed bytes.
    // (The formatter brings Jackson 2 and Guava of its own; from 2.103.0 on they have no
    // published advisories, so no floor is needed here.)
    testImplementation(libs.jackson.databind)
    testImplementation(libs.palantir.java.format)
}

// palantir-java-format reads javac internals, so running it in-process needs the same
// --add-exports google-java-format documents. Spotless arranges this for its own steps;
// a Test task that calls the formatter directly has to ask for it.
tasks.named<Test>("test") {
    jvmArgs(
        "--add-exports=jdk.compiler/com.sun.tools.javac.api=ALL-UNNAMED",
        "--add-exports=jdk.compiler/com.sun.tools.javac.file=ALL-UNNAMED",
        "--add-exports=jdk.compiler/com.sun.tools.javac.parser=ALL-UNNAMED",
        "--add-exports=jdk.compiler/com.sun.tools.javac.tree=ALL-UNNAMED",
        "--add-exports=jdk.compiler/com.sun.tools.javac.util=ALL-UNNAMED",
    )
}

// Convenience task — same arguments as forge-gen's `run`, but defaults the
// input to the wearable IG's output directory and the output to this module's
// src/main/java.
tasks.register<JavaExec>("generateModels") {
    group = "build"
    description = "Generate Java POJOs from the wearable IG's logical StructureDefinitions."
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("org.helex.forge.wearable.gen.WearableGenerator")
    workingDir = rootProject.projectDir

    val defaultInput =
        rootProject.layout.projectDirectory
            .dir("../../fhir/apple/output")
            .asFile.absolutePath
    val input = providers.gradleProperty("wearableInput").orElse(defaultInput)
    val output =
        providers
            .gradleProperty("wearableOutput")
            .orElse(
                layout.projectDirectory
                    .dir("src/main/java")
                    .asFile.absolutePath,
            )

    args("--input", input.get(), "--output", output.get())
}
