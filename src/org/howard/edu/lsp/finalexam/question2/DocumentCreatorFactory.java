package org.howard.edu.lsp.finalexam.question2;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Selects the {@link DocumentCreator} for a document type name.
 *
 * <p>The selection uses a lookup table instead of if/else logic. Supporting
 * a new document type means adding a new creator class and one table entry
 * here; no existing creator changes.</p>
 */
public final class DocumentCreatorFactory {

    /** Maps upper-case document type names to their creators. */
    private static final Map<String, DocumentCreator> CREATORS = new HashMap<>();

    static {
        CREATORS.put("PDF", new PdfDocumentCreator());
        CREATORS.put("WORD", new WordDocumentCreator());
        CREATORS.put("TEXT", new TextDocumentCreator());
    }

    /** Utility class; not instantiable. */
    private DocumentCreatorFactory() {
    }

    /**
     * Returns the creator for a document type. The name is matched
     * case-insensitively.
     *
     * @param type the document type, for example {@code "PDF"}
     * @return the creator for that type
     * @throws IllegalArgumentException with the message
     *         {@code "Unsupported document type"} if the type is null or
     *         not supported
     */
    public static DocumentCreator getCreator(String type) {
        DocumentCreator creator = null;
        if (type != null) {
            creator = CREATORS.get(type.toUpperCase(Locale.ROOT));
        }
        if (creator == null) {
            throw new IllegalArgumentException("Unsupported document type");
        }
        return creator;
    }
}
