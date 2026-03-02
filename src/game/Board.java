package game;

public class Board {
    public char[] cells = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};

    public boolean isCellEmpty(int index) {
        return cells[index] == ' ';
    }

    public void makeMove(int index, char player) {
        cells[index] = player;
    }

    public void undoMove(int index) {
        cells[index] = ' ';
    }

    public boolean isFull() {
        for (char c : cells) if (c == ' ') return false;
        return true;
    }

    public boolean checkWin(char player) {
        int[][] wins = {
                {0,1,2}, {3,4,5}, {6,7,8},
                {0,3,6}, {1,4,7}, {2,5,8},
                {0,4,8}, {2,4,6}
        };
        for (int[] w : wins) {
            if (cells[w[0]] == player && cells[w[1]] == player && cells[w[2]] == player)
                return true;
        }
        return false;
    }
}