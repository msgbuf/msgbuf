# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

MsgBuf is a code generator for GWT-compatible Java data classes suitable for typed client-server messaging. It generates Java classes from `.proto` definition files with features beyond standard protobuf: inheritance, abstract classes, polymorphic data composition, and visitor pattern generation.

Supports multiple serialization formats: JSON (primary), Binary, and XML.

## Project Structure

Multi-module Maven project. Build order matters — modules depend on each other sequentially:

1. **de.haumacher.msgbuf** (`msgbuf-api`) — Runtime library with base classes, serialization support, GWT-compatible I/O abstractions. Apache-2.0.
2. **de.haumacher.msgbuf.generator** (`msgbuf-generator`) — Code generator using JavaCC parser. GPL-3.0-or-later. **Self-bootstrapping**: the generator's own AST (`generator/ast/proto.proto`) is defined in msgbuf syntax and generates the Java classes the generator uses internally.
3. **msgbuf-generator-maven-plugin** — Maven plugin wrapper for the generator.
4. **de.haumacher.msgbuf.eclipse** — Eclipse plugin (separate build, not in reactor).

## Building and Testing

```bash
# Full build (must be done in order: api → generator → plugin)
mvn clean install

# Build individual module
mvn clean install -pl de.haumacher.msgbuf
mvn clean install -pl de.haumacher.msgbuf.generator

# Run all tests
mvn test

# Single module tests
mvn test -pl de.haumacher.msgbuf.generator

# Single test class
mvn test -pl de.haumacher.msgbuf.generator -Dtest=test.hierarchy.TestHierarchy

# Run generator standalone (after building)
java -jar de.haumacher.msgbuf.generator/target/msgbuf-generator-*-full.jar <proto-files>
```

## Working method

The method is the personal skills `dev-workflow` and `spec-round` (`~/.claude/skills/`); the
repository has no skills of its own. What they take from this project:

- **Work queue**: the issues of `msgbuf/msgbuf`. A generator crash or generated code that does not compile comes first. A report is reduced to a `.proto` file and run through the built generator, always with `-out <scratch>` (without it, the output root follows from the `package` and stray files appear in the tree).
- **Pull requests**: work goes through a branch (`fix/issue-<n>-<slug>`, `feature/...`) and a pull request. **Merge it yourself** with a merge commit once probe review and gate are green; stacked ones bottom-up, each retargeted to `main` first. Stop only at an open design question. `gh pr view`/`edit` may fail with a "Projects (classic)" error: use `--json` or `gh api`.
- **Gate**: `mvn clean install`. If the output of the generator changed, regenerate all checked-in test sources and build again; they are golden files, and every line of their diff must be explained by the change:
  `cd de.haumacher.msgbuf.generator; for p in $(find src/test/java -name '*.proto'); do java -jar target/msgbuf-generator-*-full.jar -out src/test/java $p; done`
  (five `Map types not supported in XML` errors and one `Duplicate index` notice are expected). `-Dmsgbuf.ts.update=true` rewrites the TypeScript golden files and passes by construction: review the diff and run again without it. A change of the Maven plugin also needs `mvn install -Prun-its -pl msgbuf-generator-maven-plugin`.
- **One writer at a time**: `MessageGenerator.java`, `ast/proto.proto`, `parser/protobuf.jj` and the checked-in test sources.
- **The wire formats are a contract** with peers of other versions. A change of what is written needs an explicit decision, notes in README and CHANGELOG, and readers that accept the old form. The Java writer is the reference for the Dart and TypeScript targets.
- **Generated code compiles for every combination of options.** Invalid input gets an error naming file and definition, never broken code. Probe with deep inheritance, imports across files, `@Nullable`, `repeated`, `map`, and the `No...` options.
- **Records**: every visible change has an entry in `CHANGELOG.md` under the next version, new syntax and options are in the README.
- **Releases are the user's**: never run `release:*`, push a `msgbuf-api-*` tag or change a version number.

## Generator Pipeline

The code generation follows a 4-stage pipeline in `Generator.main()`:

1. **Parsing** — JavaCC grammar (`protobuf.jj`) parses `.proto` files into AST nodes (`DefinitionFile` → `MessageDef`/`EnumDef` → `Field`)
2. **Specialization building** — Resolves type references, links inheritance hierarchies (`extends`), populates `specializations` lists for polymorphism
3. **ID synthesis** — `TypeIdSynthesizer` assigns type IDs for binary serialization; `FieldIDSynthesizer` auto-assigns field indices where not explicit
4. **Code generation** — `PackageGenerator` visitor dispatches to `MessageGenerator` (concrete classes), `EnumGenerator` (enums). Uses `GeneratorPlugin` SPI for extensibility.

Key source locations:
- Generator entry point: `de.haumacher.msgbuf.generator.Generator`
- Code generators: `de.haumacher.msgbuf.generator.MessageGenerator`, `EnumGenerator`
- Other targets: Dart (`generator.dart.DartLibGenerator`, `option DartLib`), TypeScript types (`generator.ts.TypeScriptGenerator`, `-ts <dir>` / Maven `typeScriptOutputDirectory` / `option TypeScript`; golden-file test `TestTypeScriptGenerator`, update expected files with `-Dmsgbuf.ts.update=true`)
- JavaCC grammar: `de.haumacher.msgbuf.generator/src/main/java/de/haumacher/msgbuf/generator/parser/protobuf.jj` (next to the generated parser sources)
- AST proto definition: `de.haumacher.msgbuf.generator/src/main/java/de/haumacher/msgbuf/generator/ast/proto.proto`

## Runtime API Architecture

Core class hierarchy in `msgbuf-api`:

- `DataObject` (interface) — `writeTo(JsonWriter)`, `writeContent()`, `readContent()`
- `AbstractDataObject` — Base impl with `writeFields()`/`readField()` hooks
- `ReflectiveDataObject` — Adds reflective property access (`get(field)`, `set(field, value)`)
- `Observable` — Change tracking with listener registration

GWT compatibility: no `java.io.Reader/Writer` — uses custom `StringR`/`StringW` and reimplemented `JsonReader`/`JsonWriter` based on Gson.

Generated classes have two property access patterns:
- **Public API**: `setField(value)` returns `this` for fluent chaining
- **Internal API**: `internalSetField(value)` triggers listeners, no chaining

## Proto File Syntax

Extensions beyond standard protobuf:
- `abstract message Foo { ... }` — Abstract base classes
- `message Bar extends Foo { ... }` — Inheritance
- `transient` fields — Not serialized
- Annotations: `@Name("x")`, `@Nullable`, `@Embedded`, `@Container`, `@Ref`, `@Reverse("prop")`, `@Operations("ClassName")`, `@Singular("item")`
- File-level options: `option NoInterfaces;`, `option NoBinary;`, `option NoJson;`, `option NoXml;`, `option NoReflection;`, `option NoListener;`, `option NoVisitor;`, `option SharedGraph;`, `option UnorderedMaps;`
- Backtick identifiers for reserved words: `` QName `package`; ``

## Key Gotchas

- **Self-bootstrapping**: Changes to `generator/ast/proto.proto` require regenerating the AST Java classes with an existing generator, then rebuilding. The build does **not** do this: run `java -jar de.haumacher.msgbuf.generator/target/msgbuf-generator-*-full.jar -out de.haumacher.msgbuf.generator/src/main/java de.haumacher.msgbuf.generator/src/main/java/de/haumacher/msgbuf/generator/ast/proto.proto` (or the Eclipse launch config `de.haumacher.msgbuf.generator/bin/Generate Compiler AST.launch`). Likewise, the checked-in generated test sources under `src/test/java/test/**` are regenerated by hand (`-out src/test/java` for each `.proto`).
- **NoInterfaces mode**: When set, generates single classes instead of interface + impl. Changes package structure (no `impl` subpackage). Many conditionals in `MessageGenerator` depend on this flag.
- **Polymorphic JSON**: A field keeps the type of its value. A value of exactly the declared type is written as plain object, a value of a subtype as two-element array `[typeId, {fields}]`; for an abstract declared type this is always the case. The type is written **where the field is written** (`MessageGenerator.jsonOutMessage()`), the reader of the declared type decides by the first token. As whole message, a value has its type only in a hierarchy with an abstract root (the root's final `writeTo()`); below a concrete root, `writeTo()` writes the plain object, which belongs to the reader of its own type. Same rule in binary (type ID in field 0) and XML (first child element of a single field; the element's own name in lists). With `OpenWorld`, every message may have subtypes (`Util.mayHaveSubtypes()`).
- **Field IDs**: Auto-synthesis starts at 1, skips manually assigned IDs, is inheritance-aware (child fields can't clash with parent IDs). Field ID 0 is reserved.
- **Tests use JUnit 3 style** (`extends TestCase`) despite JUnit 4 dependency. Tests exercise generated code, not the generator itself directly.
- **GWT constraint**: No Java I/O classes in `msgbuf-api`. No Java 8+ features in generated code.

## Testing

Test proto files and their tests are in `de.haumacher.msgbuf.generator/src/test/java/test/`:
- `test.hierarchy` — Polymorphism, visitor pattern
- `test.container` / `test.references` — Bidirectional references, containment
- `test.graph` — Shared graph synchronization
- `test.nullable`, `test.embedded`, `test.operations`, `test.defaultvalue`, `test.transientprops`, `test.onlyxml`
- Various option combinations (NoInterfaces, NoJson, etc.)

Maven plugin integration tests: `msgbuf-generator-maven-plugin/src/it/`

## Important Constraints

- Java 11+ required (`maven.compiler.source/target = 11`)
- Generated code must be GWT-compatible (no `java.io` usage in `msgbuf-api`)
- Generator uses JavaCC — the `javacc-maven-plugin` regenerates the parser into `src/main/java` during the build after grammar changes to `protobuf.jj`; the generated parser sources are checked in and must be committed with the grammar change
- Different licenses: API is Apache-2.0, Generator is GPL-3.0-or-later (generated code is not GPL-encumbered)
