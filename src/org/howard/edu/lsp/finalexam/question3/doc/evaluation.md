# Question 3 – Part A: Evaluation of the `ReservationProcessor` Design

`ReservationProcessor` works, but it is a procedural block wrapped in a class. Its main design problems are below, each tied to the supplied code and to the design principles and heuristics discussed in class (Riel's heuristics, the Single Responsibility, Open/Closed, and Dependency Inversion principles).

## 1. God class with many unrelated responsibilities
`processReservation()` does all of the following in one method: looks up facility prices, applies requester discounts, prints a confirmation, appends to `reservations.txt`, "sends" a notification, and prints a timestamp. Pricing, persistence, notification, and display are different jobs that change for different reasons. The class name ("...Processor") is itself a warning sign for a god class (Riel: do not create god classes; be suspicious of names like Processor, Manager, or Driver). It violates the Single Responsibility Principle: a change to pricing, to the storage format, or to the notification channel all require editing this one class.

## 2. Public data; no encapsulation (Riel: hide all data within its class)
`requesterName`, `requesterEmail`, `facilityName`, `facilityType`, `requesterType`, and `hours` are all `public` fields. Any code can set them to anything, in any order, and the class cannot protect its own invariants (for example, that `hours` is positive or that the type strings are valid). Callers depend on the internal representation, so changing it breaks them.

## 3. The key domain abstractions are missing (Riel: a class should capture one key abstraction)
The problem description talks about facilities, requesters, and reservations, but the code has none of these as classes. It is not clear whether a `ReservationProcessor` object represents a reservation, a requester, a facility, or a service. In fact it holds the data of *one* reservation (the public fields) and also the logic to process it, so one object cannot process many reservations independently, and a "service" and a "record" are mixed together.

## 4. Data and behavior are separated (Riel: keep related data and behavior in one place)
The hourly rate belongs to a facility and the discount belongs to the kind of requester, yet both rules live in `processReservation()`, far from the data they describe. `facilityType` and `requesterType` are bare `String` type codes: the knowledge of what "CLASSROOM" costs or what "STUDENT" gets is scattered in conditionals instead of living in the objects that those words stand for.

## 5. Conditional logic instead of polymorphism; violates Open/Closed
The `if / else if` chains on `facilityType` and `requesterType` mean every new facility type (for example, a laboratory) or requester type (for example, staff) requires editing `processReservation()`, retesting all of it, and risking the other branches. The design is not open for extension and not closed for modification. Using subclasses or strategies for facilities and discount rules would replace these branches with polymorphism.

## 6. High-level logic depends on concrete low-level details (Dependency Inversion)
The method hard-codes `System.out` for output, `new FileWriter("reservations.txt", true)` for persistence, a "Sending confirmation" `println` for notification, and `LocalDateTime.now()` for time. The business workflow cannot be reused with a database, a different notification channel, or a different display, and it cannot be tested in isolation, because each of these collaborators is built inside the method rather than supplied through an abstraction.

## 7. Model mixed with presentation
Calculating the total and printing the confirmation text happen in the same method. The business model (reservations and pricing) should not depend on a particular user interface (Riel: separate the model from the view). Changing the wording or format of the confirmation currently means editing the code that computes prices.

## 8. Pricing rules are hidden magic numbers in the workflow
The rates (50, 100, 250) and discount factors (0.50, 0.75) are embedded in the middle of the control flow, with no named concept for "rate" or "discount policy". The pricing policy has no home of its own, so it cannot be reused, reviewed, or changed independently.

## Summary
The root cause is that one stateful class concentrates five responsibilities, exposes its data, and uses type-code conditionals where domain objects and polymorphism belong. The proposed design in `design.md` separates these responsibilities.
