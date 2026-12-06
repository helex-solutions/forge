package org.helex.forge.modelgen;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The element walk, at depth, and the accounting that keeps it honest.
 *
 * <p>The walk used to read one level below the root and drop everything under it. That is harmless
 * for the wearable models, which are flat, and loses most of a message for an X-Road registry,
 * where a response is routinely {@code response.arved.arve.*}: measured over 92 logical models
 * converted from {@code kirst.wsdl}, three models lost 26 elements, the worst carrying 7 of its
 * message's 60. Nothing said so — the run exited 0 and the record compiled and serialised.
 *
 * <p>So these tests assert on the components that must be present, never on the exit status or the
 * number of files written, because those are exactly what the defect left intact.
 */
class ElementTreeTest {

    /** The shape the defect was found on, from the differential's element paths. */
    private static SdFixtures doublyNested() {
        return SdFixtures.logical("probe", "Msg")
                .element("response", "BackboneElement")
                .element("response.arved", "BackboneElement")
                .list("response.arved.arve", "BackboneElement")
                .element("response.arved.arve.arveHkId", "string")
                .element("response.vead", "SomeNamedType");
    }

    private static Path emit(Path tmp, SdFixtures... sds) throws IOException {
        Path input = tmp.resolve("sd");
        for (SdFixtures sd : sds) {
            sd.writeTo(input);
        }
        Path out = tmp.resolve("out");
        new LogicalModelEmitter(SdFixtures.spec(input, out).build()).run();
        return out;
    }

    private static String source(Path out, String name) throws IOException {
        return Files.readString(out.resolve("org/helex/forge/modelgen/probe/probe/" + name + ".java"));
    }

    @Test
    void nestsAGroupInsideAGroupInsteadOfDroppingIt(@TempDir Path tmp) throws IOException {
        String java = source(emit(tmp, doublyNested()), "Msg");

        // Every level of the subtree, by the declaration that has to be there for the message to
        // reach the wire whole.
        assertThat(java)
                .contains("public static class Response extends BackboneElement")
                .contains("public static class Arved extends BackboneElement")
                .contains("public static class Arve extends BackboneElement")
                .contains("private String arveHkId;")
                .contains("private List<Arve> arve;")
                .contains("private Arved arved;")
                .contains("private Response response;")
                // The sibling that referenced a named type was never the broken case; it stays.
                .contains("private SomeNamedType vead;");
    }

    @Test
    void declaresEachNestedClassInsideItsOwnParent(@TempDir Path tmp) throws IOException {
        String java = source(emit(tmp, doublyNested()), "Msg");

        // Arve inside Arved inside Response, not three siblings of the top-level class. Read off
        // the indentation, which is the only place the nesting shows: JavaPoet emits a type's
        // nested types after its fields, so source position says nothing about containment.
        assertThat(java)
                .contains("\n    public static class Response extends BackboneElement")
                .contains("\n        public static class Arved extends BackboneElement")
                .contains("\n            public static class Arve extends BackboneElement")
                .contains("\n            private List<Arve> arve;");
    }

    @Test
    void refusesToDropAnElementThatCarriesSubElements(@TempDir Path tmp) {
        // A segment that is not a Java identifier is skipped. A leaf can be; a subtree cannot be,
        // because that is the silent data loss this whole class is about.
        assertThatThrownBy(() -> emit(
                        tmp,
                        SdFixtures.logical("probe", "Msg")
                                .element("value[x]", "BackboneElement")
                                .element("value[x].unit", "string")))
                .isInstanceOf(GenerationException.class)
                .hasMessageContaining("Msg.value[x]")
                .hasMessageContaining("carries sub-elements");
    }

    @Test
    void acceptsAConstraintOnANamedTypesSubElement(@TempDir Path tmp) throws IOException {
        // Constraining `vead.kood` does not make `vead` a backbone: the named type models it. The
        // element is accounted for without being emitted, so the run does not fail over it.
        String java = source(
                emit(
                        tmp,
                        SdFixtures.logical("probe", "Msg")
                                .element("vead", "SomeNamedType")
                                .element("vead.kood", "string")),
                "Msg");

        assertThat(java).contains("private SomeNamedType vead;").doesNotContain("class Vead");
    }

    @Test
    void treatsAnUndeclaredParentAsAGroup(@TempDir Path tmp) throws IOException {
        // Only the leaf is declared. The old walk required the parent row and dropped the branch
        // without it; an implied parent is a group holding what was declared under it.
        String java = source(emit(tmp, SdFixtures.logical("probe", "Msg").element("response.kood", "string")), "Msg");

        assertThat(java)
                .contains("public static class Response extends BackboneElement")
                .contains("private String kood;");
    }
}
