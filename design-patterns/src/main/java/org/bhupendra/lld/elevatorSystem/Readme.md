# Elevator System - Requirements and Design Overview

## ✅ Functional Requirements

| #   | Functional Requirement                                                |
|-----|------------------------------------------------------------------------|
| F1  | System must allow users to request an elevator to a floor             |
| F2  | System must assign the most optimal elevator to the request           |
| F3  | Elevators must move between floors based on pending requests          |
| F4  | Elevator must open and close doors at source and destination floors   |
| F5  | Elevator must maintain and update direction and state                 |
| F6  | System must support multiple simultaneous elevator requests           |

## ✅ Non-Functional Requirements

| #   | Non-Functional Requirement                                            |
|-----|------------------------------------------------------------------------|
| N1  | Elevator response time should be minimal                              |
| N2  | System should support real-time processing with concurrent requests   |
| N3  | System must be extensible to support additional elevators or features |
| N4  | Elevator system must be fault-tolerant (e.g., handle thread failures) |
| N5  | Code should be modular and maintainable                               |

## ✅ Core Entities

| Entity          | Description                                                  |
|-----------------|--------------------------------------------------------------|
| Elevator        | Represents an individual elevator, handles state & movement |
| ElevatorController | Manages multiple elevators and assigns requests          |
| Request         | Represents a floor-to-floor movement request                 |
| Direction       | Enum to represent UP, DOWN, IDLE states                      |

## ✅ Classes

| Class                | Responsibility                                                                 |
|----------------------|---------------------------------------------------------------------------------|
| `Elevator`           | Handles moving, processing requests, updating direction and current floor       |
| `ElevatorController` | Receives and delegates requests to appropriate elevators                        |
| `Request`            | Holds source and destination floor information                                  |
| `Direction` (enum)   | Enum to define elevator travel direction (UP, DOWN, IDLE)                        |



## Sequence Diagram

```User
 |
 |---> ElevatorController.requestElevator(sourceFloor, destinationFloor)
         |
         |---> findOptimalElevator(sourceFloor, destinationFloor)
         |         |
         |         |---> Check each elevator’s direction and current floor
         |         |
         |         --> returns optimalElevator
         |
         |---> optimalElevator.addRequest(Request)
         
// In parallel: Elevator thread processes request
Elevator (Thread)
 |
 |---> processNextRequest()
         |
         |---> moveToFloor(request.sourceFloor)
         |
         |---> openDoor()
         |
         |---> closeDoor()
         |
         |---> moveToFloor(request.destinationFloor)
         |
         |---> openDoor()
         |
         |---> closeDoor()
         |
         --> Direction set to IDLE
User
 |
 |---> ElevatorController.requestElevator(sourceFloor, destinationFloor)
         |
         |---> findOptimalElevator(sourceFloor, destinationFloor)
         |         |
         |         |---> Check each elevator’s direction and current floor
         |         |
         |         --> returns optimalElevator
         |
         |---> optimalElevator.addRequest(Request)
         
// In parallel: Elevator thread processes request
Elevator (Thread)
 |
 |---> processNextRequest()
         |
         |---> moveToFloor(request.sourceFloor)
         |
         |---> openDoor()
         |
         |---> closeDoor()
         |
         |---> moveToFloor(request.destinationFloor)
         |
         |---> openDoor()
         |
         |---> closeDoor()
         |
         --> Direction set to IDLE
```

## UML Diagram

```+------------------------+
|       Direction        |
+------------------------+
| +UP                   |
| +DOWN                 |
| +IDLE                 |
+------------------------+

+------------------------+
|        Request         |
+------------------------+
| - sourceFloor: int     |
| - destinationFloor: int|
+------------------------+
| +getDirection(): Direction |
+------------------------+

+------------------------+
|       Elevator         |
+------------------------+
| - id: int              |
| - capacity: int        |
| - currentFloor: int    |
| - direction: Direction |
| - requests: List<Request>|
+------------------------+
| +addRequest(Request)   |
| +run()                 |
| +getCurrentFloor()     |
| +getDirection()        |
+------------------------+

+------------------------+
|   ElevatorController   |
+------------------------+
| - elevators: List<Elevator> |
+------------------------+
| +requestElevator(int, int) |
| -findOptimalElevator()     |
+------------------------+
```