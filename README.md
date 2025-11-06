# Tic Tac Toe Game (Java)

This is a simple console-based Tic Tac Toe game written in Java.  
Two players (`X` and `O`) take turns entering row and column positions to place their mark on a 3×3 grid.  
The game ends when one player wins or the board is full.

---

## ✅ How the Game Works

- The board is a 3×3 grid stored in a 2D array
- Player `X` starts first
- Players enter row and column values (0, 1, or 2)
- If the spot is empty, the move is accepted
- The game checks rows, columns, and diagonals for a win
- If a player wins, the game prints a winning message
- If a move is invalid, player is asked to try again

---

## ✅ Example Output
1. |  |  |
   |  |  |
   |  |  |
   player X enter : 1
   4
2.   |  |  |
   X |  |  |
     |  |  |
    player O enter : 2
    1
4.  |  |  |
  X |  |  |
    |O |  |
player X enter :
5.player X has won
  X |O |  |
    |X |  |
    |O |X |


---

## ✅ Features

✅ Simple and easy to understand  
✅ Uses arrays, loops, conditions, and methods  
✅ Detects wins in rows, columns, and diagonals  
✅ Prevents overwriting a filled cell  

---

## ✅ How to Run

1. Install Java (JDK 8 or later)
2. Save the code as `Tic_Tac_Toe.java`
3. Compile:`javac Tic_Tac_Toe.java`
4. Run:`java Tic_Tac_Toe.java`

