
## Entity

| Class/Interface    | Type       | Description                                                                 |
| ------------------ | ---------- | --------------------------------------------------------------------------- |
| `Job`              | Interface  | Base interface for all jobs; contains `execute()` method                    |
| `HttpJob`          | Class      | Concrete implementation of `Job` that triggers an HTTP call                 |
| `ScheduledJob`     | Class      | Contains metadata for a job, including time, recurrence, and retry attempts |
| `SchedulerService` | Service    | Public-facing service to schedule/cancel jobs                               |
| `Dispatcher`       | Component  | Continuously polls and dispatches due jobs to executor                      |
| `ExecutorService`  | Component  | Executes jobs, handles retry & recurrence                                   |
| `RetryPolicy`      | Class      | Defines retry logic (max attempts, delay strategy)                          |
| `JobRepository`    | Repository | In-memory store (can be backed by DB/Redis) for storing jobs                |

| From               | To                | Relationship / Usage Description                        |
| ------------------ | ----------------- | ------------------------------------------------------- |
| `SchedulerService` | `JobRepository`   | Saves and removes job metadata                          |
| `SchedulerService` | `ScheduledJob`    | Creates new `ScheduledJob` instances                    |
| `Dispatcher`       | `JobRepository`   | Polls jobs ready for execution                          |
| `Dispatcher`       | `ExecutorService` | Dispatches eligible jobs                                |
| `ExecutorService`  | `Job`             | Invokes `execute()`                                     |
| `ExecutorService`  | `RetryPolicy`     | Checks whether retry is allowed and computes next delay |
| `ExecutorService`  | `ScheduledJob`    | Reschedules if recurring or retryable                   |
| `HttpJob`          | `Job`             | Inherits and implements `execute()`                     |


## UML Diagram
```             +----------------------+
             |   SchedulerService   |
             +----------------------+
             | + scheduleJob(...)   |
             | + cancelJob(...)     |
             +----------+-----------+
                        |
                        v
             +----------------------+
             |    JobRepository     |
             +----------------------+
             | + save(job)          |
             | + delete(jobId)      |
             | + get(jobId)         |
             | + findAll()          |
             +----------+-----------+
                        |
                        v
             +----------------------+
             |    ScheduledJob      |
             +----------------------+
             | - jobId              |
             | - job: Job           |
             | - scheduledTime      |
             | - attempts           |
             | - recurring          |
             | - intervalSeconds    |
             | + reschedule()       |
             +----------------------+

            <<interface>>
             +----------------------+
             |        Job           |
             +----------------------+
             | + execute()          |
             +----------+-----------+
                        ^ 
        +---------------------------+
        |         HttpJob           |
        +---------------------------+

             +----------------------+
             |    Dispatcher        |
             +----------------------+
             | + startPolling()     |
             +----------+-----------+
                        |
                        v
             +----------------------+
             |   ExecutorService    |
             +----------------------+
             | + execute(job)       |
             +----------+-----------+
                        |
                        v
             +----------------------+
             |     RetryPolicy      |
             +----------------------+
             | + shouldRetry()      |
             | + nextDelay()        |
             +----------------------+
```