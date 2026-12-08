package org.howard.edu.lsp.finalexam.question2;

/**
 * A PDF document.
 */
public class PdfDocument implements Document {

    /**
     * Creates a PDF document.
     */
    public PdfDocument() {
    }

    /**
     * Generates this PDF document.
     *
     * @return the message {@code "Generating PDF document"}
     */
    @Override
    public String generate() {
        return "Generating PDF document";
    }
}
