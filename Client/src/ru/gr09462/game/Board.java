package ru.gr09462.game;

import java.util.Arrays;

public class Board {
    private int rows = 3;
    private int cols = 3;
    private final State[][] cells = new State[rows][cols];

    public Board() {
        for (int i = 0; i < rows; i++) {
            Arrays.fill(cells[i], State.EMPTY);
        }
//        cells[1][0] = State.X;
//        cells[1][1] = State.O;
    }

    public void setCellState(int row, int col, State state) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            throw new IllegalArgumentException("Задана неверная позиция клетки");
        }
        cells[row][col] = state;
    }

    public State getCellState(int row, int col){
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            throw new IllegalArgumentException("Задана неверная позиция клетки");
        }
        return cells[row][col];
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }
}
