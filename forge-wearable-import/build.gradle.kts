// forge-wearable-import — pure parsers that turn vendor wearable exports into
// forge-wearable LogicalModel POJOs.
//
// Architecture invariants (mirroring forge-core):
//   * No Spring, no JPA, no HTTP client, no FHIR client — pure deserialization.
//   * Streaming over input: parsers expose Stream<T> backed by StAX (XML) or
//     Jackson's streaming JsonParser. Memory footprint is O(record), not
//     O(file).
//   * Vendor-agnostic interface (WearableParser<T>) so HelexEMR services can
//     swap parsers in/out without recompiling.
//
// Build only this artifact:
//   ./gradlew :forge-wearable-import:build
plugins {
    `java-library`
}

dependencies {
    // Models — every parser produces forge-wearable POJOs.
    api(project(":forge-wearable"))

    // Streaming JSON. jackson-core (the streaming API) is pulled in transitively
    // by jackson-databind; the latter is needed for ObjectMapper.readValue when
    // we deserialize a single record off the stream.
    implementation(libs.jackson.databind)

    // (XML uses Java built-in javax.xml.stream — no extra dep.)

    // Tests
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation(libs.assertj.core)
}

tasks.test {
    useJUnitPlatform()
}
