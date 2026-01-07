package tictactoe;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private final char[] cells;

    public Board() {
        this.cells = new char[9];
        for (int i = 0; i < 9; i++) cells[i] = ' ';
    }

    public Board(Board other) {
        this.cells = other.cells.clone();
    }

    public boolean makeMove(int index, char mark) {
        if (index < 0 || index >= 9) return false;
        if (cells[index] != ' ') return false;
        cells[index] = mark;
        return true;
    }

    public boolean isFull() {
        for (char c : cells) if (c == ' ') return false;
        return true;
    }

    public char getCell(int index) {
        if (index < 0 || index >= 9) return ' ';
        return cells[index];
    }

    public List<Integer> availableMoves() {
        List<Integer> moves = new ArrayList<>();
        for (int i = 0; i < 9; i++) if (cells[i] == ' ') moves.add(i);
        return moves;
    }

    public char checkWinner() {
        int[][] lines = {
            {0,1,2}, {3,4,5}, {6,7,8}, // rows
            {0,3,6}, {1,4,7}, {2,5,8}, // cols
            {0,4,8}, {2,4,6}           // diagonals
        };
        for (int[] line : lines) {
            char a = cells[line[0]];
            char b = cells[line[1]];
            char c = cells[line[2]];
            if (a != ' ' && a == b && b == c) return a;
        }
        return ' '; // no winner yet
    }

    public void printBoard() {
        System.out.println();
        System.out.println(" " + cells[0] + " | " + cells[1] + " | " + cells[2] + "    1 | 2 | 3");
        System.out.println("---+---+---");
        System.out.println(" " + cells[3] + " | " + cells[4] + " | " + cells[5] + "    4 | 5 | 6");
        System.out.println("---+---+---");
        System.out.println(" " + cells[6] + " | " + cells[7] + " | " + cells[8] + "    7 | 8 | 9");
        System.out.println();
    }
}
