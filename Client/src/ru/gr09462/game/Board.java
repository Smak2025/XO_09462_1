package ru.gr09462.game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Board {
    private int rows = 3;
    private int cols = 3;
    private final State[][] cells = new State[rows][cols];
    private static boolean acivated = false;
    private final List<Runnable> updateListeners = new ArrayList<>();
    private final List<Consumer<Boolean>> activateListeners = new ArrayList<>();

    public void addUpdateListener(Runnable listener){
        updateListeners.add(listener);
    }

    public void removeUpdateListener(Runnable listener){
        updateListeners.remove(listener);
    }

    public void addActivateListener(Consumer<Boolean> listener){
        activateListeners.add(listener);
    }

    public void removeActivateListener(Consumer<Boolean> listener){
        activateListeners.remove(listener);
    }

    public Board() {
        for (int i = 0; i < rows; i++) {
            Arrays.fill(cells[i], State.EMPTY);
        }
    }

    public void setCellState(int row, int col, State state) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            throw new IllegalArgumentException("Задана неверная позиция клетки");
        }
        cells[row][col] = state;
        updateListeners.forEach(Runnable::run);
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

    public void activate(boolean activate){
        acivated = activate;
        activateListeners.forEach(l->l.accept(activate));
    }
}
