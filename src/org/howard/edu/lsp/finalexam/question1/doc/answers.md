# Question 1 – Answers

## Part C – Design Explanation and Justification

### A. Pattern Identification

The pattern is the **Strategy pattern**.

- **Strategy interface:** `PaymentStrategy` declares one operation, `String pay(double amount)`.
- **Concrete strategies:** `CreditCardPayment`, `PayPalPayment`, and `BankTransferPayment` each implement `PaymentStrategy`, and each contains exactly one payment method's behavior and message.
- **Context:** `PaymentProcessor` holds a `PaymentStrategy` field. `processPayment(double)` does not inspect which payment method is selected; it simply calls `strategy.pay(amount)`.
- **Selecting a strategy at runtime:** `setPaymentType(String)` replaces the strategy held by the same `PaymentProcessor` object. `PaymentStrategyFactory.create(...)` supplies the strategy for a payment type name using a lookup table, not if/else statements.

### B. Design Justification

I chose Strategy because the original `processPayment(String, double)` method does the same job (produce a payment message) in several interchangeable ways chosen by a string, and the requirements ask for exactly what Strategy provides: each behavior encapsulated independently, behavior changeable at runtime on one object, and new behaviors added without editing existing ones.

How the refactored code improves the original:

- **No payment-type conditionals.** The original `if / else if / else` chain on `paymentType` is gone from `processPayment()`. The only branch left is the `strategy == null` check that throws `IllegalStateException`, which is a state check, not a payment-type check.
- **Each behavior is encapsulated.** The Credit Card, PayPal, and Bank Transfer messages each live in their own class. Changing one (for example, adding a fee to PayPal) touches only `PayPalPayment`.
- **Runtime switching.** The same `PaymentProcessor` instance can call `setPaymentType("CREDIT")`, then `"PAYPAL"`, then `"BANK"`. This is what `testSwitchingPaymentTypes` and `testSwitchBackToOriginalPaymentType` verify.
- **Open for extension, closed for modification.** A new method is a new class plus one lookup entry; `processPayment()` and the existing strategies are untouched.
- **Behavior preserved.** The strategy classes build the original strings with the same concatenation (`"Credit Card payment: $" + amount`), so formatting is identical, including `$0.0` and `$-10.0`. No amount validation was added.
- **Lookup is case-insensitive and safe.** `PaymentStrategyFactory` upper-cases the name using `Locale.ROOT`, so `"credit"` works regardless of the machine's locale, and an unsupported or null name throws `IllegalArgumentException("Unsupported payment type")`. If `setPaymentType` fails, the previously selected strategy is kept because the new strategy is created before it is assigned.
- **Single responsibility.** `PaymentProcessor` delegates, `PaymentStrategyFactory` maps names to strategies, and each strategy formats one kind of payment.

## Part D – Requirements Evolution (Apple Pay and Google Pay)

Existing classes that **do not change**: `PaymentStrategy`, `CreditCardPayment`, `PayPalPayment`, `BankTransferPayment`, and `PaymentProcessor` (including `setPaymentType(String)` and `processPayment(double)`).

**Add:**
1. `ApplePayPayment.java`: a new class implementing `PaymentStrategy`. Its `pay(double amount)` method returns the Apple Pay message, in the same style as the existing ones.
2. `GooglePayPayment.java`: a new class implementing `PaymentStrategy`, with its own `pay(double amount)`.

**Modify (one small change):**
3. `PaymentStrategyFactory`: add two entries to the static table, for example `STRATEGIES.put("APPLEPAY", ApplePayPayment::new);` and `STRATEGIES.put("GOOGLEPAY", GooglePayPayment::new);`. `create(String)` itself does not change, because it only looks the name up in the table.

**Tests:** add test methods to `PaymentProcessorTest` for the two new types (optional, not required by the exam).

Alternative with no factory change: a client can call the existing `PaymentProcessor.setPaymentStrategy(PaymentStrategy)` with `new ApplePayPayment()` or `new GooglePayPayment()`, so even the factory table does not need editing if the names do not need to be selectable by string.
