# Forge — IDE Setup

> **Audience:** Engineers setting up IntelliJ IDEA or VS Code to work on
> Forge productively. This walks through the one-time configuration, the
> recommended plugins/extensions, and the day-to-day workflow.
>
> Module moves: `forge-cda`, `forge-exchange` and the five registry X-Road modules (`forge-xroad-kirst`, `-rets`, `-tam`, `-rr`, `-ravimiregister`) → `forge-ee`; `forge-cda-xsl` → `forge-ee-xsl`. `forge-core` is country-neutral. Split out of `forge-core`: the datatypes, `util` and the validation annotations → `forge-model`; the HL7 standard extensions → `forge-hl7-extensions`; `ForgeValidator` → `org.helex.forge.validator`.

Both editors are equally supported. The repository ships with config files
for both; you should be productive in under five minutes on either.

---

## Prerequisites (both editors)

- **JDK 25** on your machine. You do **not** need to install Gradle — the
  wrapper (`./gradlew`) handles everything.
- **Git** and the repo cloned anywhere (the scripts resolve their own
  location).
- **Network access to Maven Central.** Every dependency resolves from it;
  no package token, credentials or other checkout is needed to build.

---

## IntelliJ IDEA

### First-time setup

1. **Open the project.** *File → Open…* and select the repository root
   (wherever you cloned it). IntelliJ will detect the Gradle build
   automatically. Accept the "Trust project" prompt.
2. **Configure the JDK.** *File → Project Structure → Project* → set
   **SDK** to a JDK 25 install. IntelliJ can download one for you via the
   "Add SDK → Download JDK…" dialog if you don't have one.
3. **Install required plugins** (via *Settings → Plugins*):
   - **Lombok** — required. Without it the IDE won't resolve the
     `@Getter` / `@Setter` on Forge datatypes and every reference will
     appear as a compile error.
   - **Gradle** — bundled. Ensure it's enabled.
4. **Enable annotation processing.** *Settings → Build, Execution,
   Deployment → Compiler → Annotation Processors* → check **Enable
   annotation processing**. This is required for Lombok to generate
   bytecode on IDE builds (`Build → Build Project`).
5. **Wait for the Gradle import to finish.** The gutter will show a
   spinning indicator in `build.gradle.kts` while dependencies are
   downloaded and the project is indexed.

### Run configurations

The repository ships three shared run configurations under
[`.idea/runConfigurations/`](../.idea/runConfigurations/). They appear in the
run-config dropdown in the top-right of the IDE:

| Name | What it does |
|---|---|
| **forge: build** | Runs `./gradlew build`. Use this as the default "compile & test everything" action. |
| **forge: verify.sh** | Runs `./scripts/verify.sh --apply-formatting` in an embedded terminal — the full pre-PR pipeline. |
| **forge-gen (R5 bundle)** | Runs `:forge-gen:run` with `--input .scratch/fhir-r5-definitions.json.zip --version R5 --output forge-core/src/main/java`. Assumes the bundle exists (download it first with `./scripts/fetch-fhir-spec.sh --version R5`). Note that it writes straight into `forge-core`'s sources; to regenerate the `@Generated` resources follow `docs/architecture.md` § 6.3 (generate into a scratch directory, then replace only the `@Generated` classes). |

### Day-to-day workflow

- **Run a single test:** open the test file, click the green arrow in the
  gutter next to the `@Test` method. Results appear in the Run tool window.
- **Run all tests in a module:** right-click the module node in the
  *Gradle* tool window → *Tasks → verification → test*.
- **Reformat on save:** *Settings → Tools → Actions on Save* → check
  **Reformat code** and **Optimize imports**. The formatter is the shared
  *Project* code style in `.idea/codeStyles/` (4-space indent, 120
  columns, no wildcard imports), which approximates palantir-java-format;
  Spotless (`./gradlew spotlessApply`) is the authoritative formatter and
  will rewrite anything that disagrees.
- **Reformat to match CI:** run the *forge: verify.sh* configuration. It
  invokes `spotlessApply` first, then the full pipeline. After it runs,
  IntelliJ's in-memory copies will be out of date — the *Reload files
  from disk* prompt will appear; accept it.
- **Debug `forge-gen`:** click the bug icon next to *forge-gen (R5
  bundle)* in the run-config dropdown. Set breakpoints in
  `ForgeGenerator.java` or any class it calls.

### Tips

- *Gradle tool window → forge → Tasks → forge.*: lists every Gradle task
  including `spotlessApply`, `publishToMavenLocal`, `:forge-gen:run`.
  Double-click to run.
- *Project tool window → forge* → right-click a file → *Open In → Terminal*
  opens a terminal anchored in that directory. Handy for running ad-hoc
  `./gradlew` commands.
- IntelliJ's *Structure* tool window (⌘7 / Alt+7) shows all methods and
  inner classes of the current file. Useful when navigating generated
  resources like `Patient.R4` / `Patient.R5`.
- If you ever see "red code" in a Lombok-annotated file, the annotation
  processor is off or the Lombok plugin is missing. Re-check the setup
  step above.

---

## VS Code

### First-time setup

1. **Open the project.** *File → Open Folder…* and select the repository
   root.
2. **Install recommended extensions.** VS Code will show a prompt because
   the repo ships [`.vscode/extensions.json`](../.vscode/extensions.json).
   Click **Install All**. The key ones:
   - `vscjava.vscode-java-pack` — Extension Pack for Java (Red Hat's Java
     language server, Maven & Gradle support, debugger, test runner).
   - `vscjava.vscode-lombok` — Lombok annotation support. Required.
   - `vscjava.vscode-gradle` — Gradle task view in the activity bar.
   - `richardwillis.vscode-spotless-gradle` — runs `spotlessApply` on
     save (optional but useful).

   The file also lists `redhat.java`, `vscjava.vscode-java-debug`,
   `vscjava.vscode-java-test`, `vscjava.vscode-java-dependency`,
   `redhat.vscode-yaml` and `editorconfig.editorconfig`.
3. **Configure the JDK.** VS Code will prompt to select a Java runtime on
   first open. Point it at a JDK 25 install. Alternatively set
   `java.jdt.ls.java.home` or `JAVA_HOME` environment variable.
4. **Wait for the Java language server to import the project.** Progress
   appears in the status bar ("Importing Gradle project…"). First import
   downloads dependencies and takes a minute or two.

### Tasks and launch configurations

The repo ships [`.vscode/tasks.json`](../.vscode/tasks.json) and
[`.vscode/launch.json`](../.vscode/launch.json). Open the command palette
(⇧⌘P / Ctrl+Shift+P) and use:

| Command | Effect |
|---|---|
| *Tasks: Run Task → forge: build* | `./gradlew build` |
| *Tasks: Run Task → forge: test* | `./gradlew test` |
| *Tasks: Run Task → forge: spotlessApply* | `./gradlew spotlessApply` |
| *Tasks: Run Task → forge: spotlessCheck* | `./gradlew spotlessCheck` |
| *Tasks: Run Task → forge: publishToMavenLocal* | `./gradlew publishToMavenLocal` |
| *Tasks: Run Task → forge: verify.sh* | Full pre-PR pipeline. |
| *Tasks: Run Task → forge: verify.sh (with format)* | Same as above, with `spotlessApply` first. |
| *Tasks: Run Task → forge: fetch-fhir-spec.sh (R5)* | Download the R5 definitions bundle. |

**Launch configurations** (*Run → Start Debugging* with the launch menu):

- **forge-gen (local R5 bundle)** — runs `ForgeGenerator.main()` against
  `.scratch/fhir-r5-definitions.json.zip`, writing into
  `forge-core/src/main/java` (same caveat as the IntelliJ configuration).
  Use breakpoints to step into the generator as you develop it.
- **forge-gen (help)** — runs with `--help`. Handy for verifying CLI
  wiring after changes.

### Day-to-day workflow

- **Run a single test:** open a test file, click the ▶️ gutter icon next to
  the `@Test` method. Results appear in the *Test Explorer* panel.
- **Run all tests:** command palette → *Test: Run All Tests*.
- **Format on save:** already enabled in
  [`.vscode/settings.json`](../.vscode/settings.json). The Spotless
  extension will run `spotlessApply` for the current file when you save.
  You can disable it if you prefer to format in batches via
  `./gradlew spotlessApply`.
- **Debug `forge-gen`:** open the *Run and Debug* view (⇧⌘D), pick
  *forge-gen (local R5 bundle)* from the dropdown, press F5. Breakpoints
  work in any class on the `:forge-gen` classpath including `forge-core`.
- **Jump to a Gradle task:** in the *Gradle* activity bar icon, navigate
  *forge → Tasks → verification → test* and click the ▶️ icon.

### Tips

- The Lombok extension runs its own Java language server integration; you
  should see `@Getter`/`@Setter`-generated methods in hover tooltips and
  autocomplete. If you don't, reload the window (command palette →
  *Developer: Reload Window*) and wait for the Java server to finish
  reindexing.
- The *Java: Open Source Code Actions* command (⌥⏎ / Alt+Enter) is the
  VS Code equivalent of IntelliJ's intention actions — use it to
  add imports, generate missing methods, or refactor names.
- If a spotless-on-save run fails, check the *Output* panel (*Spotless
  Gradle* channel) for the error — it's usually a trailing whitespace in
  a file that isn't under the spotless `target()` pattern.

---

## Troubleshooting

**"Red code" in Lombok-annotated classes (both IDEs).**
Lombok plugin/extension isn't installed or annotation processing is off.
Re-check the setup steps above.

**Gradle tasks show up but fail with a JDK version error.**
Your `JAVA_HOME` or Gradle JVM is not JDK 25. In IntelliJ: *Settings →
Build Tools → Gradle → Gradle JVM*. In VS Code: set the
`java.configuration.runtimes` entry in [`.vscode/settings.json`](../.vscode/settings.json)
or your user settings.

**Tests pass locally but fail in CI.**
Usually spotless. Run `./scripts/verify.sh` locally — it runs the same
`spotlessCheck` and `build` CI runs, plus a local publish and a
`forge-gen --help` smoke run.

**IntelliJ's "Reformat Code" action produces a diff spotless rejects.**
Expected: IntelliJ's default formatter is not palantir-java-format. The
canonical formatter is `./gradlew spotlessApply`. Run it before committing
to guarantee a clean diff.
