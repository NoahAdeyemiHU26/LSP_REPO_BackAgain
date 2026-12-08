package org.howard.edu.lsp.finalexam.question2;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
/**
 * JUnit 5 tests for document generation and the shared registry.
 *
 * <p>The registry is shared by the whole application, so no test assumes
 * the count starts at zero; count tests compare the value before and after.</p>
 */
public class DocumentGeneratorTest {
    /** Verifies generating PDF produces the expected message. */
    @Test void testPDFGeneration() {
        int before = DocumentRegistry.getInstance().getDocumentCount();
        String result = new DocumentGenerator().generate("PDF");
        assertEquals("Generating PDF document", result);
        assertEquals(1, DocumentRegistry.getInstance().getDocumentCount() - before);
    }
    /** Verifies generating Word produces the expected message. */
    @Test void testWordGeneration() {
        int before = DocumentRegistry.getInstance().getDocumentCount();
        String result = new DocumentGenerator().generate("WORD");
        assertEquals("Generating Word document", result);
        assertEquals(1, DocumentRegistry.getInstance().getDocumentCount() - before);
    }
    /** Verifies generating Text produces the expected message. */
    @Test void testTextGeneration() {
        int before = DocumentRegistry.getInstance().getDocumentCount();
        String result = new DocumentGenerator().generate("TEXT");
        assertEquals("Generating Text document", result);
        assertEquals(1, DocumentRegistry.getInstance().getDocumentCount() - before);
    }
    /** Verifies repeated requests for the registry return the same object. */
    @Test void testSharedRegistryIdentity() {
        DocumentRegistry registry1 = DocumentRegistry.getInstance();
        DocumentRegistry registry2 = DocumentRegistry.getInstance();
        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }
    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test void testApplicationWideDocumentCount() {
        DocumentGenerator generator1 = new DocumentGenerator();
        DocumentGenerator generator2 = new DocumentGenerator();
        int initialCount = generator1.getDocumentCount();
        generator1.generate("PDF");
        generator2.generate("WORD");
        generator1.generate("TEXT");
        int finalCount = generator2.getDocumentCount();
        assertEquals(3, finalCount - initialCount);
        // Both generators report the same application-wide count.
        assertEquals(generator1.getDocumentCount(), generator2.getDocumentCount());
        // An unsupported type fails and must not change the count.
        assertThrows(IllegalArgumentException.class, () -> generator1.generate("XML"));
        assertEquals(finalCount, generator1.getDocumentCount());
    }
}
