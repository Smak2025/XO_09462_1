package ru.gr09462.ui;


import ru.gr09462.game.Board;
import ru.gr09462.game.State;
import ru.gr09462.net.MessageType;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;

public class GameWindow extends JFrame {
    private Board board;
    private JButton[][] buttons;
    private List<BiConsumer<Integer,Integer >> listeners = new ArrayList<>();
    public void addCommandListener(BiConsumer<Integer,Integer> listener) {
        listeners.add(listener);
    }
    public void removeCommandListener(BiConsumer<Integer,Integer> listener) {
        listeners.remove(listener);
    }
    public GameWindow(Board board) {
        this.board=board;
        buttons = new JButton[board.getRows()][board.getCols()];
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
        activateButtons(false);
        updateButtons();
    }

    private void setButtonContent(int row, int col, State state) {
        var font = new Font("Sans Serif", Font.BOLD, 52);
        buttons[row][col].setFont(font);
        buttons[row][col].addActionListener(e -> {
            if (board.getCellState(row,col)==State.EMPTY){
                for(var listener:listeners){
                    listener.accept(row,col);
                }
            }
        });
    }

    public void activateButtons(boolean state){
        for(var buttonRow: buttons){
            for(var button : buttonRow){
                button.setEnabled(state);
            }
        }
    }

    public void updateButtons(){
        for (int row = 0; row < board.getRows(); row++) {
            for (int col = 0; col < board.getCols(); col++) {
                var state = board.getCellState(row, col);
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
                buttons[row][col].setText(symb);
                buttons[row][col].setForeground(color);
            }
        }
    }
}
