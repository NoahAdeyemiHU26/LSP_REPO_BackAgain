package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete creator that produces {@link TextDocument} objects.
 */
public class TextDocumentCreator extends DocumentCreator {

    /**
     * Creates a Text document creator.
     */
    public TextDocumentCreator() {
    }

    /**
     * Creates the Text document.
     *
     * @return a new {@link TextDocument}
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}
