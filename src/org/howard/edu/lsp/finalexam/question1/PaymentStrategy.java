package org.howard.edu.lsp.finalexam.question1;

/**
 * Strategy interface for one way of processing a tuition payment.
 *
 * <p>Each payment method (credit card, PayPal, bank transfer, and any future
 * method) is a separate implementation of this interface, so the payment
 * logic for each method lives in exactly one class.</p>
 */
public interface PaymentStrategy {

    /**
     * Processes a payment of the given amount using this payment method.
     *
     * @param amount the payment amount; no validation is applied, so zero
     *               and negative amounts are formatted as given
     * @return the payment confirmation message for this payment method
     */
    String pay(double amount);
}
