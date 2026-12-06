# forge-model-gen

The emitter that turns FHIR **logical models** (`StructureDefinition` with `kind = logical`) into
Java types. Build-time only — no published model jar depends on it at run time.

```
LogicalModelSpec  →  LogicalModelEmitter  →  PojoWriter | WireRecordWriter
```

## Why not forge-gen

`forge-gen` emits resources and only resources: every complex type in Forge is hand-written, and
`ForgeGenerator` skips a non-resource SD as a documented invariant. Logical models are a different
contract, so they get a different emitter rather than a relaxation of that one. (`forge-gen` does
carry an unused `SdDocument.isLogical()`; nothing calls it.)

## Carriers

| Style | Output | Used by |
|---|---|---|
| `LOMBOK_POJO` | `@Getter @Setter @Accessors(chain = true)` class extending `Element`, or the spec's `fallbackSuperclass` | `forge-wearable`; `forge-ee` (the exchange and message models, over `ExchangeResource`, via `forge-ig-gen`; formerly `forge-exchange`) |
| `WIRE_RECORD` | Java `record` with `@JacksonXmlRootElement` / `@JacksonXmlProperty` / `@JsonPropertyOrder` | X-Road wire models (the KIRST and rets records in `forge-ee`, formerly `forge-xroad-kirst` / `forge-xroad-rets`, via `forge-ig-gen`) |

`LOMBOK_POJO` is `forge-wearable`'s original emitter, moved here unchanged. Its committed output is
the regression test: `WearableOutputByteIdentityTest` (in `forge-wearable`) reconstructs the input SDs from the 116
committed classes, regenerates, and fails on any byte of difference.

## Documentation

The prose an IG author writes is carried into the generated Java: `StructureDefinition.title` and
`.description` document the type, `ElementDefinition.short` and `.definition` document each field.
`definition` becomes a second paragraph, and is dropped when it repeats `short` — the commonest
shape in a hand-written IG.

FHIR markdown and javadoc are not the same language, and the gap is where a generator breaks the
build or silently eats a word. `JavadocText` closes it: `<`, `>` and `&` are escaped, a `*/` in the
prose is rewritten so it cannot close the comment, a word-initial `@` is wrapped in `{@literal @}`
so it is not read as a block tag, and a single-backtick span becomes `{@code …}` where that is safe
(a span containing a brace would close the inline tag, so it stays prose). `JavadocTextTest` covers
each of those, and `WireRecordRoundTripTest` generates a model whose prose carries all of them at
once and compiles it under `-Xdoclint:all,-missing -Werror`: with the escaping removed, the `*/`
closes the comment and javac stops seeing Java.

An SD that carries no prose produces **no comment at all**, which is what keeps `forge-wearable`'s
105 generated models byte-identical.

A wire record documents its components as `@param` tags in schema order, so the sequence the
registry enforces is stated twice in the file — once as the component list, once as the tag list.

## Nesting

The element list is walked as a tree, to any depth. `Msg.response.arved.arve.arveHkId` produces a
type per level, each nested inside the one above. That is not a refinement — the walk used to read
one level below the root and drop everything under it, which is invisible in the flat wearable
models and loses most of a message for an X-Road registry.

Every element read is then either emitted or explained, and the run fails naming the paths if one is
neither. An element that is skipped but carries sub-elements fails too: a leaf can be skipped, a
subtree cannot.

## Preserving a hand-maintained file

A target file that exists and carries no `@Generated("<generator>")` line is left alone and reported
as `preserved`. Eleven `forge-wearable` models use this: they carry documentation that is in no SD,
so they carry no marker (forge#110).

The marker is matched as a **whole stripped line**, over the whole file. A file that documents why it
has no marker has to quote the marker to do it, and a substring test reads that sentence as the
marker, claims the file and deletes the explanation — which is what happened the first time those
eleven were written. `PojoEmissionTest` pins both directions: a quoted marker preserves, an indented
one does not.

## Wire mode

A logical model that describes an XML structure needs facts the FHIR metamodel has no slot
for. Each is an extension read off the SD or an `ElementDefinition` (URLs in `WireExtensions`):

| Extension | On | Value | Required |
|---|---|---|---|
| `…/wire-direction` | SD | `valueCode`: `request` \| `response` | **yes** |
| `…/wire-name` | SD, element | `valueString`: local name on the wire | no — defaults to the SD name / path segment |
| `…/wire-namespace` | SD | `valueUri`: overrides the run's namespace | no |
| `…/wire-form` | element | `valueCode`: `attribute` \| `text` — an XML attribute of the parent, or its text content (`isAttribute = true` / `@JacksonXmlText`) | no — defaults to a child element |

`wire-direction` decides the namespace treatment, which is asymmetric on purpose: a request repeats
the namespace on every property because KIRST is namespace-strict and rejects an element without
it; a response carries it on the root only, because Jackson matches an incoming element by local
name and demanding a namespace breaks the first time the provider answers in one we did not predict.
There is no default — see `WireRecordWriter`'s javadoc for why a generator flag and a `*Request` /
`*Response` naming convention were both rejected.

Three further properties of wire mode:

- **Order is explicit.** Every emitted record carries `@JsonPropertyOrder`. Record components
  already serialise in declaration order; the annotation states the contract the registry enforces
  so that it survives a refactor, and gives a reviewer one line to diff against the `xsd:sequence`.
- **Repeating elements** become `List<T>` with `@JacksonXmlElementWrapper(useWrapping = false)`,
  because the X-Road idiom models the wrapper as its own type.
- **No logical parent.** A record cannot extend, and whether an `xsd:extension` puts base particles
  before or after the derived ones is the author's call. A wire model with a logical
  `baseDefinition` fails the run rather than being guessed at.

Wire records carry `@Generated` and the canonical in their javadoc, but not `@TypeForged`: the
X-Road modules do not depend on `forge-core`, and a wire record is not a FHIR type.

## Root element

`@JacksonXmlRootElement` is emitted only on a **message** — a model that declares `wire-name`.
Jackson reads it nowhere but the document root, so on a type a message is built from it states an
element name the type will never be serialised under. The hand-written X-Road records split the
same way: 18 of 56 carry one.

## Failing loudly

A generator that matches nothing exits 0, and the stale committed output goes on compiling. So an
empty run is an error: `GenerationException` on an absent input directory, on a directory with no
`StructureDefinition-*.json`, and on zero matching SDs. Logical SDs whose `url` missed the pattern
are printed by URL — a mismatch is usually a typo in a canonical, and the URL is the only thing
that says which one.

## Formatting

`PojoWriter` goes through JavaPoet. `WireRecordWriter` writes source text, because JavaPoet 1.13 —
the last release — has no `TypeSpec.recordBuilder`. It aims at what palantir-java-format produces;
`./gradlew spotlessApply` remains the authority, so run it after generating into a module whose
sources are committed.
