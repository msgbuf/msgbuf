# Changelog

## 1.4.0

### New Features
- **Values of subtypes in fields of a concrete type** (#47): A field keeps the type of its value, in all formats and with
  all options. A field, list or map whose type is a concrete message can have a value of a subtype. Before, such a value
  was read back as value of the declared type, without the fields of the subtype. An abstract message can extend a
  concrete one (before, the generated code did not compile with binary format, and could not read its own JSON), also
  with `option OpenWorld` and `option NoInterfaces`. In TypeScript, a field of a concrete type `R` with a subtype `C1` has
  the type `RJson | ['C1', C1Json]`, and tag functions and unions for abstract messages are also generated below a concrete
  root. In Dart, the method `read()` of a message with subtypes returns a nullable type.
  **Wire format change:** a value of exactly the declared type is written as before. A value of a subtype in a field of
  a concrete type is written with its type, as for a field of an abstract type: `["C1",{...}]` in JSON, an inner element
  `<c-1/>` in XML, and the type ID as field `0` in binary format (see README, "Polymorphic JSON serialization"). JSON
  readers up to 1.3.1 stop with an error at this form. Binary readers read a value of the declared type as before, XML
  readers read a single field as a value of the declared type without its contents. In binary format, also a whole
  message below a concrete root contains its type ID, which earlier readers ignore.
  Documents of earlier versions are read as before. Where they already contain the type of a value (elements of
  XML lists, binary values below an abstract root), it is no longer ignored.
  **Newly rejected:** equal type IDs of messages in a hierarchy with a concrete root, and a single field of a concrete type
  in XML format whose type has a field with the XML name of one of its subtypes. An element of an XML list whose name
  is no known type is read as `null`, if the type of the list has subtypes.

### Bug Fixes
- **Unknown types in binary format** (#47): A value with an unknown type ID in a field of an abstract type is skipped and
  read as `null`, as in the other formats. Before, reading the message failed.
- **Lists of texts in XML format** (#49): A `repeated` field of type `string` or `json` (or of an enum with a comma in
  the `@Name` of a constant) keeps its values in XML format, whatever they contain. Before, values with a comma were
  split, blanks next to a separator, trailing empty strings and line breaks were lost, a list of one empty string was
  read as empty list, and reading a JSON array or object with several entries failed. **Wire format change:** a list
  that does not survive the comma-separated attribute is written as element with a `<value>` element per entry (see
  README, "XML format"). All other lists are written as before, and the readers accept all forms. Readers up to 1.3.1
  fail at the new form.
- **Line breaks in XML format** (#56): Line breaks and tabs in a `string` field are kept in XML format. Before, they were
  read back as blanks, since every XML parser normalizes them in attributes. **Wire format change:** a string with a
  line break or tab is written as element with the name of the field instead of an attribute. All readers understand
  this form, also those of earlier versions. All other strings are written as before.

## 1.3.1

### Bug Fixes
- **Nested type names** (#48): Reject a nested message or enum with the same Java name as an enclosing
  message before writing uncompilable Java files. The diagnostic names both definitions.

## 1.3.0

### New Features
- **TypeScript type definitions**: Generate a TypeScript module per `.proto` file describing its JSON
  format (interfaces for messages, string-literal unions for enums, type-tagged tuple unions for polymorphic values).
  Top-level types are named with the suffix `Json` (e.g. `ShapeJson`, `AnyShapeJson`), since they describe the JSON
  format, not the data itself. Properties the Java writer always emits are required, only nullable fields are optional.
  Enabled for all files with the Maven plugin parameter `typeScriptOutputDirectory` or the `-ts <dir>` CLI argument,
  or per file with `option TypeScript = "path/to/module.ts";`.
  For polymorphic values, the modules contain small helpers operating on the plain JSON values (#10): a visitor
  interface and an exhaustive dispatch function (`visitShapeJson(value, visitor)`, with a required `visitDefault` for
  `option OpenWorld`) and a type guard checking the type tag (`isAnyShapeJson(value)`) per `Any...Json` union, and a
  function creating the type-tagged tuple per concrete type (`tagCircle(self)`). No helpers are generated for
  `option SharedGraph`. Helper names that would clash (e.g. of `message A_B` and a nested `A.B`) are rejected.
- **File documentation comment**: A doc comment before the `syntax` or `package` declaration is kept as the documentation
  of the `.proto` file (`DefinitionFile.comment`) and emitted as TSDoc `@packageDocumentation` of the TypeScript module.

### Bug Fixes
- **Nested polymorphic hierarchies** (#16): An abstract message nested in another message no longer crashes the
  generator with a `NullPointerException`. Nested sub-messages of a top-level abstract message are referenced by
  their qualified names in the generated JSON and XML readers (previously uncompilable). For `option OpenWorld`, the
  "same file" test for local subtypes and the implied `NoBinary` of extension files now also hold for nested
  definitions.
- **Maven plugin parameter names** (#17): The parameters `input`, `outputDirectory`, `resourceOutputDirectory` and
  `includePaths` can be set under these names in the plugin `<configuration>`. Before, only the user properties
  (`-DoutputDir=…`) worked, and the README's `<resourceOutputDir>` was silently ignored.
- **Format options for enums** (#20): `option NoBinary` and `option NoJson` (and the implied `NoBinary` of
  `option SharedGraph` and `option OpenWorld`) now also suppress the binary and JSON methods of enums.
  **Source compatibility:** a file that uses an enum of another file in a format the other file disables did compile
  before, because enums always had all methods. It is now rejected with an error naming both files and the option,
  as are references to messages of such files and mixed `option SharedGraph` references, which generated uncompilable
  code before. The generator (CLI and Maven plugin) now stops without writing code when it finds such errors.
- **XML format: transient and derived fields** (#29): `transient` fields are no longer written in XML format, like in
  JSON and binary format. **Wire format change:** XML documents no longer contain these attributes and elements;
  readers ignore them in documents of earlier versions. The same applies to derived references (`@Container`,
  `@Reverse`): writing an object whose container was set to XML recursed endlessly (`StackOverflowError`).
- **Redeclared fields** (#21): A field that redeclares an inherited field (directly or through any generalization,
  also across files), a field declared twice, and fields whose names generate the same Java names (e.g. `foo_bar` and
  `fooBar`) are rejected with an error. Before, the generator silently produced Java code that did not compile.
- **Extensions across files require OpenWorld** (#25): A message that extends a message of another file is rejected
  unless that file declares `option OpenWorld`. Extending from another package produced Java that did not compile.
  **Source compatibility:** extending a message of an only imported (not generated together) file of the same package
  compiled before, but the readers of the base did not know the subtype. It is now rejected as well. A closed
  hierarchy split into files of the same package that are generated together is still accepted. Inheritance cycles
  are rejected with an error instead of crashing the generator.
- **Nested specializations of the outer message** (#32): A message nested in its own generalization (e.g.
  `abstract message Expr { message Sum extends Expr {…} }`) crashed the generator with a `StackOverflowError`.
- **Consistent options across `extends`** (#37, #38, #39, #40, #41): A message that extends a message of another
  file is rejected if the files disagree on the serialization formats, `NoVisitor`, `NoVisitorExceptions`,
  `NoTypeKind` or `NoInterfaces`, or if it adds listener or reflection support its generalization lacks. These
  combinations generated uncompilable code. The exception is `NoJson` (or `NoXml`) only on an OpenWorld extension
  file: it compiled, but the extension type was written without its own fields and could not be read. It is rejected
  now as well. `option OpenWorld` on a file whose hierarchy root is in a file without it, and `OpenWorld` combined
  with `SharedGraph` or `NoInterfaces` (before only a message on the console), are rejected. `option NoVisitor` now
  also suppresses the visitor of OpenWorld extension types.
- **OpenWorld readers of abstract intermediates** (#26): The JSON reader of an abstract message below the root of an
  `option OpenWorld` hierarchy (e.g. `Bird` in `Animal > Bird > Parrot`, top-level or nested) no longer fails to
  compile. It reads the types of other files registered with the root, if they are specializations of the message; a
  registered type of another subtree is skipped like an unknown type (the reader returns `null`). This also works for
  abstract intermediates declared in extension files (which need `option OpenWorld` to be extended themselves), at any
  depth. All concrete messages of an extension file below an OpenWorld message of another file are now registered,
  also those extending a message of their own file. Visiting a type of an extension-file intermediate with a visitor
  that does not know it calls `visitDefault()`, and such types return `null` from `kind()`. The JSON readers load the
  type registrations themselves (before, reading an extension type returned `null` unless some implementation class
  of the hierarchy had been initialized before).
- **OpenWorld XML readers** (#27): The XML readers of an `option OpenWorld` hierarchy (root and abstract intermediates)
  now read the types of other files. The generated registration class (e.g. `Ext1Types`) additionally registers the
  XML element name of each extension type with the root (`registerXml()`, `XML_REGISTRY`), if the files generate XML.
  The wire formats are unchanged.
- **Primitive types in XML and binary format** (#44): `bytes`, `fixed32` and `uint32` fields no longer generate
  uncompilable XML code (all versions since 1.1.0). `bytes` are written in Base64, `fixed32`/`uint32` as unsigned
  decimal (the readers also accept the signed form). Nullable fields that are not set are omitted in XML format, and
  `bytes` fields without a value in XML and binary format, instead of failing with a `NullPointerException`. An empty `repeated`
  value (written as empty attribute) is read as empty list (before, reading failed for numbers, and a list of strings
  contained one empty string). In binary format, `sint32`/`sint64` values are now written zig-zag encoded and
  `fixed32`/`sfixed32`/`fixed64`/`sfixed64` values in fixed length, as the readers always expected, and 64 bit values
  above 32 bits are read correctly (fix in `msgbuf-api`). **Wire format change:** the binary encoding of these six
  types changes; values written before could not be read back correctly (except `0`), and writing a `repeated` field
  of these types failed.
- **Clashing type IDs in a hierarchy** (#45): Two concrete specializations of an abstract message with the same type
  ID (by default the simple name, e.g. a top-level `Item` and a nested `Msg.Item`, or an equal `@Name`), the same XML
  element name, or the same explicit `@type_id`, also in extension files of an `option OpenWorld` hierarchy generated
  together, are rejected with an error naming both definitions. So are messages of one hierarchy with the same
  `TypeKind` constant (fix: rename, or `option NoTypeKind`), and a message with the name of a nested definition of
  one of its generalizations, which the generated class could not refer to. A top-level specialization whose simple
  name is shadowed by a nested definition in the scope of its generalization is referenced by its qualified name in
  the readers (before, the reader dispatched to the nested definition). **Source compatibility:** these definitions
  generated uncompilable code before (or silently wrong readers), except equal type IDs in the `option OpenWorld`
  registry of extensions of different files, where the last registered type won.
- **Name resolution across packages** (#46): An unqualified type name resolves (after nested definitions of the
  message using it and its outer messages) to a definition of the package of the file using it, then to a definition
  of the files it imports (directly, then indirectly), and only then to a definition of any other file generated in
  the same run, if it is unique (see README, "Type names and imports"). Before, one global table of simple names was
  used, and the definition of the last file loaded won. So the resolution of a file's names no longer depends on
  unrelated files generated together, as long as it uses definitions of its own package or its imports. Duplicate
  definitions in a package (in one or several files) stop the generation with an error naming the files, instead of
  only a message on the console. A file given to the generator twice, or given after it
  has been loaded as an import, is loaded only once (and generated). **Source compatibility:** an unqualified name
  that is defined in two imported files (at the same import depth), or not in the own package or imports but in
  several other files generated together, is now rejected as ambiguous; use a qualified name.

## 1.2.1

### Bug Fixes
- **GWT compatibility for `json` field type**: Remove XML serialization (`javax.xml.stream.*`) from `JsonValue` envelope classes in `msgbuf-api`, which broke GWT compilation. JSON fields in XML format are serialized as JSON text strings instead.

## 1.2.0

### New Features
- **`json` field type**: Native JSON value type for carrying opaque JSON data without double-serialization. In JSON format, values are written inline; for binary, a `JsonValue` envelope hierarchy is used. Java API uses `Object` (Map, List, String, Number, Boolean, null).
- **`option OpenWorld`**: Cross-file protocol extension for abstract type hierarchies. Subtypes can be defined in separate `.proto` files and modules using `import` and `extends`. Extension types are discovered at runtime via `ServiceLoader`.
- **Classpath-based import resolution**: Imports are resolved from compile-scope dependency JARs, so no file system paths to base modules are needed.
- **Cross-file message embedding**: Import mechanism supports using messages from one protocol as field types in another (not just `extends`).
- **`-resources` CLI argument**: Configure output directory for generated `META-INF/services` descriptors.
- **`-cp` CLI argument**: Specify JARs to search for imported `.proto` files.
- **Maven plugin `includePaths` parameter**: Configure additional include paths for proto file resolution.

### Bug Fixes
- **Binary map serialization**: Fix missing write implementation for `map<K,V>` fields in binary format.

## 1.1.11

### New Features
- **`option UnorderedMaps`**: Use `HashMap` instead of `LinkedHashMap` for map properties when insertion order is not important.
- **`@Singular("item")` annotation**: Specify singular form for repeated fields, overriding automatic pluralization heuristics.
- **Default field values**: Fields can specify inline default values using `= value` syntax.
- **Backtick-quoted identifiers**: Use backticks to escape identifiers that clash with msgbuf keywords.
- **Primitive type aliases**: `int` for `int32`, `long` for `int64`, `boolean` for `bool`.
- **`@Operations("ClassName")` annotation**: Mix-in interfaces with operations on data classes.
- **Dart code generation**: `option DartLib` generates Dart data classes with JSON serialization.
