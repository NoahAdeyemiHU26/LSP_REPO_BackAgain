package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Looks up the {@link PaymentStrategy} for a payment type name.
 *
 * <p>The mapping from name to strategy is held in a table rather than in
 * if/else logic. Supporting a new payment type means adding one table entry
 * here (plus the new strategy class); no existing strategy and no code in
 * {@link PaymentProcessor} changes.</p>
 */
public final class PaymentStrategyFactory {

    /** Maps upper-case payment type names to strategy constructors. */
    private static final Map<String, Supplier<PaymentStrategy>> STRATEGIES = new HashMap<>();

    static {
        STRATEGIES.put("CREDIT", CreditCardPayment::new);
        STRATEGIES.put("PAYPAL", PayPalPayment::new);
        STRATEGIES.put("BANK", BankTransferPayment::new);
    }

    /** Utility class; not instantiable. */
    private PaymentStrategyFactory() {
    }

    /**
     * Creates the strategy for a payment type. The name is matched
     * case-insensitively.
     *
     * @param paymentType the payment type name, for example {@code "credit"}
     * @return a strategy that processes payments of that type
     * @throws IllegalArgumentException with the message
     *         {@code "Unsupported payment type"} if the name is null or not
     *         supported
     */
    public static PaymentStrategy create(String paymentType) {
        Supplier<PaymentStrategy> supplier = null;
        if (paymentType != null) {
            supplier = STRATEGIES.get(paymentType.toUpperCase(Locale.ROOT));
        }
        if (supplier == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        return supplier.get();
    }
}
