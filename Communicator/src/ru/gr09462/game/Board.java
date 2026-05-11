package ru.gr09462.game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Board {
    private int size = 3;
    private final State[][] cells = new State[size][size];
    private boolean acivated = false;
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
        for (int i = 0; i < size; i++) {
            Arrays.fill(cells[i], State.EMPTY);
        }
    }

    public GameResult checkGameResult(){

        for (int i = 0; i < size; i++) {
            var state=cells[i][0];
            if (state!=State.EMPTY){
                var wins=true;
                for (int j = 1; j < size; j++) {
                    if (cells[i][j]!=state) {
                        wins = false;
                        break;
                    }
                }
                if (wins) {
                    return (state == State.X) ? GameResult.X_WINS : GameResult.O_WINS;
                }
            }
        }
        for (int i = 0; i < size; i++) {
            var state=cells[0][i];
            if (state!=State.EMPTY){
                var wins=true;
                for (int j = 1; j < size; j++) {
                    if (cells[j][i]!=state) {
                        wins = false;
                        break;
                    }
                }
                if (wins) {
                    return (state == State.X) ? GameResult.X_WINS : GameResult.O_WINS;
                }
            }
        }
        var state1=cells[0][0];
        var state2=cells[0][size-1];
        if (state1!=State.EMPTY){
            var wins=true;
            for (int i = 1; i < size; i++) {
                if(cells[i][i]!=state1){
                    wins =false;
                    break;
                }
            }
            if (wins) {
                return (state1 == State.X) ? GameResult.X_WINS : GameResult.O_WINS;
            }
        }
        if (state2!=State.EMPTY){
            var wins=true;
            for (int i = 1; i < size; i++) {
                if(cells[i][size-i-1]!=state2){
                    wins =false;
                    break;
                }
            }
            if (wins) {
                return (state2 == State.X) ? GameResult.X_WINS : GameResult.O_WINS;
            }
        }
        for (int i = 0; i <size ; i++) {
            for (int j = 0; j < size; j++) {
                if (cells[i][j] ==State.EMPTY){
                    return GameResult.CONTINUE;
                }
            }
        }
        return GameResult.DRAW;
    }

    public void setCellState(int row, int col, State state) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("Задана неверная позиция клетки");
        }
        cells[row][col] = state;
        updateListeners.forEach(Runnable::run);
    }

    public State getCellState(int row, int col){
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("Задана неверная позиция клетки");
        }
        return cells[row][col];
    }

    public int getSize() {
        return size;
    }

    public void activate(boolean activate){
        acivated = activate;
        activateListeners.forEach(l->l.accept(activate));
    }
}
