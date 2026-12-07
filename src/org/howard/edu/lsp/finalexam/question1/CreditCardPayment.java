package org.howard.edu.lsp.finalexam.question1;

/**
 * {@link PaymentStrategy} that processes Credit Card payments.
 */
public class CreditCardPayment implements PaymentStrategy {

    /**
     * Creates a credit card payment strategy.
     */
    public CreditCardPayment() {
    }

    /**
     * Processes a Credit Card payment.
     *
     * @param amount the payment amount
     * @return the message {@code "Credit Card payment: $" + amount}
     */
    @Override
    public String pay(double amount) {
        return "Credit Card payment: $" + amount;
    }
}
