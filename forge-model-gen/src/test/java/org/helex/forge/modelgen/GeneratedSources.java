package org.helex.forge.modelgen;

import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;

/**
 * Compiles generated sources and hands back a class loader over them.
 *
 * <p>Asserting on generated text proves what was written; it does not prove the file compiles, and
 * it cannot prove anything about the XML a Jackson mapper will actually produce from it. For a wire
 * record both of those are the point — element order is only observable in the serialised document
 * — so the wire tests compile what they generate and serialise an instance of it.
 */
final class GeneratedSources {

    private GeneratedSources() {}

    /** Compile every {@code .java} under {@code sourceRoot}; return a loader over the classes. */
    static ClassLoader compile(Path sourceRoot, Path classesDir) throws IOException {
        return compile(sourceRoot, classesDir, new String[0]);
    }

    /**
     * As {@link #compile(Path, Path)}, with extra {@code javac} options — {@code -Xdoclint} plus
     * {@code -Werror} is how the javadoc the emitter writes is held to compiling cleanly rather than
     * merely containing the right characters.
     */
    static ClassLoader compile(Path sourceRoot, Path classesDir, String... extraOptions) throws IOException {
        List<Path> sources;
        try (var walk = Files.walk(sourceRoot)) {
            sources = walk.filter(p -> p.toString().endsWith(".java")).sorted().toList();
        }
        if (sources.isEmpty()) {
            throw new IllegalStateException("nothing to compile under " + sourceRoot);
        }
        Files.createDirectories(classesDir);

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            throw new IllegalStateException("no system Java compiler: the test needs a JDK, not a JRE");
        }
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try (StandardJavaFileManager files = compiler.getStandardFileManager(diagnostics, Locale.ROOT, null)) {
            Iterable<? extends JavaFileObject> units = files.getJavaFileObjectsFromPaths(sources);
            List<String> options = new ArrayList<>(List.of(
                    "-classpath",
                    System.getProperty("java.class.path"),
                    "-d",
                    classesDir.toString(),
                    // Jackson binds a record through its canonical constructor; the repo compiles
                    // every module with -parameters, so compile the same way here.
                    "-parameters"));
            options.addAll(List.of(extraOptions));
            boolean ok = compiler.getTask(null, files, diagnostics, options, null, units)
                    .call();
            if (!ok) {
                List<String> messages = new ArrayList<>();
                diagnostics.getDiagnostics().forEach(d -> messages.add(d.toString()));
                throw new IllegalStateException("generated sources do not compile:\n" + String.join("\n", messages));
            }
        }
        return new URLClassLoader(new URL[] {classesDir.toUri().toURL()}, GeneratedSources.class.getClassLoader());
    }
}
