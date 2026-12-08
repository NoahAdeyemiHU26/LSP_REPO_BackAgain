package org.howard.edu.lsp.finalexam.question2;

/**
 * Abstract creator of the Factory Method pattern.
 *
 * <p>Subclasses decide which {@link Document} to build by implementing
 * {@link #createDocument()}. The shared {@link #generate()} method builds the
 * document, generates it, and records it once in the application-wide
 * {@link DocumentRegistry}. Because recording happens here, every creator,
 * including ones added later, counts documents in the same shared registry
 * and cannot forget to do so.</p>
 */
public abstract class DocumentCreator {

    /**
     * Creates a document creator. Intended for use by subclasses.
     */
    protected DocumentCreator() {
    }

    /**
     * Factory method: builds the document this creator is responsible for.
     *
     * @return a new document, never null
     */
    protected abstract Document createDocument();

    /**
     * Creates and generates a document, then records it in the shared
     * registry. The count is incremented only after generation succeeds, so
     * a failure never changes the count.
     *
     * @return the generation message of the document
     */
    public final String generate() {
        Document document = createDocument();
        String result = document.generate();
        DocumentRegistry.getInstance().recordDocument();
        return result;
    }
}
