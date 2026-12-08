# Question 3 – Part B: Proposed Improved Design (CRC Cards)

Class: Reservation
Responsibilities:
- Represent one confirmed reservation: requester, facility, hours, total cost, and time processed
- Keep its own data private and valid (for example, hours must be positive)
- Provide its details to those who display or store it
Collaborators:
- Requester
- Facility

Class: Facility (abstract)
Responsibilities:
- Represent a reservable university facility with a name
- Declare that every facility can report its hourly rate
Collaborators:
- None

Class: Classroom
Responsibilities:
- Be a Facility with an hourly rate of 50.0
Collaborators:
- None

Class: ConferenceRoom
Responsibilities:
- Be a Facility with an hourly rate of 100.0
Collaborators:
- None

Class: Auditorium
Responsibilities:
- Be a Facility with an hourly rate of 250.0
Collaborators:
- None

Class: FacilityFactory
Responsibilities:
- Create the correct Facility for a facility type (CLASSROOM, CONFERENCE_ROOM, AUDITORIUM)
- Reject unsupported facility types with an "Unsupported facility type" error
Collaborators:
- Facility
- Classroom
- ConferenceRoom
- Auditorium

Class: Requester (abstract)
Responsibilities:
- Represent a person making a reservation: name and email address
- Declare that every requester can report the price multiplier that applies to them
Collaborators:
- None

Class: StudentRequester
Responsibilities:
- Be a Requester whose price multiplier is 0.50 (50% discount)
Collaborators:
- None

Class: FacultyRequester
Responsibilities:
- Be a Requester whose price multiplier is 0.75 (25% discount)
Collaborators:
- None

Class: GeneralRequester
Responsibilities:
- Be a Requester with no discount (multiplier 1.0), for requester types that have no special rate
Collaborators:
- None

Class: CostCalculator
Responsibilities:
- Own the pricing rule: hourly rate times hours, then the requester's multiplier
- Calculate a reservation's total cost from a facility, requester, and number of hours
Collaborators:
- Facility
- Requester

Class: ReservationService
Responsibilities:
- Coordinate processing one reservation request: build the Reservation, obtain its cost, save it, display the confirmation, and notify the requester
- Contain no pricing rules, storage details, or output formatting of its own
Collaborators:
- Reservation
- Facility
- Requester
- CostCalculator
- ReservationRepository
- ConfirmationPrinter
- ConfirmationNotifier

Class: ReservationRepository (interface)
Responsibilities:
- Define how a reservation is saved, independent of the storage technology
Collaborators:
- Reservation

Class: FileReservationRepository
Responsibilities:
- Implement ReservationRepository by appending a line (requester, facility, hours, total) to reservations.txt
Collaborators:
- Reservation

Class: ConfirmationPrinter
Responsibilities:
- Display the reservation confirmation (requester, facility, hours, total) and the time it was processed
- Own the wording and format of the confirmation output
Collaborators:
- Reservation

Class: ConfirmationNotifier (interface)
Responsibilities:
- Define how a requester is notified that a reservation is confirmed, independent of the channel
Collaborators:
- Reservation
- Requester

Class: EmailConfirmationNotifier
Responsibilities:
- Implement ConfirmationNotifier by sending the confirmation to the requester's email address
Collaborators:
- Reservation
- Requester
