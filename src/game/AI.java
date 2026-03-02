package game;

public class AI {
    private char AI_PLAYER = 'O';
    private char HUMAN_PLAYER = 'X';

    public int bestMove(Board board) {
        int bestScore = Integer.MIN_VALUE;
        int move = -1;
        for (int i = 0; i < 9; i++) {
            if (board.isCellEmpty(i)) {
                board.makeMove(i, AI_PLAYER);
                int score = minimax(board, 0, false, Integer.MIN_VALUE, Integer.MAX_VALUE);
                board.undoMove(i);
                if (score > bestScore) {
                    bestScore = score;
                    move = i;
                }
            }
        }
        return move;
    }

    private int minimax(Board board, int depth, boolean isMax, int alpha, int beta) {
        if (board.checkWin(AI_PLAYER)) return 10 - depth;
        if (board.checkWin(HUMAN_PLAYER)) return depth - 10;
        if (board.isFull()) return 0;

        if (isMax) {
            int maxEval = Integer.MIN_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board.isCellEmpty(i)) {
                    board.makeMove(i, AI_PLAYER);
                    int eval = minimax(board, depth + 1, false, alpha, beta);
                    board.undoMove(i);
                    maxEval = Math.max(maxEval, eval);
                    alpha = Math.max(alpha, eval);
                    if (beta <= alpha) break;
                }
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board.isCellEmpty(i)) {
                    board.makeMove(i, HUMAN_PLAYER);
                    int eval = minimax(board, depth + 1, true, alpha, beta);
                    board.undoMove(i);
                    minEval = Math.min(minEval, eval);
                    beta = Math.min(beta, eval);
                    if (beta <= alpha) break;
                }
            }
            return minEval;
        }
    }
}