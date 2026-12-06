package org.helex.forge.corpus;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import org.helex.forge.registry.FhirVersion;

/**
 * The example resources HL7 publishes with a FHIR release, from the FHIR package cache: {@code
 * hl7.fhir.r4.examples#4.0.1} and {@code hl7.fhir.r5.examples#5.0.0}. The same two packages
 * flint's round-trip corpus converts, so the tables count the same resources.
 *
 * <p>Nothing is fetched. A package that is not in the cache is an error that names it; any FHIR
 * tool that resolves packages puts it there.
 */
final class Examples {

    private Examples() {}

    /** The cache: {@code ~/.fhir/packages}, or the folder {@code -Dforge.fhirPackages} names. */
    static Path cache() {
        String given = System.getProperty("forge.fhirPackages");
        return given != null && !given.isBlank()
                ? Path.of(given)
                : Path.of(System.getProperty("user.home"), ".fhir", "packages");
    }

    /** The full version of a release, as its packages are named. */
    static String full(FhirVersion release) {
        return switch (release) {
            case R4 -> "4.0.1";
            case R5 -> "5.0.0";
            case R6 -> "6.0.0-snapshot1";
        };
    }

    /** {@code hl7.fhir.r5.examples#5.0.0}. */
    static String examplesPackage(FhirVersion release) {
        return "hl7.fhir." + release.name().toLowerCase(Locale.ROOT) + ".examples#" + full(release);
    }

    /** {@code hl7.fhir.r5.core#5.0.0}: the release's StructureDefinitions. */
    static String corePackage(FhirVersion release) {
        return "hl7.fhir." + release.name().toLowerCase(Locale.ROOT) + ".core#" + full(release);
    }

    /** The {@code package} folder of a package in the cache. */
    static Path folder(String packageName) {
        Path folder = cache().resolve(packageName).resolve("package");
        if (!Files.isDirectory(folder)) {
            throw new IllegalStateException("The FHIR package " + packageName + " is not in " + cache()
                    + ". This task downloads nothing: fetch the package with a FHIR tool, or point"
                    + " -Dforge.fhirPackages at a cache that has it.");
        }
        return folder;
    }

    /** Every example file of a release, in the order of their names. */
    static List<Path> of(FhirVersion release) throws IOException {
        try (Stream<Path> files = Files.list(folder(examplesPackage(release)))) {
            return files.filter(file -> {
                        String name = file.getFileName().toString();
                        return name.endsWith(".json") && !name.equals("package.json") && !name.startsWith(".");
                    })
                    .sorted()
                    .toList();
        }
    }
}
