plugins {
    application
}

application {
    mainClass.set("org.helex.forge.gen.ForgeGenerator")
}

// :forge-gen:run otherwise runs with workingDir = forge-gen/, which makes relative --output
// paths like "forge-core/src/main/java" resolve to forge-gen/forge-core/src/main/java. Pin the
// working directory to the repo root so arguments behave intuitively from the script wrappers.
tasks.named<JavaExec>("run") {
    workingDir = rootProject.projectDir
}

dependencies {
    implementation(project(":forge-core"))
    implementation(libs.picocli)
    implementation(libs.jackson.databind)
    implementation(libs.javapoet)
}
