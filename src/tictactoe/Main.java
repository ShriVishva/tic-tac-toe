package tictactoe;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Tic Tac Toe!");
        while (true) {
            System.out.println("Choose mode: 1) Single player  2) Two players  3) Exit");
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) singlePlayer();
            else if (choice.equals("2")) twoPlayers();
            else if (choice.equals("3") || choice.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid option, try again.");
            }
        }
    }

    private static void twoPlayers() {
        Board board = new Board();
        char current = 'X';
        while (true) {
            board.printBoard();
            System.out.println("Player " + current + ", enter your move (1-9): ");
            int move = readMove();
            if (!board.makeMove(move - 1, current)) {
                System.out.println("Invalid move. Try again.");
                continue;
            }
            char winner = board.checkWinner();
            if (winner != ' ') {
                board.printBoard();
                System.out.println("Player " + winner + " wins!");
                break;
            } else if (board.isFull()) {
                board.printBoard();
                System.out.println("Draw!");
                break;
            }
            current = (current == 'X') ? 'O' : 'X';
        }
    }

    private static void singlePlayer() {
        Board board = new Board();
        System.out.println("Choose your mark: X (goes first) or O (goes second). Default X:");
        String line = scanner.nextLine().trim().toUpperCase();
        char human = (line.equals("O")) ? 'O' : 'X';
        char ai = (human == 'X') ? 'O' : 'X';
        char current = 'X'; // X always starts

        while (true) {
            board.printBoard();
            if (current == human) {
                System.out.println("Your turn (" + human + "). Enter move (1-9): ");
                int move = readMove();
                if (!board.makeMove(move - 1, human)) {
                    System.out.println("Invalid move. Try again.");
                    continue;
                }
            } else {
                System.out.println("Computer (" + ai + ") is thinking...");
                int aiMove = AI.findBestMove(board, ai, human);
                if (aiMove >= 0) {
                    board.makeMove(aiMove, ai);
                    System.out.println("Computer chose position " + (aiMove + 1));
                }
            }

            char winner = board.checkWinner();
            if (winner != ' ') {
                board.printBoard();
                if (winner == human) System.out.println("You win! Congratulations!");
                else System.out.println("Computer wins. Better luck next time!");
                break;
            } else if (board.isFull()) {
                board.printBoard();
                System.out.println("Draw!");
                break;
            }

            current = (current == 'X') ? 'O' : 'X';
        }
    }

    private static int readMove() {
        while (true) {
            String s = scanner.nextLine().trim();
            try {
                int n = Integer.parseInt(s);
                if (n >= 1 && n <= 9) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Please enter a number from 1 to 9:");
        }
    }
}
