# Design Patterns Used

## **1. Factory Pattern**
- **Purpose**: To generate appropriate parking spot or vehicle types.
- **Usage**: Ensures that the correct type of parking spot or vehicle is created based on the input.

## **2. Strategy Pattern**
- **Purpose**: For calculating charges based on vehicle type and time.
- **Usage**: Allows flexibility in implementing different charging strategies for various vehicle types.

## **3. Singleton Pattern**
- **Purpose**: To ensure only one instance of the `ParkingLot` exists.
- **Usage**: Manages the parking lot as a single shared resource.

## **4. Observer Pattern**
- **Purpose**: For real-time updates to the `DisplayBoard`.
- **Usage**: Notifies the display board whenever there are changes in the parking lot status.