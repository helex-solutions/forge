// forge-model-gen — the reusable emitter that turns logical StructureDefinitions
// into Java types.
//
// Two carriers, one walker:
//   LOMBOK_POJO  — @Getter/@Setter/@Accessors classes extending forge-model's
//                  Element (or a spec's fallbackSuperclass, e.g. forge-ee's
//                  ExchangeResource). This is what forge-wearable has emitted since the
//                  wearable IG landed; the code here is that emitter, lifted out
//                  verbatim so its output stays byte-identical.
//   WIRE_RECORD  — Java records carrying Jackson XML annotations, for logical
//                  models that describe an XML-on-the-wire structure (an X-Road
//                  producer's xsd:sequence).
//
// Generator-only module. Nothing in the published model jars may depend on it at
// run time — consumers wire it into a maintainer-only Gradle task, the way
// :forge-wearable:generateModels and the :forge-ig-gen tasks do.
dependencies {
    implementation(libs.jackson.databind)

    // `api`, not `implementation`: javapoet types appear in this module's public
    // signatures — WireOptions.constant(ClassName, String) and the spec builder's
    // fallbackSuperclass / backboneSuperclass / typeForgedAnnotation all take a
    // ClassName. Declared as `implementation` it compiled here but left every caller
    // that configures those to re-declare javapoet itself to name the argument type.
    api(libs.javapoet)

    // The wire-mode test compiles its own generated records with javac and
    // round-trips them through an XmlMapper: the only way to assert that element
    // order survives into the serialised XML is to serialise it.
    testImplementation(libs.jackson.dataformat.xml)
}
