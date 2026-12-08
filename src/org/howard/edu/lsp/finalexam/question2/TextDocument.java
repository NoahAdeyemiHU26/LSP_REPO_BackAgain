package org.howard.edu.lsp.finalexam.question2;

/**
 * A Text document.
 */
public class TextDocument implements Document {

    /**
     * Creates a Text document.
     */
    public TextDocument() {
    }

    /**
     * Generates this Text document.
     *
     * @return the message {@code "Generating Text document"}
     */
    @Override
    public String generate() {
        return "Generating Text document";
    }
}
