# Parking System Design

## Step 1: Requirements

### Functional Requirements:
- **A parking lot can have multiple levels.**
- **Each level has multiple parking spots.**
- **Parking spots can be of different types:**
  - **Compact**
  - **Large**
  - **Handicapped**
  - **Motorcycle**
- **Vehicles can be of different types:**
  - **Car**
  - **Truck**
  - **Motorcycle**
  - **Electric**
  - **Handicapped**
- **The system should allow vehicles to:**
  - **Enter the parking lot**
  - **Park if space is available**
  - **Exit the parking lot**
- **The system should calculate parking charges.**
- **Admins can:**
  - **Add or remove parking spots.**
- **Real-time status:**
  - **Available slots per level/type.**

### Non-functional Requirements:
- **Scalable**: Can support multiple lots/levels.
- **Thread-safe**: Multiple vehicles entering/exiting simultaneously.


```+-----------------+
|    ParkingLot   |<---------------------+
+-----------------+                      |
| - levels: List<Level>                  |
| - entrances, exits                     |
+-----------------+                      |
| + parkVehicle()                        |
| + exitVehicle()                        |
+-----------------+                      |
|                              |
v                              |
+------------------+       +----------------------+
|      Level       |------>|     DisplayBoard     |
+------------------+       +----------------------+
| - spots: List<ParkingSpot>                       |
+------------------+                               |
| + getFreeSpot()                                  |
+------------------+                               |
|                                         |
v                                         |
+------------------+                               |
|   ParkingSpot    |<--------------------------+   |
+------------------+                           |   |
| - spotType       |                           |   |
| - isFree         |                           |   |
+------------------+                           |   |
|   |
+------------------+                           |   |
|     Vehicle      |<---------------------+    |   |
+------------------+                      |    |   |
| - licenseNumber  |                      |    |   |
+------------------+                      |    |   |
|    |   |
+-----------------+    |   |
| ParkingTicket        |   |
+----------------------+   |
```