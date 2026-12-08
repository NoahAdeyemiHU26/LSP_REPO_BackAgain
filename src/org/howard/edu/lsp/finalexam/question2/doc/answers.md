# Question 2 – Answers

## Part C – Design Explanation and Justification

### Patterns used and how the implementation demonstrates them

1. **Factory Method** (document creation)
   - **Product interface:** `Document`, with `PdfDocument`, `WordDocument`, and `TextDocument` as concrete products. Each returns its original message, for example `"Generating PDF document"`.
   - **Creator:** the abstract class `DocumentCreator` declares the factory method `protected abstract Document createDocument()`.
   - **Concrete creators:** `PdfDocumentCreator`, `WordDocumentCreator`, and `TextDocumentCreator` each override `createDocument()` to return their own document type.
   - `DocumentCreator.generate()` is a final method that calls the factory method, generates the document, and then records it. This is Factory Method combined with the Template Method idea: the subclass decides *what* is created, and the base class fixes *how* generation and counting happen.

2. **Singleton** (shared registry)
   - `DocumentRegistry` has a private constructor and a single instance, reached only through `DocumentRegistry.getInstance()`. The instance is created with the initialization-on-demand holder idiom, which is lazy and thread-safe, and the count uses an `AtomicInteger`.
   - Application code cannot call `new DocumentRegistry()`, and every generator sees the same object, so every generator reports the same count.

3. **Supporting lookup** (`DocumentCreatorFactory`): a small table from type name (`"PDF"`, `"WORD"`, `"TEXT"`) to the matching creator. It replaces the original if/else chain, and an unknown name throws `IllegalArgumentException("Unsupported document type")`.

### Justification of design choices

- **Factory Method** separates *creating* documents from *using* them. `DocumentGenerator.generate(String)` no longer knows any concrete document class; it asks `DocumentCreatorFactory` for a creator and calls `generate()`. The document-type conditional logic is gone from the generation code.
- **Singleton** is justified by the requirement that only one registry exist and all generators share it. The original design gave each `DocumentGenerator` its own `DocumentRegistry`, which is why the counts were 2 and 1 instead of 3 and 3. A private constructor makes extra registries impossible to create from application code.
- **Counting inside `DocumentCreator.generate()`** guarantees the count increments exactly once per successful generation, and only *after* the document has been generated. If the type is unsupported, the factory throws before anything is generated, so the count does not change. Because the counting is in the base class, no concrete creator can forget it.
- `DocumentGenerator` keeps its original public shape (`generate(String)` and `getDocumentCount()`), so existing client code still works; it now prints `Generator 1 count: 3` and `Generator 2 count: 3`.

### How the patterns work together

The factory lookup picks a concrete creator. The creator's Factory Method builds the right `Document`. The base class then reports the generated document to the Singleton `DocumentRegistry`. The creation hierarchy (many classes) therefore all funnel into the one shared counter, so adding document types never affects the counting design.

## Part D – Requirements Evolution (HTML and CSV)

Existing classes that **do not change**: `Document`, `DocumentCreator`, `PdfDocument`/`WordDocument`/`TextDocument` and their creators, `DocumentRegistry`, and `DocumentGenerator`.

**Add:**
1. `HtmlDocument.java` implementing `Document`; `generate()` returns `"Generating HTML document"`.
2. `CsvDocument.java` implementing `Document`; `generate()` returns `"Generating CSV document"`.
3. `HtmlDocumentCreator.java` extending `DocumentCreator`; `createDocument()` returns `new HtmlDocument()`.
4. `CsvDocumentCreator.java` extending `DocumentCreator`; `createDocument()` returns `new CsvDocument()`.

**Modify (one small change):**
5. `DocumentCreatorFactory`: register the two creators in the static block, for example `CREATORS.put("HTML", new HtmlDocumentCreator());` and `CREATORS.put("CSV", new CsvDocumentCreator());`. `getCreator(String)` itself is unchanged.

**Shared registry:** nothing needs to change. The new creators inherit `DocumentCreator.generate()`, which already calls `DocumentRegistry.getInstance().recordDocument()`, so HTML and CSV documents are automatically counted in the same registry as every other format.
