package game;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class TicTacToeGUI {

    private JFrame frame;
    private JButton[] buttons = new JButton[9];
    private Board board = new Board();
    private AI ai = new AI();
    private char HUMAN = 'X';
    private char AI_PLAYER = 'O';
    private JLabel statusLabel;

    public TicTacToeGUI() {
        frame = new JFrame("Tic-Tac-Toe AI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLayout(new BorderLayout(10,10));
        frame.getContentPane().setBackground(new Color(245,245,245)); // light background

        // Header
        JLabel header = new JLabel("Tic-Tac-Toe vs AI");
        header.setFont(new Font("Arial", Font.BOLD, 28));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setForeground(new Color(50,50,50));
        frame.add(header, BorderLayout.NORTH);

        // Status label
        statusLabel = new JLabel("Your turn (X)");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setForeground(new Color(80,80,80));
        frame.add(statusLabel, BorderLayout.SOUTH);

        // Board panel
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3, 10, 10));
        boardPanel.setBackground(new Color(245,245,245));

        for (int i = 0; i < 9; i++) {
            JButton btn = new JButton("");
            btn.setFont(new Font("Arial", Font.BOLD, 70));
            btn.setFocusPainted(false);
            btn.setBackground(new Color(230, 230, 250)); // lavender
            final int idx = i;
            btn.addActionListener(e -> humanMove(idx));
            buttons[i] = btn;
            boardPanel.add(btn);
        }

        frame.add(boardPanel, BorderLayout.CENTER);

        // Reset button
        JButton resetBtn = new JButton("Reset Game");
        resetBtn.setFont(new Font("Arial", Font.BOLD, 18));
        resetBtn.setBackground(new Color(100,149,237)); // cornflower blue
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFocusPainted(false);
        resetBtn.addActionListener(e -> resetBoard());
        frame.add(resetBtn, BorderLayout.PAGE_END);

        frame.setVisible(true);
    }

    private void humanMove(int index) {
        if (!board.isCellEmpty(index)) return;

        board.makeMove(index, HUMAN);
        buttons[index].setText(String.valueOf(HUMAN));
        buttons[index].setForeground(Color.BLUE);

        if (board.checkWin(HUMAN)) {
            highlightWinningLine(HUMAN);
            statusLabel.setText("You Win!");
            disableButtons();
            return;
        } else if (board.isFull()) {
            statusLabel.setText("It's a Draw!");
            return;
        }

        statusLabel.setText("AI's turn (O)");
        SwingUtilities.invokeLater(this::aiMove);
    }

    private void aiMove() {
        int move = ai.bestMove(board);
        board.makeMove(move, AI_PLAYER);
        buttons[move].setText(String.valueOf(AI_PLAYER));
        buttons[move].setForeground(Color.RED);

        if (board.checkWin(AI_PLAYER)) {
            highlightWinningLine(AI_PLAYER);
            statusLabel.setText("AI Wins!");
            disableButtons();
        } else if (board.isFull()) {
            statusLabel.setText("It's a Draw!");
        } else {
            statusLabel.setText("Your turn (X)");
        }
    }

    private void highlightWinningLine(char player) {
        int[][] wins = {
                {0,1,2}, {3,4,5}, {6,7,8},
                {0,3,6}, {1,4,7}, {2,5,8},
                {0,4,8}, {2,4,6}
        };
        for (int[] w : wins) {
            if (Arrays.stream(w).allMatch(i -> board.cells[i]==player)) {
                for (int i : w) {
                    buttons[i].setBackground(new Color(144,238,144)); // light green
                }
            }
        }
    }

    private void disableButtons() {
        for (JButton btn : buttons) btn.setEnabled(false);
    }

    private void resetBoard() {
        for (int i = 0; i < 9; i++) {
            board.undoMove(i);
            buttons[i].setText("");
            buttons[i].setEnabled(true);
            buttons[i].setBackground(new Color(230,230,250));
        }
        statusLabel.setText("Your turn (X)");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TicTacToeGUI::new);
    }
}