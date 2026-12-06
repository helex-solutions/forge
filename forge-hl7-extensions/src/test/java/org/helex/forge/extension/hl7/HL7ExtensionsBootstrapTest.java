package org.helex.forge.extension.hl7;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import org.helex.forge.datatype.Extension;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeBootstrapContribution;
import org.helex.forge.registry.ForgeCoreBootstrap;
import org.helex.forge.registry.ForgeUrls;
import org.helex.forge.resource.Patient;
import org.helex.forge.validation.TypeForged;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * {@link HL7ExtensionsBootstrap} is found through {@link ServiceLoader} and registers every HL7
 * standard extension of this jar when {@link ForgeCoreBootstrap#init()} runs. forge-core's own
 * {@code ForgeCoreBootstrapTest} checks the other side: without this jar none is registered.
 */
class HL7ExtensionsBootstrapTest {

    private static final String PACKAGE = "org.helex.forge.extension.hl7";

    /**
     * The extensions of {@code hl7.fhir.uv.extensions.r5} 5.2.0 that Forge models, as forge-core
     * registered them before they moved into this jar.
     */
    private static final int HL7_EXTENSIONS = 631;

    @BeforeEach
    void resetAndInit() {
        ForgeCoreBootstrap.reset();
        ForgeCoreBootstrap.init();
    }

    @Test
    void contributionIsDeclaredForServiceLoader() {
        assertThat(ServiceLoader.load(ForgeBootstrapContribution.class))
                .anySatisfy(c -> assertThat(c).isInstanceOf(HL7ExtensionsBootstrap.class));
    }

    @Test
    void registersEveryHl7Extension() {
        Map<String, Class<?>> hl7 = new HashMap<>();
        ForgeUrls.all().forEach((url, c) -> {
            if (c.getPackageName().equals(PACKAGE)) {
                hl7.put(url, c);
            }
        });
        assertThat(hl7).hasSize(HL7_EXTENSIONS);
        assertThat(new java.util.HashSet<>(hl7.values())).hasSize(HL7_EXTENSIONS);
    }

    @Test
    void everyModelInTheJarIsRegisteredUnderItsOwnUrl() throws Exception {
        List<Class<?>> models = models();
        assertThat(models).hasSize(HL7_EXTENSIONS);
        for (Class<?> model : models) {
            String url = model.getAnnotation(TypeForged.class).url();
            assertThat(ForgeUrls.getClass(url)).as(url).contains(model);
            assertThat(ForgeUrls.getUrl(model)).as(model.getName()).contains(url);
            assertThat(((ExtensionModel) model.getConstructor().newInstance()).getUrl())
                    .isEqualTo(url);
        }
    }

    @Test
    void coreRegistrationsAreUnchanged() {
        // No HL7 extension URL or class is also a core one, so the contribution running after
        // forge-core's own registrations (where the HL7 block used to run before the HelexEMR
        // extensions) changes no lookup in either direction.
        assertThat(ForgeUrls.getUrl(Patient.class)).contains("http://hl7.org/fhir/StructureDefinition/Patient");
        assertThat(ForgeUrls.getClass("http://hl7.org/fhir/StructureDefinition/Patient"))
                .contains(Patient.class);
        assertThat(ForgeUrls.getClass("https://helex.org/fhir/StructureDefinition/patient-type"))
                .map(Class::getPackageName)
                .contains("org.helex.forge.extension.helex");
    }

    @Test
    void anHl7ExtensionInAResourceResolvesToItsModel() {
        String url = "http://hl7.org/fhir/StructureDefinition/patient-religion";
        String json = "{\"resourceType\":\"Patient\",\"extension\":[{\"url\":\"" + url
                + "\",\"valueCodeableConcept\":{\"coding\":[{\"system\":"
                + "\"http://terminology.hl7.org/CodeSystem/v3-ReligiousAffiliation\",\"code\":\"1013\"}]}}]}";
        Extension religion =
                ForgeMapper.fromJson(json, Patient.class).getExtension(url).orElseThrow();

        assertThat(ForgeUrls.getClass(religion.getUrl())).contains(PatientReligionExtension.class);
    }

    /** Every top-level {@link TypeForged} extension model of this package, read from its class root. */
    private static List<Class<?>> models() throws Exception {
        File root = new File(HL7ExtensionsBootstrap.class
                .getProtectionDomain()
                .getCodeSource()
                .getLocation()
                .toURI());
        String path = PACKAGE.replace('.', '/');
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
        List<Class<?>> models = new ArrayList<>();
        for (String name : names) {
            if (!name.endsWith(".class") || name.contains("$")) {
                continue;
            }
            Class<?> c = Class.forName(PACKAGE + "." + name.substring(0, name.length() - ".class".length()));
            if (ExtensionModel.class.isAssignableFrom(c) && c.isAnnotationPresent(TypeForged.class)) {
                models.add(c);
            }
        }
        return models;
    }
}
