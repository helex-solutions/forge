plugins {
    id("com.diffplug.spotless") version "8.12.0"
    // Gives the root project the `javaToolchains` service without applying the
    // `java` plugin to it. `aggregateJavadoc` below needs to pick the JDK 25
    // javadoc tool explicitly: the root project has no toolchain of its own, so
    // without this the task would silently run whichever javadoc the Gradle
    // daemon happens to be started with.
    id("jvm-toolchains")
}

/**
 * Reads an environment variable, treating a blank value as absent.
 *
 * GitHub Actions materialises an unavailable secret as an EMPTY STRING, not as
 * an unset variable: `env: FOO: ${'$'}{{ secrets.MISSING }}` yields
 * `System.getenv("FOO") == ""`. A plain `getenv(a) ?: getenv(b)` chain
 * therefore never falls through — it authenticates with an empty password and
 * the publish dies on an opaque `401 Unauthorized` from GitHub Packages.
 */
fun envOrNull(name: String): String? = System.getenv(name)?.takeIf { it.isNotBlank() }

/**
 * A Maven Central release build (`-Pcentral=true`): every module also gets a javadoc jar, every
 * artifact is signed, and the publications go to a local staging directory that `centralBundle`
 * zips for the Central Portal. An ordinary build and the GitHub Packages publish are unchanged.
 */
val centralRelease = providers.gradleProperty("central").orNull == "true"

allprojects {
    group = "org.helex.forge"
    // version is inherited from gradle.properties — see the `version=` line
    // there. Override with `-Pversion=<x>` on the CLI.

    repositories {
        // Opt-in only (-PuseMavenLocal=true): ~/.m2 is unverified local state, and as the first
        // repository it would silently shadow Maven Central for every coordinate. Even when enabled
        // it serves only Forge's own snapshots (`./gradlew publishToMavenLocal`).
        if (providers.gradleProperty("useMavenLocal").orNull == "true") {
            mavenLocal {
                content { includeGroup("org.helex.forge") }
            }
        }
        // Everything Forge depends on is on Maven Central.
        mavenCentral()
    }
}

spotless {
    java {
        target("forge-*/src/**/*.java")
        // MUST equal `palantir-java-format` in gradle/libs.versions.toml: the byte-identity
        // tests format regenerated sources in-process with the catalog's version and compare
        // them with the committed files this step formatted. Moving it reformats the tree
        // (`./gradlew spotlessApply`, committed on its own). 2.71.0 was the first release
        // that runs on JDK 25 (javac's Log$DeferredDiagnosticHandler.getDiagnostics() went
        // from Queue to List); 2.103.0 also drops the Jackson 2.19 / Guava 33.4 it brought.
        palantirJavaFormat("2.103.0")
        // No removeUnusedImports(): the palantir step already drops unused imports and orders the
        // rest, and that step's default engine, google-java-format (2.0.0, the latest), pins
        // Guava 33.6.0, which has a HIGH advisory (GHSA-xxph-c9ww-hj94) the CVE gate fails on.
        trimTrailingWhitespace()
        endWithNewline()
    }
    kotlinGradle {
        target("**/*.gradle.kts")
        // A plain string, so Dependabot does not see it: bump by hand.
        ktlint("1.8.0")
    }
}

subprojects {
    // Only apply Java conventions to projects that have a build file of their own
    if (file("$projectDir/build.gradle.kts").exists()) {
        apply(plugin = "java-library")
        apply(plugin = "maven-publish")

        extensions.configure<JavaPluginExtension> {
            toolchain {
                languageVersion.set(JavaLanguageVersion.of(25))
            }
            withSourcesJar()
            // No withJavadocJar(). Measured 2026-09-04 at 0.22.0: the javadoc jar is
            // 4-8 MB per module against a 10-40 KB jar (forge-core 7.79 MB vs 1.20 MB;
            // the smallest 10 KB), so across ten modules and 23 versions it
            // was ~1.4 GB of metered GitHub Packages storage — against an org-wide
            // allowance of 2 GB shared with other repositories. Nothing consumed it:
            // javadoc reached a consumer only as a jar attached to a coordinate, and
            // there was no browsable HTML anywhere. Sources stay — they are 10-640 KB
            // and IDEs actually use them. Browsable API docs belong on a site: see
            // the `aggregateJavadoc` / `javadocIndex` tasks below.
            //
            // Maven Central is the exception: it requires a javadoc jar, and its storage is
            // not metered. A Central build (-Pcentral=true) adds one; GitHub Packages never
            // receives it.
            if (centralRelease) {
                withJavadocJar()
            }
        }

        val libs =
            rootProject.extensions
                .getByType<VersionCatalogsExtension>()
                .named("libs")

        dependencies {
            "compileOnly"(libs.findLibrary("lombok").get())
            "annotationProcessor"(libs.findLibrary("lombok").get())
            "testCompileOnly"(libs.findLibrary("lombok").get())
            "testAnnotationProcessor"(libs.findLibrary("lombok").get())

            // The BOM is what supplies junit-platform-launcher's version. Without it the
            // launcher resolves to a blank version and every `test` task dies at dependency
            // resolution with "Could not find org.junit.platform:junit-platform-launcher:".
            "testImplementation"(platform(libs.findLibrary("junit-bom").get()))
            "testImplementation"(libs.findLibrary("junit-jupiter").get())
            "testImplementation"(libs.findLibrary("assertj-core").get())
            "testRuntimeOnly"("org.junit.platform:junit-platform-launcher")
        }

        tasks.withType<Test> {
            useJUnitPlatform()
        }

        // Every jar (main and sources) carries the licence and the third-party notices: the HL7
        // schema licence asks binary redistributions to reproduce its notice (see NOTICE).
        tasks.withType<Jar> {
            metaInf {
                from(rootProject.file("LICENSE"))
                from(rootProject.file("NOTICE"))
            }
        }

        tasks.withType<JavaCompile> {
            options.encoding = "UTF-8"
            options.compilerArgs.add("-parameters")
        }

        tasks.withType<Javadoc> {
            (options as StandardJavadocDocletOptions).addStringOption("Xdoclint:none", "-quiet")
        }

        extensions.configure<PublishingExtension> {
            publications {
                create<MavenPublication>("maven") {
                    from(components["java"])
                    pom {
                        name.set(project.name)
                        description.set("Forge — HelexEMR FHIR model library (${project.name})")
                        url.set("https://github.com/helex-solutions/forge")
                        licenses {
                            license {
                                name.set("Apache-2.0")
                                url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                            }
                        }
                        developers {
                            developer {
                                name.set("Helex Solutions")
                                organization.set("Helex Solutions")
                                organizationUrl.set("https://github.com/helex-solutions")
                            }
                        }
                        scm {
                            url.set("https://github.com/helex-solutions/forge")
                            connection.set("scm:git:https://github.com/helex-solutions/forge.git")
                        }
                    }
                }
            }
            repositories {
                // Maven Central takes a release as one uploaded bundle, not as a Maven deploy:
                // a Central build publishes every module into this directory, and the root
                // `centralBundle` task zips it for the Central Portal upload.
                if (centralRelease) {
                    maven {
                        name = "CentralStaging"
                        url = uri(rootProject.layout.buildDirectory.dir("central-staging"))
                    }
                }
                maven {
                    name = "GitHubPackages"
                    url = uri("https://maven.pkg.github.com/helex-solutions/forge")
                    credentials {
                        username = envOrNull("GITHUB_ACTOR")
                            ?: providers.gradleProperty("gpr.user").orNull
                        password = envOrNull("GITHUB_TOKEN")
                            ?: providers.gradleProperty("gpr.key").orNull
                    }
                }
            }
        }

        // Javadoc runs no annotation processors, so it cannot read Lombok's `onMethod_` (the
        // generated resources use it on hundreds of fields) and fails with `cannot find symbol`.
        // Both javadoc runs therefore document delomboked sources: a Central build's per-module
        // `javadoc`, and `aggregateJavadoc` at the root, which reads every module's `delombok`
        // output. That also puts the generated getters and setters into the javadoc.
        val hasJavaSources = fileTree("src/main/java") { include("**/*.java") }.any()
        if (hasJavaSources) {
            val delombokTool = configurations.create("delombokTool")
            dependencies.add(delombokTool.name, libs.findLibrary("lombok").get())
            val mainSources = extensions.getByType<SourceSetContainer>().getByName("main")
            val delombokDir = layout.buildDirectory.dir("delombok")
            val toolchains = extensions.getByType<JavaToolchainService>()
            val delombok =
                tasks.register<JavaExec>("delombok") {
                    javaLauncher.set(
                        toolchains.launcherFor {
                            languageVersion.set(JavaLanguageVersion.of(25))
                        },
                    )
                    classpath = delombokTool
                    mainClass.set("lombok.launch.Main")
                    inputs.files(mainSources.java.srcDirs)
                    outputs.dir(delombokDir)
                    doFirst { delete(delombokDir) }
                    argumentProviders.add(
                        CommandLineArgumentProvider {
                            listOf("delombok") +
                                mainSources.java.srcDirs
                                    .filter { it.exists() }
                                    .map { it.absolutePath } +
                                listOf(
                                    "-d",
                                    delombokDir.get().asFile.absolutePath,
                                    "--classpath=" + mainSources.compileClasspath.asPath,
                                )
                        },
                    )
                }
            if (centralRelease) {
                tasks.named<Javadoc>("javadoc") {
                    dependsOn(delombok)
                    setSource(delombokDir)
                }
            }
        }

        // Central rejects an unsigned file. The key never touches disk: CI passes the
        // ASCII-armoured private key and its passphrase as environment variables.
        if (centralRelease) {
            apply(plugin = "signing")
            extensions.configure<SigningExtension> {
                val key =
                    envOrNull("SIGNING_KEY")
                        ?: error("-Pcentral=true needs SIGNING_KEY (an ASCII-armoured private key)")
                useInMemoryPgpKeys(key, envOrNull("SIGNING_PASSWORD"))
                sign(extensions.getByType<PublishingExtension>().publications["maven"])
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Maven Central bundle
// ---------------------------------------------------------------------------
// `./gradlew -Pcentral=true centralBundle` -> build/central-bundle.zip: every module's jars, POM,
// Gradle module file, signatures and checksums in the Maven layout, which is what the Central
// Portal's upload API takes. maven-metadata files are left out: Central builds its own.
if (centralRelease) {
    val staging = layout.buildDirectory.dir("central-staging")
    val cleanStaging =
        tasks.register<Delete>("cleanCentralStaging") {
            delete(staging)
        }
    subprojects {
        tasks.matching { it.name == "publishMavenPublicationToCentralStagingRepository" }.configureEach {
            dependsOn(cleanStaging)
        }
    }
    tasks.register<Zip>("centralBundle") {
        group = "publishing"
        description = "Zips the signed Maven Central release of every module for the Central Portal."
        dependsOn(
            subprojects.mapNotNull { p ->
                if (p
                        .file(
                            "build.gradle.kts",
                        ).exists()
                ) {
                    "${p.path}:publishMavenPublicationToCentralStagingRepository"
                } else {
                    null
                }
            },
        )
        from(staging)
        exclude("**/maven-metadata*")
        destinationDirectory.set(layout.buildDirectory)
        archiveFileName.set("central-bundle.zip")
    }
}

// ---------------------------------------------------------------------------
// Aggregate Javadoc
// ---------------------------------------------------------------------------
// `./gradlew aggregateJavadoc` -> build/docs/javadoc, one tree over every
// published module.
//
// This is the "browsable API docs belong on a site" half of the change that
// stopped publishing per-module javadoc jars: the jars were ~1.4 GB of
// metered Packages storage that nothing consumed. The site that consumes this
// tree is docs.helex.org/forge, whose deploy stages it into the mdbook
// project's `public/javadoc/`.
//
// ONE task over the union of the source sets, not ten per-module tasks stitched
// together with `-link`. It is the difference between `ForgeValidator`
// linking to `org.helex.forge.resource.Patient` and rendering it as bare text:
// cross-module references only resolve when the classes are documented in the
// same javadoc run. It also yields one index and one search box instead of ten.
//
// The tree is built from each module's `delombok` output, not from src/main/java.
// Javadoc runs no annotation processors, so it cannot parse Lombok's `onMethod_`
// (`@Getter(onMethod_ = @JsonProperty("fScore"))`, which the generated resources
// use) and fails with `cannot find symbol`. Delomboked sources have no Lombok
// left in them, and as a side effect the generated getters, setters and builders
// are documented too. The build is at zero javadoc warnings, so a new one is a
// mistake to fix rather than noise.
val javadocModules = subprojects.filter { file("${it.projectDir}/build.gradle.kts").exists() }

// Javadoc needs the modules' dependencies on its classpath, and it has to get
// them through a configuration the ROOT project owns. Reading each module's own
// `sourceSets["main"].compileClasspath` from here looks equivalent and is the
// obvious first attempt, but Gradle 9 refuses it at execution time —
// "Resolution of the configuration ':forge-core:compileClasspath' was
// attempted without an exclusive lock" — because a task in one project may not
// resolve another project's configuration.
//
// Lombok has to be named explicitly. The project dependencies below carry the
// api/implementation graph, but lombok is `compileOnly` in every module and so
// is absent from it — and without it javadoc dies on `package lombok does not
// exist` while parsing the annotations, an ordinary javac error that
// `-Xdoclint:none` does not suppress.
val aggregateJavadocClasspath by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
}

dependencies {
    javadocModules.forEach { aggregateJavadocClasspath(project(it.path)) }
    aggregateJavadocClasspath(libs.lombok)
}

// Package groups, shared by the Javadoc overview page and the Markdown index
// below so the two never drift apart. The patterns do not overlap:
// `org.helex.forge.gen*` does not match `org.helex.forge.wearable.gen`, which
// the wearable pattern claims — first match wins, in this order.
val packageGroups =
    listOf(
        // forge-model (datatype, validation), forge-core (resource, the extension base
        // classes and extension.helex, registry, validator) and forge-hl7-extensions (extension.hl7).
        "FHIR model" to
            listOf(
                "org.helex.forge.datatype*",
                "org.helex.forge.resource*",
                "org.helex.forge.extension*",
                "org.helex.forge.registry*",
                "org.helex.forge.validation*",
                "org.helex.forge.validator*",
            ),
        // jackson is forge-core's, util forge-model's.
        "Serialization and utilities" to listOf("org.helex.forge.jackson*", "org.helex.forge.util*"),
        "Wearables" to listOf("org.helex.forge.wearable*"),
        "Code generation" to listOf("org.helex.forge.gen*", "org.helex.forge.modelgen*"),
    )

tasks.register<Javadoc>("aggregateJavadoc") {
    group = "documentation"
    description = "Javadoc for every published module, as one cross-linked tree in build/docs/javadoc."

    // Each module's `delombok` output in place of its own sources. Safe to look
    // up here: the `subprojects { }` block above runs during THIS script's
    // evaluation, so every module with Java sources already has its `delombok`
    // task by the time this line executes. Its source dirs and classpath are
    // read later, at execution, so the modules' own build scripts still get to
    // contribute to them.
    val delombokTasks = javadocModules.mapNotNull { it.tasks.findByName("delombok") }
    dependsOn(delombokTasks)
    source(delombokTasks.map { it.outputs.files })
    classpath = aggregateJavadocClasspath
    setDestinationDir(
        layout.buildDirectory
            .dir("docs/javadoc")
            .get()
            .asFile,
    )

    javadocTool.set(
        javaToolchains.javadocToolFor {
            languageVersion.set(JavaLanguageVersion.of(25))
        },
    )

    (options as StandardJavadocDocletOptions).apply {
        encoding = "UTF-8"
        charSet = "UTF-8"
        docEncoding = "UTF-8"
        docTitle = "Forge ${project.version}"
        windowTitle = "Forge ${project.version}"

        // Same as the per-module tasks: Forge documents intent, not every
        // parameter, and doclint would fail the build over missing @param tags
        // on 1200+ generated model classes.
        addStringOption("Xdoclint:none", "-quiet")

        // 45 packages in one flat list is a wall. Group them the way the modules
        // are split, so the overview page reads as a table of contents.
        packageGroups.forEach { (heading, patterns) -> group(heading, *patterns.toTypedArray()) }
    }

    // JDK javadoc drops three third-party licence notices into legal/ as
    // MARKDOWN. Nothing in the generated HTML links to them — they are there for
    // compliance — but any site generator pointed at this tree reads them as
    // pages: on the mdbook site they surfaced as six orphan routes and three
    // search hits. Rename them so the tree is publishable as it stands; the
    // licence text still ships, under an extension nothing tries to render.
    doLast {
        destinationDir
            ?.resolve("legal")
            ?.listFiles()
            ?.filter { it.extension == "md" }
            ?.forEach { it.renameTo(it.resolveSibling("${it.nameWithoutExtension}.txt")) }
    }

    // No `links(...)` to the JDK API on purpose. It would make java.lang and
    // java.util types clickable, but javadoc fetches the remote `element-list`
    // on every run — a network round trip inside a docs deploy, and a warning
    // storm when it is unreachable. Add it if the deploy proves to be online
    // anyway.
}

// ---------------------------------------------------------------------------
// Javadoc -> Markdown package index
// ---------------------------------------------------------------------------
// `./gradlew javadocIndex` -> api/, one Markdown page per package, each listing
// that package's types with their summary sentence and linking into the real
// Javadoc.
//
// This is a BRIDGE, not a replacement. The Javadoc tree is published verbatim
// at /forge/javadoc/ and stays the reference — it carries the inherited
// members, the type hierarchies, the use pages and the constant values, none of
// which Markdown would have without reimplementing a doclet. What it does not
// have is a place in the docs site's own search: to a reader on docs.helex.org
// those 1275 classes are invisible, because the site indexes its own 11 pages
// and nothing inside a copied asset tree.
//
// 45 pages is the whole cost of fixing that. Searching "ForgeValidator" on
// the site now lands on the package page, one click from the Javadoc. A page
// per CLASS would be ~1300 — the scale at which the EMR site needs an 8 GB heap
// to build and ships a 29 MB search index — for a reference that already
// exists, rendered better, next door.
//
// The source is the Javadoc's own package-summary.html. Parsing generated HTML
// with regexes is normally a poor idea; here the generator is javac's doclet,
// the markup is stable for a given JDK, and the alternative is a second pass
// over 1275 source files that would disagree with the Javadoc the moment it did.
val javadocIndexDir = layout.projectDirectory.dir("api")

fun stripHtml(s: String) =
    s
        .replace(Regex("<[^>]+>"), "")
        .replace("&nbsp;", " ")
        .replace("&lt;", "<")
        .replace("&gt;", ">")
        .replace("&quot;", "\"")
        .replace("&#39;", "'")
        .replace("&amp;", "&")
        .replace(Regex("\\s+"), " ")
        .trim()

// A cell in a Markdown table cannot carry a bare pipe.
fun mdCell(s: String) = stripHtml(s).replace("|", "\\|")

// Links into the Javadoc are RELATIVE and carry an explicit target.
//
// Relative, because this site is served at / by `dev` and at /forge/ in
// deployment: `../javadoc/x` resolves under both, where an absolute path would
// have to know the base. `target`, because the Javadoc is a copied asset with
// no VitePress route — without it the theme hands the click to its SPA router,
// which has no route to find and answers with the 404 page.
fun javadocLink(
    href: String,
    text: String,
) = """<a href="../javadoc/$href" target="_self">$text</a>"""

// `Regex.escape` wraps the pattern in \Q…\E, so the `*` inside it is already
// literal and carries no backslash — matching on "\\*" here finds nothing and
// every package silently falls through to "Other".
// Page file name for a package. NOT the package name: `mdbook serve` resolves an
// extensionless URL by checking `path.extname()` first, and for
// "/api/org.helex.forge.jackson" that reports ".jackson" — so it looks for a file of
// that exact name, never tries the .html, and answers 404. Measured; the page
// builds fine and is unreachable. Dropping the common prefix and the dots also
// makes the URL readable: /api/xroad-tam-tto16.
fun pageSlug(pkg: String) = pkg.removePrefix("org.helex.forge.").replace('.', '-')

fun globToRegex(p: String) = Regex("^" + Regex.escape(p).replace("*", """\E.*\Q""") + "$")

tasks.register("javadocIndex") {
    group = "documentation"
    description = "Markdown package index over the aggregate Javadoc, so class names reach the docs site's search."

    // Referred to by name and by path rather than through a typed TaskProvider:
    // capturing `tasks.named<Javadoc>(...)` in the action crashes the Kotlin DSL
    // code generator. The directory is the one aggregateJavadoc writes.
    dependsOn("aggregateJavadoc")
    val javadocOutput = layout.buildDirectory.dir("docs/javadoc")
    val groups = packageGroups
    inputs.dir(javadocOutput)
    outputs.dir(javadocIndexDir)

    doLast {
        val src = javadocOutput.get().asFile
        val out = javadocIndexDir.asFile
        out.deleteRecursively()
        out.mkdirs()

        val rowRe = Regex("""<a href="([^"]+)"[^>]*title="([^"]*)"[^>]*>([^<]*)</a>""")
        val blockRe = Regex("""<div class="block">(.*?)</div>""", RegexOption.DOT_MATCHES_ALL)
        val descRe =
            Regex(
                """<section class="package-description"[^>]*>\s*<div class="block">(.*?)</div>""",
                RegexOption.DOT_MATCHES_ALL,
            )

        // name to (description, type count), collected while the pages are written
        val summaries = linkedMapOf<String, Pair<String, Int>>()
        var typeTotal = 0

        src.walkTopDown().filter { it.name == "package-summary.html" }.sortedBy { it.path }.forEach { file ->
            val html = file.readText()
            val rel =
                file.parentFile
                    .relativeTo(src)
                    .path
                    .replace(File.separatorChar, '/')
            val name = rel.replace('/', '.')
            val description =
                descRe
                    .find(html)
                    ?.groupValues
                    ?.get(1)
                    ?.let { stripHtml(it) }
                    .orEmpty()

            val body = StringBuilder()
            body.append("# ").append(name).append("\n\n")
            if (description.isNotBlank()) body.append(description).append("\n\n")
            body.append(javadocLink("$rel/package-summary.html", "Full Javadoc for this package")).append(" ↗\n\n")

            // Each row of the class table opens with a col-first cell, so
            // splitting on it keeps every regex anchored inside one row.
            val rows = html.substringAfter("""id="class-summary"""", "").split("""<div class="col-first""").drop(1)
            val types =
                rows
                    .mapNotNull { row ->
                        val m = rowRe.find(row) ?: return@mapNotNull null
                        val (href, title, label) = m.destructured
                        // title reads "class in org.helex.forge.jackson", "interface in …",
                        // "enum class in …", "record class in …", "annotation interface in …".
                        val kind = title.substringBefore(" in ").ifBlank { "class" }
                        val summary =
                            blockRe
                                .find(row)
                                ?.groupValues
                                ?.get(1)
                                ?.let { mdCell(it) }
                                .orEmpty()
                        Triple(
                            stripHtml(label),
                            kind,
                            "| ${javadocLink("$rel/$href", stripHtml(label))} | $kind | $summary |",
                        )
                    }.sortedBy { it.first }

            if (types.isEmpty()) {
                body.append("_No documented types._\n")
            } else {
                body.append("| Type | Kind | Summary |\n|---|---|---|\n")
                types.forEach { body.append(it.third).append("\n") }
            }
            File(out, "${pageSlug(name)}.md").writeText(body.toString())
            summaries[name] = description to types.size
            typeTotal += types.size
        }

        val compiled = groups.map { (h, ps) -> h to ps.map(::globToRegex) }
        val readme = StringBuilder()
        readme.append("# API reference\n\n")
        readme.append(
            "Every package in Forge, with the types it publishes. These pages exist so class names are " +
                "findable from this site's search; each links through to the " +
                javadocLink("index.html", "full Javadoc") + ", which stays the reference.\n\n",
        )
        (groups.map { it.first } + "Other").forEach { heading ->
            val ps =
                summaries.filter { (pkg, _) ->
                    (compiled.firstOrNull { (_, res) -> res.any { it.matches(pkg) } }?.first ?: "Other") == heading
                }
            if (ps.isEmpty()) return@forEach
            readme.append("## ").append(heading).append("\n\n| Package | Types | Summary |\n|---|---|---|\n")
            ps.forEach { (pkg, v) ->
                readme.append("| [$pkg](${pageSlug(pkg)}.md) | ${v.second} | ${v.first.replace("|", "\\|")} |\n")
            }
            readme.append("\n")
        }
        File(out, "README.md").writeText(readme.toString())

        logger.lifecycle("javadocIndex: ${summaries.size} packages, $typeTotal types -> ${out.relativeTo(rootDir)}")
    }
}
