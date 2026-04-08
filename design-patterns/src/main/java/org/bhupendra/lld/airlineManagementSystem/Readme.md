# Airline Management System

## Functional Requirements
| ID | Requirement | Description |
|----|-------------|-------------|
| FR1 | Flight Management | Add, update, view flight details |
| FR2 | Aircraft Management | Define aircraft with seats |
| FR3 | Seat Management | Track seat assignments |
| FR4 | Passenger Management | CRUD operations for passengers |
| FR5 | Booking Management | Book flights and assign seats |
| FR6 | Payment Processing | Process and validate payments |
| FR7 | View Booking Status | View bookings and seat status |

## Non-Functional Requirements
| ID | Requirement | Description |
|----|-------------|-------------|
| NFR1 | Performance | Booking in < 2 seconds |
| NFR2 | Scalability | Handle thousands of passengers |
| NFR3 | Modularity | Decoupled components |
| NFR4 | Extensibility | Easy feature additions |
| NFR5 | Reliability | No data loss |

## Classes & Entity

| **Class**               | **Responsibility**                                                   |
| ----------------------- | -------------------------------------------------------------------- |
| AirlineManagementSystem | Entry point to manage flights, passengers, bookings, and payments    |
| Flight                  | Represents a flight; holds aircraft, schedule, route info, and seats |
| Aircraft                | Holds aircraft model and total seat list                             |
| Seat                    | Represents a seat (number, class, availability)                      |
| Passenger               | User object with ID, name, contact                                   |
| Booking                 | Contains details of flight, passenger, seat, and payment info        |
| Payment                 | Represents a payment transaction                                     |
| PaymentProcessor        | Validates and processes payment                                      |


## Sequence Diagram
```User
 |
 |---> AirlineManagementSystem.bookFlight(passenger, flight, seat, payment)
         |
         |---> flight.getAvailableSeats()
         |
         |---> PaymentProcessor.validate(payment)
         |         |
         |         --> returns true/false
         |
         |---> seat.markAsBooked()
         |
         |---> create Booking(passenger, flight, seat, payment)
         |
         --> Booking Confirmed
```
## UML Diagram
```+----------------------------+
| AirlineManagementSystem   |
+----------------------------+
| - flights: List<Flight>    |
| - passengers: List<Passenger> |
| - bookings: List<Booking>  |
| - paymentProcessor: PaymentProcessor |
+----------------------------+
| + addFlight(f: Flight)     |
| + addPassenger(p: Passenger) |
| + bookFlight(p, f, s, pay) |
| + getAvailableSeats(f)     |
+----------------------------+

+---------------------+          +----------------+
| Flight              |<>--------| Aircraft       |
+---------------------+          +----------------+
| - flightNumber      |          | - model        |
| - source            |          | - seats        |
| - destination       |          +----------------+
| - schedule          |
| - seats             |
+---------------------+

+-----------------+             +------------------+
| Passenger       |             | Seat             |
+-----------------+             +------------------+
| - id            |             | - seatNumber     |
| - name          |             | - seatClass      |
| - contactInfo   |             | - isAvailable    |
+-----------------+             +------------------+

+-------------------------+     +---------------------+
| Booking                 |     | Payment             |
+-------------------------+     +---------------------+
| - id                    |     | - id                |
| - passenger             |     | - amount            |
| - flight                |     | - method            |
| - seat                  |     | - status            |
| - payment               |     +---------------------+
+-------------------------+

+----------------------------+
| PaymentProcessor           |
+----------------------------+
| + process(p: Payment)      |
| + validate(p: Payment)     |
+----------------------------+
```