# Java Logging Framework - Feature Documentation

This logging framework is a custom, extensible system built from scratch in Java. Below are the requirements and features implemented in the order of development.

---

## 📝 Functional Requirements
1. **Log Levels**: Support for `DEBUG`, `INFO`, `WARN`, and `ERROR` levels with filtering based on the configured minimum level.
2. **Log Handlers**:
    - Console logging.
    - File logging with append mode.
    - Rotating file logging with size-based rotation.
    - Composite logging to multiple destinations.
3. **Formatting**:
    - Support for custom formatters.
    - Default timestamp-based formatter.
4. **Asynchronous Logging**:
    - Non-blocking logging using a background thread.
5. **Extensibility**:
    - Ability to add custom handlers and formatters.
6. **Thread Safety**:
    - Ensure thread-safe logging in multi-threaded environments.

---

## 📝 Non-Functional Requirements
1. **Performance**:
    - Minimal impact on application performance, especially with asynchronous logging.
2. **Scalability**:
    - Handle high-throughput logging in large-scale applications.
3. **Reliability**:
    - Ensure no log messages are lost, even during file rotations or crashes.
4. **Usability**:
    - Simple API for developers to integrate and configure.
5. **Portability**:
    - Platform-independent implementation using Java.
6. **Maintainability**:
    - Modular design to allow easy updates and enhancements.
7. **Security**:
    - Prevent unauthorized access to log files.
    - Avoid logging sensitive information unless explicitly configured.

---

## ✅ 1. Basic Logging with Levels
- Supports log levels: `DEBUG`, `INFO`, `WARN`, `ERROR`
- Messages are filtered based on the configured minimum log level

---

## ✅ 2. Log Formatter with Timestamps
- Implements a `Formatter` interface
- `TimestampFormatter` adds a `yyyy-MM-dd HH:mm:ss` formatted timestamp to each log message
- Output format:  


---

## ✅ 3. File Logging (FileHandler)
- `FileHandler` logs messages to a specified file (e.g., `app.log`)
- Appends new logs to the end of the file

---

## ✅ 4. CompositeHandler (Multi-Destination Logging)
- Logs messages to **multiple destinations** (e.g., Console and File) using `CompositeHandler`
- Combines multiple `LogHandler` implementations

---

## ✅ 5. Rotating File Logging (RotatingFileHandler)
- Automatically **rotates the log file** when it exceeds a defined size (e.g., 5KB)
- Old logs are renamed with a timestamp suffix:


---

## ✅ 6. Asynchronous Logging (AsyncHandler)
- Uses a background thread to log messages without blocking the main thread
- Employs a `LinkedBlockingQueue` to queue log messages
- Enhances performance in high-throughput applications

---

## ✅ Final Configuration Used in Main Application
- Logger uses:
- `CompositeHandler`: Console + Rotating File
- `AsyncHandler`: Wraps composite handler
- `TimestampFormatter`
- `LogLevel.DEBUG` as the minimum threshold

---

## 📂 Log Output Example


---

## 🛠️ Future Enhancements (Ideas)
- Log filters (e.g., tag or module-based filtering)
- JSON or XML format support
- External config file (e.g., `log.properties`)
- Integration with Logstash / Elasticsearch / Kibana (ELK stack)
- Async batching for optimized disk writes

---

# Design Patterns Used

## **Pattern** | **Usage**

- **Singleton**: `Logger` — single global instance.
- **Strategy**: `Formatter` interface — different formatting strategies like timestamp.
- **Factory (Manual)**: Allows plugging different `Handler` types.
- **Composite**: `CompositeHandler` — aggregate multiple handlers.
- **Decorator**: `AsyncHandler` — wraps any `LogHandler` with async behavior.

---



## ✅ UML Diagram


```angular2html
                     +-------------------+
                     |     LogLevel      |
                     +-------------------+
                     | + DEBUG           |
                     | + INFO            |
                     | + WARN            |
                     | + ERROR           |
                     +-------------------+

                            ▲
                            |
                            |
                     +-------------------+
                     |     Logger        | <-----------------------------+
                     +-------------------+                              |
                     | - config: LoggerConfig                            |
                     +-------------------+                              |
                     | + log(level, msg)                                 |
                     | + info(msg), debug(msg), warn(msg), error(msg)   |
                     +-------------------+                              |
                            |                                            |
                            |                                            |
                            v                                            |
                   +----------------------+            +---------------------------+
                   |     LoggerConfig     |<>----------|        Formatter          |
                   +----------------------+            +---------------------------+
                   | - level: LogLevel                ^|                            ^
                   | - handler: LogHandler             |                            |
                   | - formatter: Formatter           |                            |
                   +----------------------+           |                            |
                                                      |                            |
                          +----------------------+    |                     +-----------------------+
                          |   TimestampFormatter |<---+                     |       Formatter       |
                          +----------------------+                          +-----------------------+

                   +--------------------------+
                   |       LogHandler         |<---------------------------------------------+
                   +--------------------------+                                              |
                   | + log(msg: String)       |                                              |
                   +--------------------------+                                              |
                            ▲                                                               |
         +------------------+------------------+                  +------------------------+ |
         |                  |                  |                  |                        | |
 +---------------+  +------------------+  +----------------+  +-----------------+  +-------------------+
 |ConsoleHandler |  |  FileHandler     |  |RotatingFileHdlr|  |CompositeHandler|  |   AsyncHandler     |
 +---------------+  +------------------+  +----------------+  +-----------------+  +-------------------+
 | log(msg)      |  | log(msg to file) |  | auto-rotate     |  | log to many    |  | async via queue   |
 +---------------+  +------------------+  +----------------+  +-----------------+  +-------------------+

                                       +-----------------+
                                       |     Main        |
                                       +-----------------+
                                       | - creates Logger|
                                       | - logs messages |
                                       +-----------------+

```
