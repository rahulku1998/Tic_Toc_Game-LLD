package org.example;

public class Board {
    private int size;
    private Cell [][] board;
    public Board(int size){
        this.size=size;
        board=new Cell[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                board[i][j]=new Cell();
            }
        }
    }
    public boolean makeMove(int row, int col, Symbol symbol) {
        if(row>=size ||col>=size ||row<0 ||col<0 ){
            return false;
        }
        if(!board[row][col].isEmpty()){
            return false;
        }
        board[row][col].setSymbol(symbol);
        return true;
    }
    public boolean checkWin(Symbol symbol) {
       //rows
        for(int i=0;i<size;i++){
            boolean win=true;
            for(int j=0;j<size;j++){
                if(board[i][j].getSymbol()!=symbol){
                    win =false;
                }
            }
            if(win){
                return true;
            }
        }

        // columns
        for (int j = 0; j < size; j++) {
            boolean win = true;
            for (int i = 0; i < size; i++) {
                if (board[i][j].getSymbol() != symbol) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        //diagonal
        boolean win = true;
        for (int i = 0; i < size; i++) {
            if (board[i][i].getSymbol() != symbol) {
                win = false;
                break;
            }
        }
        if (win) return true;
         //other Diagonal
        win = true;
        for (int i = 0; i < size; i++) {
            if (board[i][size - i - 1].getSymbol() != symbol) {
                win = false;
                break;
            }
        }
        return win;

    }
    public boolean isFull(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(board[i][j].isEmpty())
                    return false;
            }
        }
        return true;
    }
    public void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(board[i][j].getSymbol() + " ");
            }
            System.out.println();
        }
    }
}
