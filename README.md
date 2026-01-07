# Simple Tic Tac Toe (Java)

This is a small console Tic Tac Toe game written in Java. It supports:
- Two-player (local hotseat) mode.
- Single-player mode vs computer (AI uses Minimax for optimal play).

## Project layout
- src/tictactoe/Main.java — main program and input loop
- src/tictactoe/Board.java — board logic (moves, winner detection, printing)
- src/tictactoe/AI.java — Minimax-based AI

## Requirements
- Java 8 or newer (tested with Java 11+)

## Build and run

From the project root:

1. Compile:
```
javac -d out src/tictactoe/*.java
```

2. Run:
```
java -cp out tictactoe.Main
```

Alternative (single-line compile & run):
```
javac -d out src/tictactoe/*.java && java -cp out tictactoe.Main
```

## How to play
- The board positions map to numbers 1–9 like this:
```
1 | 2 | 3
4 | 5 | 6
7 | 8 | 9
```
- In single-player mode you can choose X (first) or O (second). The AI will play optimally.
- Input moves by typing the number of the cell and pressing Enter.

## Notes & possible improvements
- The AI uses Minimax which plays optimally; it will never lose.
- Improvements you might add:
  - GUI (Swing/JavaFX)
  - Networked multiplayer
  - Difficulty levels (introduce randomness or depth limits)

Enjoy!
