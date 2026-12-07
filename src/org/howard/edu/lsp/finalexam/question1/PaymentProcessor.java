package org.howard.edu.lsp.finalexam.question1;

/**
 * Processes tuition payments by delegating to the currently selected
 * {@link PaymentStrategy} (Strategy pattern; this class is the context).
 *
 * <p>The payment method can be changed at any time on the same instance by
 * calling {@link #setPaymentType(String)}. This class contains no
 * payment-type conditional logic: it never inspects which method is
 * selected, it simply asks the strategy to process the payment.</p>
 */
public class PaymentProcessor {

    /** The currently selected payment method, or null if none selected. */
    private PaymentStrategy strategy;

    /**
     * Creates a processor with no payment type selected. A payment type
     * must be chosen with {@link #setPaymentType(String)} before calling
     * {@link #processPayment(double)}.
     */
    public PaymentProcessor() {
    }

    /**
     * Selects the payment type used by subsequent payments. May be called
     * repeatedly, including to select a previously used type again.
     *
     * @param paymentType {@code "CREDIT"}, {@code "PAYPAL"}, or
     *                    {@code "BANK"}, in any letter case
     * @throws IllegalArgumentException with the message
     *         {@code "Unsupported payment type"} if the type is not
     *         supported; the previously selected type is left unchanged
     */
    public void setPaymentType(String paymentType) {
        this.strategy = PaymentStrategyFactory.create(paymentType);
    }

    /**
     * Selects a payment method directly from a strategy object. This lets a
     * new payment method be plugged in without changing
     * {@link PaymentStrategyFactory}.
     *
     * @param paymentStrategy the strategy to use for subsequent payments
     * @throws IllegalArgumentException if the strategy is null
     */
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        if (paymentStrategy == null) {
            throw new IllegalArgumentException("Payment strategy must not be null");
        }
        this.strategy = paymentStrategy;
    }

    /**
     * Processes a payment with the currently selected payment type.
     *
     * @param amount the payment amount; zero and negative amounts are not
     *               rejected
     * @return the payment confirmation message, for example
     *         {@code "Credit Card payment: $100.0"}
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (strategy == null) {
            throw new IllegalStateException("No payment type has been selected");
        }
        return strategy.pay(amount);
    }
}
