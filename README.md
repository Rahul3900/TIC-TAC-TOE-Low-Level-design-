# Tic-Tac-Toe (Java Console Game)

A clean, fully playable two-player Tic-Tac-Toe game built in Java. Designed with solid Low-Level Design (LLD) principles — proper class separation, O(1) win detection, and robust input validation.

---

## Features

- Configurable board size (minimum 3×3)
- Two-player turn-based gameplay
- O(1) win detection using row, column, and diagonal counters
- Full input validation (non-integer input, out-of-bounds, occupied cells)
- Play again without restarting the program

---

## Project Structure

```
TIC_TAC_TOE/
├── Board.java        # Board state, move placement, win/draw detection
├── Game.java         # Game loop and turn management
├── GameStatus.java   # Enum: IN_PROGRESS, WIN, DRAW
├── Main.java         # Entry point, player setup, play-again loop
├── Move.java         # Encapsulates a player's move (row, col, player)
├── Player.java       # Player name and symbol
└── Symbol.java       # Enum: X, O
```

---

## How to Run

### Prerequisites
- Java 8 or higher
- Any terminal / IDE (IntelliJ, Eclipse, VS Code)

### Compile

```bash
javac *.java
```

### Run

```bash
java Main
```

---

## How to Play

1. Choose the board size (minimum 3)
2. Enter names for Player 1 (X) and Player 2 (O)
3. Players take turns entering row and column numbers (0-indexed)
4. First to complete a full row, column, or diagonal wins
5. If the board fills with no winner, the game is a draw
6. Choose to play again or exit after each game

### Example

```
Welcome to TIC-TAC-TOE game

Choose the size of the board:
3
Enter Player 1 name: Alice
Enter Player 2 name: Bob

GAME STARTED
Alice turn: Symbol: X
Enter row: 0
Enter column: 0

X - -
- - -
- - -

Bob turn: Symbol: O
Enter row: 1
Enter column: 1
...
```

---

## Design Highlights

### O(1) Win Detection
Instead of scanning the board after every move, the `Board` class maintains running counters for each row, column, diagonal, and anti-diagonal. A win is detected in constant time by comparing any counter to the board size.

### O(1) Draw Detection
A `moveCount` integer is incremented on each placement. A draw is detected when `moveCount == size * size` — no board scan needed.

### Clean Separation of Concerns

| Class | Responsibility |
|---|---|
| `Board` | State management, validation, win/draw logic |
| `Game` | Turn coordination, game loop |
| `Player` | Player identity and symbol |
| `Move` | Immutable move data transfer object |
| `Main` | Entry point, session management |

---

## Possible Extensions

- Add an AI player (minimax algorithm)
- Support more than 2 players with custom symbols
- Add a GUI (Swing or JavaFX)
- Track scores across multiple rounds

---

## License

MIT License — free to use and modify.
