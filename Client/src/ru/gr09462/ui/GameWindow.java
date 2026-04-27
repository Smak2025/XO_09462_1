package ru.gr09462.ui;


import ru.gr09462.game.Board;
import ru.gr09462.game.State;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class GameWindow extends JFrame {
    private Board board = new Board();
    private JButton[][] buttons = new JButton[board.getRows()][board.getCols()];

    public GameWindow() {
        setTitle("Крестики Нолики");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(400, 400));

        setContent();

        setLocationRelativeTo(null);
    }

    private void setContent() {
        JPanel field = new JPanel();
        field.setBackground(Color.WHITE);
        add(field, BorderLayout.CENTER);
        var layout = new GridLayout(0, board.getCols(), 4, 4);
        field.setLayout(layout);
        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setContentAreaFilled(false);
                setButtonContent(i, j, board.getCellState(i, j));
                field.add(buttons[i][j]);
            }
        }
    }

    private void setButtonContent(int row, int col, State state) {
        var symb = switch(state) {
            case X -> "X";
            case O -> "O";
            case EMPTY -> "";
        };
        var color = switch(state){
            case X -> Color.RED;
            case O -> Color.BLUE;
            case EMPTY -> Color.BLACK;
        };
        var font = new Font("Sans Serif", Font.BOLD, 52);
        buttons[row][col].setForeground(color);
        buttons[row][col].setFont(font);
        buttons[row][col].setText(symb);
    }
}
