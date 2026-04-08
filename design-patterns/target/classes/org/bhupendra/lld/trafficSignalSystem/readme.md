# Traffic Signal System Design

## 1. Requirements and Assumptions

We are designing a simplified traffic signal system for a single four-way intersection with the following constraints:

- Directions: North, South, East, West.
- Traffic flow pairing:
   - North/South traffic lights operate together.
   - East/West traffic lights operate together.
- Light logic:
   - When North/South is GREEN, East/West is RED, and vice versa.
- Light cycle: `GREEN -> YELLOW -> RED`.
- Timing management for each light color is essential.

---

## 2. Core Components (Class Design)

### **TrafficLight**
Represents a traffic light with a state and identifier.

### **LightColor (Enum)**
Represents the three possible states of a traffic light:
- RED
- YELLOW
- GREEN

### **IntersectionController**
Central controller managing the state and transitions of all traffic lights based on timing and direction logic.

### **TrafficSystem (Main Class)**
Initializes the system and starts the signal simulation.

---

## 3. Design Patterns Used

### **State Pattern**
- Relevant for managing behavior based on traffic light color.
- In this simplified model, we're using an enum.
- If future logic per state becomes complex, implement `RedState`, `GreenState`, etc.

### **Controller Pattern**
- `IntersectionController` handles centralized state transitions and decouples logic from individual lights.

---

## 4. UML Diagram (Text Representation)

```text
+-----------------------------+       controls        +------------------------+
|  IntersectionController     | --------------------> |    TrafficLight        |
+-----------------------------+                       +------------------------+
| - lights: Map<String,       |                       | - id: String           |
|      TrafficLight>          |                       | - currentColor:        |
| - currentGreenDirection:    |                       |      LightColor        |
|      String                 |                       +------------------------+
| - greenDuration: int        |                                ^
| - yellowDuration: int       |                                |
| + run(): void               |                                |
+-----------------------------+                                |
                                                                |
                                                     +------------------------+
                                                     |  <<enum>> LightColor   |
                                                     +------------------------+
                                                     | - RED                  |
                                                     | - YELLOW               |
                                                     | - GREEN                |
                                                     +------------------------+
