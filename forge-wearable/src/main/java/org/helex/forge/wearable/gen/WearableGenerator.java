package org.helex.forge.wearable.gen;

import java.nio.file.Path;
import java.nio.file.Paths;
import org.helex.forge.modelgen.GenerationException;
import org.helex.forge.modelgen.LogicalModelEmitter;
import org.helex.forge.modelgen.LogicalModelSpec;
import org.helex.forge.modelgen.ModelStyle;
import org.helex.forge.modelgen.TypeNaming;

/**
 * Generates Lombok POJOs from the wearable IG's logical {@code StructureDefinition} JSONs.
 *
 * <p>The emitter itself lives in {@code forge-model-gen} — {@link LogicalModelEmitter} — and is
 * shared with any other module that authors logical models. This class is the wearable
 * configuration of it: the generator marker, the base package, and the URL convention
 * {@code https://helex.org/fhir/StructureDefinition/{vendor}/{Name}}, whose first capture group is
 * the vendor sub-package and whose second is the class name.
 *
 * <p>Everything else — walking the input, preferring the differential over the snapshot, nesting a
 * {@code BackboneElement} element as a static class, collapsing an unknown parent to
 * {@code Element}, preserving hand-written files — is the shared emitter's and is unchanged by the
 * move. {@code WearableOutputByteIdentityTest} holds that claim up.
 *
 * <p>Usage:
 *
 * <pre>
 * ./gradlew :forge-wearable:generateModels -PwearableInput=$HOME/source/fhir/apple/output
 * </pre>
 */
public final class WearableGenerator {

    private static final String GENERATOR_NAME = "forge-wearable-gen";
    private static final String BASE_PACKAGE = "org.helex.forge.wearable";

    /** SD URL → vendor + class name. An SD that does not match this is not ours. */
    private static final String URL_PATTERN = "^https://helex\\.org/fhir/StructureDefinition/([a-z][a-z0-9_-]*)/(.+)$";

    private WearableGenerator() {}

    /** The wearable configuration of the shared logical-model emitter. */
    public static LogicalModelSpec spec(Path input, Path output) {
        return LogicalModelSpec.builder()
                .generatorName(GENERATOR_NAME)
                .basePackage(BASE_PACKAGE)
                .urlPattern(URL_PATTERN)
                .typeNaming(TypeNaming.fromGroups(1, 2))
                .style(ModelStyle.LOMBOK_POJO)
                .inputDir(input)
                .outputDir(output)
                .build();
    }

    public static void main(String[] args) throws Exception {
        Path input = null;
        Path output = null;
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--input" -> input = Paths.get(args[++i]);
                case "--output" -> output = Paths.get(args[++i]);
                case "-h", "--help" -> {
                    printUsage();
                    return;
                }
                default -> {
                    System.err.println("unknown argument: " + args[i]);
                    printUsage();
                    System.exit(2);
                }
            }
        }
        if (input == null || output == null) {
            printUsage();
            System.exit(2);
        }
        try {
            new LogicalModelEmitter(spec(input, output)).run();
        } catch (GenerationException e) {
            System.err.println("error: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void printUsage() {
        System.err.println("""
                Usage: WearableGenerator --input <dir> --output <dir>
                  --input   Directory containing StructureDefinition-*.json files
                            (typically the wearable IG's output/ directory).
                  --output  Java sources root (typically forge-wearable/src/main/java).
                """);
    }
}
