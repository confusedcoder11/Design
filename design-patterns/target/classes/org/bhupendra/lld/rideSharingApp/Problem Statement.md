# Ride-Sharing Application Design

## **Problem Statement**

Design a ride-sharing application where **passengers can request rides**, and **drivers can be matched** to them based on proximity. The application should handle **different types of vehicles** (such as cars, bikes, luxury cars) and support **multiple fare calculation strategies**. The system must notify both passengers and drivers about **ride statuses** and calculate the fare based on the **type of ride** and **distance traveled**.

Your task is to design a **clean, maintainable, and scalable solution** using **SOLID principles** and appropriate **Design Patterns**. Follow the requirements carefully and ensure that your code adheres to **good software design practices**.

---

## **Constraints**

- The **ride-matching algorithm** must assign the **nearest driver** based on the distance between the passenger and driver.
- You must implement at least **three fare calculation strategies**:
    - **Standard**
    - **Shared**
    - **Luxury**
- The system should support **different vehicle types**:
    - **Car**
    - **Bike**
    - (With the option to extend for future vehicle types.)
- **Notifications** must be sent to both the passenger and driver as the ride progresses through different statuses:
    - **Pending**
    - **Ongoing**
    - **Completed**

---

## **Expected Deliverables**

1. **Explanation**:
    - How **SOLID principles** are applied.
    - Why certain **Design Patterns** (e.g., Strategy, Observer, Mediator) were used.

2. **Source Code**:
    - **Clean, modular, and maintainable code** for the ride-sharing application.

3. **Test Cases**:
    - To verify the correct functionality of:
        - **Ride-matching system**.
        - **Fare calculation**.
        - **Notification system**.

4. **Class Diagram**:
    - Showcasing how **classes and interfaces** are structured.
    - Including how **design patterns** are applied.

---

## **Hints for Solution**

Learners are expected to **try the code yourself** before watching videos/solution.

### **Functional Requirements**:

1. **Ride Request**:
    - **Passengers can request a ride** by providing their location and the desired destination.
    - The system should **calculate the distance** between the passenger’s location and the driver’s location.
    - The system must **assign the nearest available driver** to the passenger.

2. **Vehicle Types**:
    - The system should support **different vehicle types** (e.g., car, bike, luxury car).
    - Each vehicle type should have a **different base fare per kilometer**.

3. **Fare Calculation**:
    - The system should use **different fare strategies** (e.g., standard fare, shared fare, luxury fare).
    - The fare should be calculated based on the **distance traveled** and the **vehicle type**.

4. **Ride Status Notifications**:
    - Both the passenger and the driver should be **notified of ride statuses** (e.g., ride started, ride completed).
    - Use the **Observer Pattern** to notify users about ride status updates.

5. **Ride Matching**:
    - **Drivers should be assigned** to passengers based on proximity.
    - After a ride is completed, the driver becomes **available for new ride requests**.

---

### **Non-Functional Requirements**:

1. **Scalability**:
    - The design should allow the system to **easily add new types of vehicles** and **fare strategies** without modifying core functionality.

2. **Maintainability**:
    - Adhere to **SOLID principles** to ensure that the system is **easy to maintain and extend**.
    - Ensure that future features can be added with **minimal changes** to the existing codebase.

3. **Separation of Concerns**:
    - **Separate the logic** of fare calculation, ride matching, notifications, and user management into distinct components or classes.

4. **Extensibility**:
    - The system should be **extensible**. New vehicle types (e.g., electric scooters, vans) and new fare strategies (e.g., peak-hour pricing) should be **easily added** without modifying the core ride-matching logic.