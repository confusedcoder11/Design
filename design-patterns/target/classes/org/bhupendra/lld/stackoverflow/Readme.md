| Type               | Description                                                            |
| ------------------ | ---------------------------------------------------------------------- |
| **Functional**     | Users can post questions and answers.                                  |
|                    | Users can upvote/downvote content.                                     |
|                    | Users can comment on questions and answers.                            |
|                    | Users can accept one answer per question.                              |
|                    | System tracks reputation changes based on actions.                     |
|                    | Tags can be used to categorize questions.                              |
| **Non-Functional** | The system should support concurrent users.                            |
|                    | Data consistency must be maintained for reputation and votes.          |
|                    | System should be scalable and modular for adding new features.         |
|                    | Low latency in interactions (voting, commenting).                      |
|                    | Secure and sanitized inputs to prevent misuse (e.g., XSS in comments). |


## Sequence Diagram

```User
 |
 |---> StackOverflowSystem.postQuestion(user, title, content, tags)
         |
         |---> new Question(user, title, content, tags)
         |         |
         |         --> initialize fields, create Tag objects
         |
         --> Question posted
 |
 |---> StackOverflowSystem.answerQuestion(user2, question, answerText)
         |
         |---> new Answer(user2, question, answerText)
         |         |
         |         --> initialize fields
         |
         |---> question.addAnswer(answer)
         |
         --> Answer added
 |
 |---> StackOverflowSystem.voteOnAnswer(user, answer, VoteType.UPVOTE)
         |
         |---> answer.vote(user, UPVOTE)
         |         |
         |         --> Vote created
         |         --> Answer author's reputation updated (+10)
         |
         --> Vote registered
 |
 |---> StackOverflowSystem.acceptAnswer(user, question, answer)
         |
         |---> question.acceptAnswer(answer)
         |         |
         |         --> answer.markAsAccepted()
         |         --> Answer author's reputation updated (+15)
         |
         --> Answer accepted
```
## UML Diagram

```+-----------------+
|      User       |
+-----------------+
| - id            |
| - name          |
| - reputation    |
+-----------------+
| + updateReputation() |
| + getReputation()    |
+-----------------+

+------------------+           +---------------------+
|    Question      |<--------->|       Tag           |
+------------------+           +---------------------+
| - id             |           | - name              |
| - title          |           +---------------------+
| - content        |
| - author         |<>---------+---------------------+
| - answers        |          ^ implements          ^
| - comments       |          |                     |
| - tags           |          |                     |
| - votes          |          |                     |
| - acceptedAnswer |          |                     |
+------------------+          |                     |
| + addAnswer()               |                     |
| + acceptAnswer()            |                     |
| + vote()                    |                     |
| + getVoteCount()            |                     |
| + addComment()              |                     |
+-----------------------------+                     |
                                                    |
+------------------+                                |
|     Answer       |<-------------------------------+
+------------------+
| - id             |
| - content        |
| - author         |
| - question       |
| - isAccepted     |
| - comments       |
| - votes          |
+------------------+
| + markAsAccepted()   |
| + vote()             |
| + getVoteCount()     |
| + addComment()       |
+----------------------+

+------------------+
|     Comment      |
+------------------+
| - id             |
| - content        |
| - author         |
| - creationDate   |
+------------------+

+------------------+
|      Vote        |
+------------------+
| - voter          |
| - type           |
+------------------+

+------------------+
|    VoteType      |
+------------------+
| + UPVOTE         |
| + DOWNVOTE       |
+------------------+

+------------------+        +------------------+
|   Votable (I)    |<-------| Question, Answer |
+------------------+        +------------------+

+---------------------+     +------------------+
| Commentable (I)     |<----| Question, Answer |
+---------------------+     +------------------+
```