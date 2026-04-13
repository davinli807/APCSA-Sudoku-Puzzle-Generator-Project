Sudoku Generator by Davin Li

Description
A Java console application that generates a valid solved 9x9 Sudoku puzzle and lets the user play through a puzzle version with numbers removed. The program first displays the fully solved board, then presents a puzzle with some cells replaced by dashes for the user to fill in.

When playing the puzzle, enter your move as: row col number (all 1–9), for example:
   Your move: 1 6 7

Type 0 0 0 to quit and reveal the solution

How the Board is Generated
The board is built in two steps. First, the three diagonal 3x3 boxes are filled with a random shuffle of digits 1–9. Because diagonal boxes share no rows or columns with each other, they can be filled independently without any conflict checking. Once those are placed, a recursive backtracking algorithm fills in every remaining empty cell. It tries digits 1 through 9 in each cell, checks if the digit is valid using the check() method, and if it gets stuck it resets the cell and tries a different digit. This continues until the entire board is complete. Since no two runs produce the same diagonal boxes, a different valid board is generated every time the program runs.

Files Included
SudokuGenerator.java — the main Java source code file containing all methods for generation, puzzle setup, and gameplay
README.md — this file
DesignDocument.pdf — design document describing the program structure, data structures, algorithm, and testing