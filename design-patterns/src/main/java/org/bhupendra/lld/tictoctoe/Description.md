# Problem Description

## ✅ Step 1: Problem Description

Design and implement a **Tic Tac Toe** game with the following requirements:

### **Functional Requirements**:
- Supports **2 players** (human vs human, human vs computer, computer vs computer).
- Allows **variable board sizes** (default 3x3).
- Detects **win**, **draw**, and **ongoing game states**.
- Clean **separation of concerns** (game logic, UI, player types).

### **Non-Functional Requirements**:
- **Extensible** (can support AI, larger boards, or multiplayer in the future).
- Clean, **maintainable architecture**.
- Use appropriate **design patterns**.

---

## ✅ Step 2: Design Patterns Used

| **Pattern**       | **Purpose**                                                                 |
|--------------------|-----------------------------------------------------------------------------|
| **Strategy**       | To define multiple move strategies (HumanInput, RandomBot, MinimaxBot).    |
| **Factory**        | To create different types of players dynamically.                          |
| **Model-View Separation (MVC-ish)** | Clean separation of logic and UI.                                         |
| **(Optional) Observer** | To allow UI components to subscribe to game state changes.                 |

---

## ✅ Step 3: UML Class Diagram
```
+-------------------+
|      Game         |      
+-------------------+
| - board: Board    |
| - players: List<Player> |
| - currentPlayer: int |
+-------------------+
| +start()          |
| +makeMove(x, y)   |
| +checkStatus()    |
+-------------------+

+-------------------+        +-------------------------+
|     Board         |<>------|       Cell             |
+-------------------+        +-------------------------+
| - size: int       |        | - x: int                |
| - grid: Cell[][]  |        | - y: int                |
| +markCell(x,y,Symbol)      | - symbol: Symbol        |
| +isFull()         |        +-------------------------+
| +hasWinner()      |
+-------------------+

+-------------------+<-------+-------------------------+
|    Player         |        |  HumanPlayer / BotPlayer|
+-------------------+        +-------------------------+
| - symbol: Symbol  |        | - strategy: MoveStrategy|
| +makeMove(Board)  |        +-------------------------+

+--------------------------+
|     MoveStrategy         |
+--------------------------+
| +getMove(Board): Move    |
+--------------------------+
▲
  -------------------
|    HumanInput    |
|    RandomBot     |
|    MinimaxBot    | <- (optional/extendable)
  -------------------

+------------------+
|    Move          |
+------------------+
| - x: int         |
| - y: int         |
+------------------+
```