# Question 3 – Part C: Justification of the Proposed Design

The proposed CRC cards address each deficiency listed in `evaluation.md` and preserve the original behavior: the same rates and discounts, the same confirmation content, a saved record, a notification, and rejection of unsupported facility types.

**God class → single-purpose classes (deficiency 1).** The one `ReservationProcessor` method is split by responsibility: `CostCalculator` prices, `ReservationRepository`/`FileReservationRepository` saves, `ConfirmationPrinter` displays, `ConfirmationNotifier`/`EmailConfirmationNotifier` notifies, and `ReservationService` only coordinates these steps. Each class now has one reason to change. A change to the storage file format touches only `FileReservationRepository`.

**Public data → encapsulated objects (deficiency 2).** The six public fields become private data in `Reservation` (hours, total, time, and its requester and facility) and in `Requester` (name, email). Each object validates its own state, so no outside code can put a reservation into an invalid state.

**Missing abstractions → domain classes (deficiency 3).** `Reservation`, `Facility`, and `Requester` now exist as real classes. A reservation is a record of one booking, and `ReservationService` is a stateless coordinator, so one service can process many reservations without the old problem of one object holding one reservation's data.

**Data and behavior together (deficiency 4).** The hourly rate now lives in each `Facility` subclass (`Classroom` 50.0, `ConferenceRoom` 100.0, `Auditorium` 250.0), and the discount lives in each `Requester` subclass (`StudentRequester` 0.50, `FacultyRequester` 0.75, `GeneralRequester` 1.0). `CostCalculator` combines them as before: rate times hours, then the requester's multiplier.

**Polymorphism replaces conditionals; Open/Closed (deficiency 5).** The `if / else` chains on `facilityType` and `requesterType` disappear. Adding a laboratory means adding a new `Facility` subclass; adding a staff discount means adding a new `Requester` subclass. `CostCalculator` and `ReservationService` do not change. The only remaining mapping from a type name to a class is isolated in `FacilityFactory`, which also preserves the original "Unsupported facility type" rejection.

**Dependencies on abstractions (deficiency 6).** `ReservationService` depends on the `ReservationRepository` and `ConfirmationNotifier` interfaces, not on `FileWriter` or `System.out`. Switching to a database or to text-message notification means adding a new implementing class, and tests can supply simple fake implementations.

**Model separated from presentation (deficiency 7).** `ConfirmationPrinter` owns the confirmation wording and format. Pricing (`CostCalculator`) and the domain objects know nothing about how results are displayed, so the output can change without touching business rules.

**Pricing policy has a home (deficiency 8).** The magic numbers are no longer buried in the workflow: rates sit in the facility classes that own them, discounts in the requester classes that own them, and the combining rule in `CostCalculator`.

Together, these changes keep the original functionality while making each class smaller, easier to test, and easier to extend without editing working code.
