package tictactoe;

import java.util.List;

public class AI {

    // Return best move index (0-8) for aiMark against humanMark
    public static int findBestMove(Board board, char aiMark, char humanMark) {
        int bestScore = Integer.MIN_VALUE;
        int bestMove = -1;

        List<Integer> moves = board.availableMoves();
        if (moves.isEmpty()) return -1;

        for (int move : moves) {
            Board copy = new Board(board);
            copy.makeMove(move, aiMark);
            int score = minimax(copy, false, aiMark, humanMark, 0);
            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }
        return bestMove;
    }

    // Minimax with depth to prefer faster wins and slower losses
    private static int minimax(Board board, boolean isAiTurn, char aiMark, char humanMark, int depth) {
        char winner = board.checkWinner();
        if (winner == aiMark) return 10 - depth;
        if (winner == humanMark) return depth - 10;
        if (board.isFull()) return 0;

        if (isAiTurn) {
            int best = Integer.MIN_VALUE;
            for (int move : board.availableMoves()) {
                Board copy = new Board(board);
                copy.makeMove(move, aiMark);
                int score = minimax(copy, false, aiMark, humanMark, depth + 1);
                best = Math.max(best, score);
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int move : board.availableMoves()) {
                Board copy = new Board(board);
                copy.makeMove(move, humanMark);
                int score = minimax(copy, true, aiMark, humanMark, depth + 1);
                best = Math.min(best, score);
            }
            return best;
        }
    }
}
