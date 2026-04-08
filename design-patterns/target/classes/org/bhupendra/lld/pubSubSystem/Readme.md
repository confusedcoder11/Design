# 📋 1. Functional Requirements

| # | Requirement |
|---|-------------|
| 1 | Publisher should be able to publish a message to a topic. |
| 2 | Publisher should be able to publish a batch of messages to a topic. |
| 3 | Subscriber should be able to subscribe to a topic. |
| 4 | Subscriber should be able to unsubscribe from a topic. |
| 5 | Subscribers should automatically receive messages for the topics they are subscribed to. |
| 6 | Messages should be delivered in real-time (asynchronously). |
| 7 | The system should allow multiple publishers and subscribers concurrently. |
| 8 | If message delivery to a subscriber fails, the system should retry delivery (at least once). |
| 9 | Topics can be created with a priority (HIGH, MEDIUM, LOW). |
| 10 | The system should allow graceful shutdown (stop accepting new tasks and shutdown cleanly). |

# 🚫 2. Non-Functional Requirements

| # | Non-Functional Requirement |
|---|-----------------------------|
| 1 | The system must be thread-safe to handle concurrent publishing and subscribing. |
| 2 | The system should be scalable for a large number of topics and subscribers. |
| 3 | Low latency for message delivery. |
| 4 | Use efficient concurrency handling (ExecutorService, ConcurrentHashMap). |
| 5 | Should log or handle delivery failures gracefully. |
| 6 | System should be extensible for future features (like delayed delivery, filtering). |

# 📦 3. Entities

| Entity | Description |
|--------|-------------|
| Message | A simple data holder that contains the content of a message. |
| Topic | A container for subscribers and metadata (topic name, priority). |
| Subscriber | An interface that defines the behavior when a message is received. |
| PrintSubscriber | A concrete class implementing Subscriber, printing messages. |
| Publisher | A class responsible for publishing messages or batch of messages to a topic. |
| PubSubSystem | The core manager that handles topics, subscribers, and publishing logic. |
| Priority (Enum) | An enumeration to define topic priority levels (HIGH, MEDIUM, LOW). |

# 🏗 4. Class Table

| Class/Interface | Fields | Methods |
|-----------------|--------|---------|
| Message | - content: String | + getContent(): String |
| Priority (Enum) | (HIGH, MEDIUM, LOW) | (None) |
| Subscriber (Interface) | (None) | + onMessage(Message): void |
| PrintSubscriber | - name: String | + onMessage(Message): void |
| Topic | - name: String <br> - priority: Priority <br> - subscribers: Set<Subscriber> | + addSubscriber(Subscriber): void <br> + removeSubscriber(Subscriber): void <br> + getSubscribers(): Set<Subscriber> <br> + getName(): String <br> + getPriority(): Priority |
| Publisher | - pubSubSystem: PubSubSystem | + publish(String, Message): void <br> + publishBatch(String, List<Message>): void |
| PubSubSystem | - topics: ConcurrentHashMap<String, Topic> <br> - executor: ExecutorService | + createTopic(String, Priority): Topic <br> + subscribe(String, Subscriber): void <br> + unsubscribe(String, Subscriber): void <br> + publish(String, Message): void <br> + publishBatch(String, List<Message>): void <br> + shutdown(): void |

# 🔵 Why are we using `CopyOnWriteArraySet` for subscribers in the `Topic` class?

Because it gives **thread-safe**, **non-blocking**, **iteration-safe** behavior — exactly what a Pub-Sub system needs.

## 📋 Detailed Reasons

| Reason | Explanation |
| :--- | :--- |
| **1. Thread-Safe Add/Remove** | In a Pub-Sub system, multiple threads can add or remove subscribers (subscribe/unsubscribe) while publishing messages at the same time. `CopyOnWriteArraySet` handles this safely without external locks. |
| **2. Safe Iteration during Publishing** | When a publisher sends a message, it iterates over all subscribers. If you use a normal `HashSet`, concurrent modification will cause `ConcurrentModificationException`. But `CopyOnWriteArraySet` creates a copy of the array during write operations, so reads and iterations are always safe and consistent. |
| **3. Rare Writes, Frequent Reads** | In pub-sub systems:<br>- Adding/removing subscribers is **rare** compared to<br>- Publishing/reading messages which is **very frequent**.<br><br>`CopyOnWriteArraySet` is optimized exactly for this pattern: fast read, safe write. |
| **4. No Need for Manual Locking** | You don't have to manually use `synchronized` blocks or `ReentrantLock`, reducing code complexity and the chance of deadlocks. |
| **5. Performance Benefit for Reads** | Since reads do not lock, multiple threads can deliver messages to subscribers very fast without blocking each other. |

## 🛠️ How `CopyOnWriteArraySet` Works Internally

- Under the hood, it wraps a `CopyOnWriteArrayList`.
- When you **add** or **remove** a subscriber:
    - It makes a **new copy** of the list.
- So the original list being read by publishers is **untouched**.
- When you **iterate** (for publishing), it’s always over a **stable snapshot** — no risk of concurrent modification.


# 5. UML Diagram

```angular2html
+--------------------+
|      Message       |
+--------------------+
| - content: String  |
+--------------------+
| + getContent(): String |
+--------------------+

+--------------------+
|      Priority      |
+--------------------+
| <<enum>>           |
| HIGH, MEDIUM, LOW  |
+--------------------+

+--------------------------+
|      Subscriber          |
+--------------------------+
| <<interface>>            |
| + onMessage(Message): void |
+--------------------------+

         ▲
         |
+--------------------------+
|     PrintSubscriber      |
+--------------------------+
| - name: String           |
+--------------------------+
| + onMessage(Message): void |
+--------------------------+

+--------------------------+
|        Topic             |
+--------------------------+
| - name: String           |
| - priority: Priority     |
| - subscribers: Set<Subscriber> |
+--------------------------+
| + addSubscriber(Subscriber): void |
| + removeSubscriber(Subscriber): void |
| + getSubscribers(): Set<Subscriber> |
| + getName(): String       |
| + getPriority(): Priority |
+--------------------------+

+------------------------------+
|         PubSubSystem         |
+------------------------------+
| - topics: ConcurrentHashMap<String, Topic> |
| - executor: ExecutorService |
+------------------------------+
| + createTopic(String, Priority): Topic |
| + subscribe(String, Subscriber): void |
| + unsubscribe(String, Subscriber): void |
| + publish(String, Message): void |
| + publishBatch(String, List<Message>): void |
| + shutdown(): void |
+------------------------------+

+------------------------------+
|         Publisher            |
+------------------------------+
| - pubSubSystem: PubSubSystem |
+------------------------------+
| + publish(String, Message): void |
| + publishBatch(String, List<Message>): void |
+------------------------------+


```