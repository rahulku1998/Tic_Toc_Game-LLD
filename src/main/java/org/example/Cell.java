package org.example;

public class Cell {
    private Symbol symbol;
    public Cell(){
        this.symbol=Symbol.empty;
    }
    public Symbol getSymbol(){
        return symbol;
    }
    public void  setSymbol(Symbol symbol){
        this.symbol=symbol;
    }
    public boolean isEmpty(){
        return symbol==Symbol.empty;
    }
}
