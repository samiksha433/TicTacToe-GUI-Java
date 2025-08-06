import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeGUI extends JFrame implements ActionListener {
    private JButton[][] buttons = new JButton[3][3];
    private char currentPlayer = 'X';

    private int scoreX = 0;
    private int scoreO = 0;
    private JLabel scoreLabel;

    public TicTacToeGUI() {
        setTitle("Tic Tac Toe 🎮");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //  Score Display Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        scoreLabel = new JLabel("Player X: 0    Player O: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(scoreLabel, BorderLayout.CENTER);

        //  Reset All Button
        JButton resetButton = new JButton("Reset All");
        resetButton.addActionListener(e -> resetAll());
        topPanel.add(resetButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        //  Game Board Panel
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(new Font("Arial", Font.BOLD, 60));
                buttons[i][j].setFocusPainted(false);
                buttons[i][j].addActionListener(this);
                boardPanel.add(buttons[i][j]);
            }
        }

        add(boardPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        if (!clicked.getText().equals("")) {
            return; // Already clicked
        }

        clicked.setText(String.valueOf(currentPlayer));

        if (checkWin()) {
            JOptionPane.showMessageDialog(this, " Player " + currentPlayer + " wins!");
            if (currentPlayer == 'X') scoreX++;
            else scoreO++;
            updateScore();
            resetBoard();
        } else if (isBoardFull()) {
            JOptionPane.showMessageDialog(this, "It's a draw!");
            resetBoard();
        } else {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    private boolean checkWin() {
        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if (checkEqual(buttons[i][0], buttons[i][1], buttons[i][2])) return true;
            if (checkEqual(buttons[0][i], buttons[1][i], buttons[2][i])) return true;
        }
        // Diagonals
        return checkEqual(buttons[0][0], buttons[1][1], buttons[2][2]) ||
               checkEqual(buttons[0][2], buttons[1][1], buttons[2][0]);
    }

    private boolean checkEqual(JButton b1, JButton b2, JButton b3) {
        String t1 = b1.getText();
        return !t1.equals("") && t1.equals(b2.getText()) && t1.equals(b3.getText());
    }

    private boolean isBoardFull() {
        for (JButton[] row : buttons)
            for (JButton btn : row)
                if (btn.getText().equals("")) return false;
        return true;
    }

    private void resetBoard() {
        for (JButton[] row : buttons)
            for (JButton btn : row)
                btn.setText("");
        currentPlayer = 'X';
    }

    private void resetAll() {
        scoreX = 0;
        scoreO = 0;
        updateScore();
        resetBoard();
    }

    private void updateScore() {
        scoreLabel.setText("Player X: " + scoreX + "    Player O: " + scoreO);
    }

    public static void main(String[] args) {
        new TicTacToeGUI();
    }
}
