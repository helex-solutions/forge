package org.helex.forge.datatype;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.resource.Patient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Every datatype and resource deserializes from JSON through its no-arg constructor + setters, never through a
 * convenience constructor — under Jackson 3's defaults, under Jackson 2's, and in {@link ForgeMapper}.
 *
 * <p>Forge compiles with {@code -parameters}, so a public convenience constructor such as
 * {@code CodeableConcept(Coding... coding)} carries its parameter names into the bytecode. Jackson 3
 * (what Spring Boot 4 consumers use at the web boundary) treats such a constructor as an implicit
 * properties creator: a body that omits the parameter then reaches it as {@code null}, and
 * {@code {"text":"x"}} failed with an NPE. An empty object is the sharpest probe — it omits every
 * constructor parameter at once.
 */
class DatatypeJsonCreatorTest {

    /** A mapper without ForgeModule on Jackson 2's defaults, as a consumer that kept them builds it. */
    private static final tools.jackson.databind.json.JsonMapper JACKSON2_DEFAULTS =
            tools.jackson.databind.json.JsonMapper.builderWithJackson2Defaults()
                    .disable(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                    .build();

    private static final tools.jackson.databind.json.JsonMapper JACKSON3 =
            tools.jackson.databind.json.JsonMapper.builder()
                    .disable(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                    .build();

    /** Concrete datatypes and resources with a public no-arg constructor — the ones JSON can build. */
    static Stream<Class<?>> datatypes() throws Exception {
        List<Class<?>> types = new ArrayList<>();
        // The datatypes ship in forge-model and the resources in forge-core: two class roots.
        scan(CodeableConcept.class, types);
        scan(Patient.class, types);
        assertThat(types).as("datatype scan found the package").contains(CodeableConcept.class, Coding.class);
        return types.stream();
    }

    /**
     * Every class in the package of {@code anchor}, read from the class root {@code anchor} was loaded
     * from: a classes directory, or a jar (forge-model reaches forge-core's tests as its jar).
     */
    private static void scan(Class<?> anchor, List<Class<?>> types) throws Exception {
        String pkg = anchor.getPackageName();
        String path = pkg.replace('.', '/');
        // The main-classes root (not getResource(pkg), which resolves to the test classes first).
        File root = new File(
                anchor.getProtectionDomain().getCodeSource().getLocation().toURI());
        List<String> names = new ArrayList<>();
        if (root.isDirectory()) {
            for (File f : new File(root, path).listFiles()) {
                names.add(f.getName());
            }
        } else {
            try (JarFile jar = new JarFile(root)) {
                jar.stream()
                        .map(JarEntry::getName)
                        .filter(n -> n.startsWith(path + "/") && n.indexOf('/', path.length() + 1) < 0)
                        .forEach(n -> names.add(n.substring(path.length() + 1)));
            }
        }
        for (String name : names) {
            if (!name.endsWith(".class") || name.contains("$")) {
                continue;
            }
            Class<?> type = Class.forName(pkg + "." + name.substring(0, name.length() - ".class".length()));
            if (type.isInterface()
                    || type.isEnum()
                    || Modifier.isAbstract(type.getModifiers())
                    || !Modifier.isPublic(type.getModifiers())
                    || !hasPublicNoArgConstructor(type)) {
                continue;
            }
            types.add(type);
        }
    }

    private static boolean hasPublicNoArgConstructor(Class<?> type) {
        for (Constructor<?> c : type.getConstructors()) {
            if (c.getParameterCount() == 0) {
                return true;
            }
        }
        return false;
    }

    @ParameterizedTest(name = "Jackson 3: {0} from an empty object")
    @MethodSource("datatypes")
    void jackson3_empty_object(Class<?> type) {
        assertThatCode(() -> JACKSON3.readValue("{}", type)).doesNotThrowAnyException();
    }

    @ParameterizedTest(name = "Jackson 2 defaults: {0} from an empty object")
    @MethodSource("datatypes")
    void jackson2_defaults_empty_object(Class<?> type) {
        assertThatCode(() -> JACKSON2_DEFAULTS.readValue("{}", type)).doesNotThrowAnyException();
    }

    @ParameterizedTest(name = "ForgeMapper: {0} from an empty object")
    @MethodSource("datatypes")
    void forge_mapper_empty_object(Class<?> type) {
        assertThatCode(() -> ForgeMapper.instance().readValue("{}", type)).doesNotThrowAnyException();
    }

    @Test
    void text_only_codeable_concept_reads_under_every_mapper() throws Exception {
        CodeableConcept j3 = JACKSON3.readValue("{\"text\":\"dup\"}", CodeableConcept.class);
        CodeableConcept j2 = JACKSON2_DEFAULTS.readValue("{\"text\":\"dup\"}", CodeableConcept.class);
        CodeableConcept forge = ForgeMapper.instance().readValue("{\"text\":\"dup\"}", CodeableConcept.class);
        assertThat(j3.getText()).isEqualTo("dup");
        assertThat(j2.getText()).isEqualTo("dup");
        assertThat(forge.getText()).isEqualTo("dup");
    }

    @Test
    void coded_codeable_concept_keeps_its_codings() throws Exception {
        String json = "{\"coding\":[{\"system\":\"http://loinc.org\",\"code\":\"2823-3\"}],\"text\":\"K\"}";
        CodeableConcept cc = JACKSON3.readValue(json, CodeableConcept.class);
        assertThat(cc.getText()).isEqualTo("K");
        assertThat(cc.getCoding()).singleElement().satisfies(c -> {
            assertThat(c.getSystem()).isEqualTo("http://loinc.org");
            assertThat(c.getCode()).isEqualTo("2823-3");
        });
    }

    @Test
    void varargs_constructor_tolerates_null() {
        assertThatCode(() -> new CodeableConcept((Coding[]) null)).doesNotThrowAnyException();
    }
}
