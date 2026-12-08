package org.howard.edu.lsp.finalexam.question2;

/**
 * A document that can be generated (the "product" of the Factory Method
 * pattern). Real file creation is out of scope, so generation is
 * represented by a message string.
 */
public interface Document {

    /**
     * Generates this document.
     *
     * @return a message describing the generation, for example
     *         {@code "Generating PDF document"}
     */
    String generate();
}
