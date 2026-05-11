package ru.gr09462.game;

public class Game {
    private final Board board=new Board();
    private GameResult result = GameResult.CONTINUE;
    public synchronized boolean makeStep(int row, int col, State state){
        if(result != GameResult.CONTINUE)return false;
        if(board.getCellState(row,col)!=State.EMPTY) return false;
        board.setCellState(row,col,state);
        result=board.checkGameResult();
        return true;
    }

    public GameResult getResult() {
        return result;
    }
    public boolean isFinished(){
        return result!=GameResult.CONTINUE;
    }
}
