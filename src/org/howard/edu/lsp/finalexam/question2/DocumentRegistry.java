package org.howard.edu.lsp.finalexam.question2;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Application-wide count of generated documents (Singleton pattern).
 *
 * <p>The constructor is private, so application code cannot create extra
 * registries; the only instance is obtained from {@link #getInstance()}.
 * The instance is created lazily and thread-safely by the
 * initialization-on-demand holder idiom, and the count uses an
 * {@link AtomicInteger} so concurrent generators never lose an
 * increment.</p>
 */
public final class DocumentRegistry {

    /** Holder class: the instance is created when first requested. */
    private static final class Holder {
        private static final DocumentRegistry INSTANCE = new DocumentRegistry();
    }

    private final AtomicInteger documentCount = new AtomicInteger(0);

    /** Private so that no other instance can be created. */
    private DocumentRegistry() {
    }

    /**
     * Returns the single shared registry.
     *
     * @return the one and only {@code DocumentRegistry}
     */
    public static DocumentRegistry getInstance() {
        return Holder.INSTANCE;
    }

    /**
     * Records one successfully generated document.
     */
    public void recordDocument() {
        documentCount.incrementAndGet();
    }

    /**
     * Returns the number of documents generated so far in the application.
     *
     * @return the application-wide document count
     */
    public int getDocumentCount() {
        return documentCount.get();
    }
}
