# ✅ Functional Requirements

| Category         | Requirement                                                             |
|------------------|-------------------------------------------------------------------------|
| Registration      | Users can register with name, email, and password                      |
| Authentication    | Secure login and logout                                                |
| Profile           | View and update profile (bio, picture, interests)                      |
| Friend System     | Send, accept, decline friend requests                                  |
| Friend List       | View list of friends                                                   |
| Post Creation     | Create posts with text, images, or video URLs                          |
| Post Visibility   | Set visibility to PUBLIC / FRIENDS_ONLY / PRIVATE                      |
| Newsfeed          | View own and friends' posts, sorted by timestamp                       |
| Likes             | Like posts; view who liked                                             |
| Comments          | Comment on posts; view all comments                                    |
| Notifications     | Receive notifications for likes, comments, mentions, and friend activities |
| Notification View | View all past notifications                                            |

# 🚀 Non-Functional Requirements

| Category       | Requirement                                                        |
|----------------|--------------------------------------------------------------------|
| Scalability     | Handle millions of users and posts                                 |
| Performance     | Fast access to user data, feed, and notifications                  |
| Security        | Secure access control and password protection                      |
| Concurrency     | Thread-safe with ConcurrentHashMap / CopyOnWriteArrayList          |
| Maintainability | Modular and service-based architecture                             |
| Extensibility   | Easy to add features like messaging, groups                        |
| Testability     | Easy testing via service layers and Main.java demo                 |

# 🧱 Entities

| Entity         | Attributes                                                                 |
|----------------|---------------------------------------------------------------------------|
| User           | userId, name, email, password, profilePic, bio, friends, posts            |
| Post           | postId, userId, content, media (image/video), visibility, timestamp, likes, comments |
| Comment        | commentId, userId, postId, content, timestamp                             |
| Notification   | notificationId, userId, type, content, timestamp                          |
| FriendRequest  | requestId, senderId, receiverId, status, timestamp                        |

# 🧩 Enumerations

| Enum               | Values                                               |
|--------------------|------------------------------------------------------|
| NotificationType   | FRIEND_REQUEST, FRIEND_ACCEPTED, LIKE, COMMENT, MENTION |
| PostVisibility     | PUBLIC, FRIENDS_ONLY, PRIVATE                         |

# 🔧 Service Classes

| Service                   | Responsibility                                      |
|---------------------------|-----------------------------------------------------|
| SocialNetworkingService   | Singleton manager that holds all services           |
| AuthenticationService     | Handles user registration and login                 |
| FriendService             | Manages friend requests and relationships           |
| PostService               | Creates and manages posts                           |
| LikeService               | Handles likes on posts                              |
| CommentService            | Adds comments to posts                              |
| NotificationService       | Sends and stores notifications                      |
| FeedService               | Generates personalized newsfeed based on friends and post visibility |

# 🧪 Features Checklist

| Feature                     | Status |
|-----------------------------|--------|
| User registration           | ✅      |
| Login                       | ✅      |
| Profile update              | ✅      |
| Friend request & response   | ✅      |
| View friend list            | ✅      |
| Post creation (text, media) | ✅      |
| Set post visibility         | ✅      |
| Newsfeed generation         | ✅      |
| Like posts                  | ✅      |
| Comment on posts            | ✅      |
| Notifications for user actions | ✅  |
| View notification history   | ✅      |
| Concurrency-safe design     | ✅      |
| Modular service-based structure | ✅ |
| Extendable to messaging/groups | ✅  |




# UML Diagram

```css
+----------------------------------------------------+
|                   User                             |
+----------------------------------------------------+
| - userId: String                                   |
| - name: String                                     |
| - email: String                                    |
| - encryptedPassword: String                        |
| - profilePicture: String                           |
| - bio: String                                      |
| - interests: List<String>                          |
| - friends: List<User>                              |
| - posts: List<Post>                                |
+----------------------------------------------------+
| + addFriend(friend: User): void                    |
| + addPost(post: Post): void                        |
+----------------------------------------------------+

   |
   | 1 --- * (has many)
   v

+----------------------------------------------------+
|                   Post                             |
+----------------------------------------------------+
| - postId: String                                   |
| - userId: String                                   |
| - content: String                                  |
| - visibility: PostVisibility                      |
| - timestamp: Date                                 |
| - likes: List<Like>                                |
| - comments: List<Comment>                          |
+----------------------------------------------------+

   |
   | 1 --- * (has many)
   v

+----------------------+        +----------------------+
|        Like          |        |       Comment         |
+----------------------+        +----------------------+
| - likeId: String      |        | - commentId: String    |
| - userId: String      |        | - userId: String       |
| - timestamp: Date     |        | - content: String      |
|                      |        | - timestamp: Date     |
+----------------------+        +----------------------+

---
+----------------------------------------------------+
|                FriendRequest                        |
+----------------------------------------------------+
| - requestId: String                                |
| - senderId: String                                 |
| - receiverId: String                               |
| - status: FriendRequestStatus                      |
| - timestamp: Date                                 |
+----------------------------------------------------+

---
+----------------------------------------------------+
|                Notification                         |
+----------------------------------------------------+
| - notificationId: String                           |
| - userId: String                                   |
| - type: NotificationType                           |
| - content: String                                  |
| - timestamp: Date                                 |
+----------------------------------------------------+

---
                (Services Layer)
---
+----------------------------------------------------+
|                AuthenticationService               |
+----------------------------------------------------+
| - usersByEmail: Map<String, User>                   |
| + registerUser(user: User): boolean                 |
| + login(email: String, password: String): User      |
| + getUserByEmail(email: String): User               |
+----------------------------------------------------+

+----------------------------------------------------+
|                  FriendService                     |
+----------------------------------------------------+
| - friendRequests: Map<String, FriendRequest>        |
| + sendFriendRequest(sender: User, receiver: User)   |
| + respondToFriendRequest(request, accept, sender, receiver) |
+----------------------------------------------------+

+----------------------------------------------------+
|                  PostService                       |
+----------------------------------------------------+
| + createPost(user: User, content: String, visibility: PostVisibility): Post |
+----------------------------------------------------+

+----------------------------------------------------+
|                  FeedService                       |
+----------------------------------------------------+
| + getNewsFeed(user: User): List<Post>               |
+----------------------------------------------------+

+----------------------------------------------------+
|                  LikeService                       |
+----------------------------------------------------+
| + likePost(post: Post, userId: String): void        |
+----------------------------------------------------+

+----------------------------------------------------+
|                 CommentService                     |
+----------------------------------------------------+
| + commentOnPost(post: Post, userId: String, content: String): void |
+----------------------------------------------------+

+----------------------------------------------------+
|               NotificationService                  |
+----------------------------------------------------+
| - notifications: Map<String, List<Notification>>   |
| + sendNotification(userId: String, type: NotificationType, content: String): void |
| + getNotifications(userId: String): List<Notification> |
+----------------------------------------------------+

---
+----------------------------------------------------+
|            SocialNetworkingService (Singleton)     |
+----------------------------------------------------+
| - authenticationService: AuthenticationService     |
| - friendService: FriendService                     |
| - postService: PostService                         |
| - feedService: FeedService                         |
| - notificationService: NotificationService         |
| - likeService: LikeService                         |
| - commentService: CommentService                   |
| + getInstance(): SocialNetworkingService           |
| + getters for services                             |
+----------------------------------------------------+


```