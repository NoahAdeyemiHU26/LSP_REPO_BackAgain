package org.howard.edu.lsp.finalexam.question1;

/**
 * {@link PaymentStrategy} that processes Bank Transfer payments.
 */
public class BankTransferPayment implements PaymentStrategy {

    /**
     * Creates a bank transfer payment strategy.
     */
    public BankTransferPayment() {
    }

    /**
     * Processes a Bank Transfer payment.
     *
     * @param amount the payment amount
     * @return the message {@code "Bank Transfer payment: $" + amount}
     */
    @Override
    public String pay(double amount) {
        return "Bank Transfer payment: $" + amount;
    }
}
