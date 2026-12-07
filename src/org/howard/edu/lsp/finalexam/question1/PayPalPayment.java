package org.howard.edu.lsp.finalexam.question1;

/**
 * {@link PaymentStrategy} that processes PayPal payments.
 */
public class PayPalPayment implements PaymentStrategy {

    /**
     * Creates a PayPal payment strategy.
     */
    public PayPalPayment() {
    }

    /**
     * Processes a PayPal payment.
     *
     * @param amount the payment amount
     * @return the message {@code "PayPal payment: $" + amount}
     */
    @Override
    public String pay(double amount) {
        return "PayPal payment: $" + amount;
    }
}
