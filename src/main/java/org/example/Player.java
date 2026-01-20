package org.example;

public class Player {
    public String name;
    public Symbol symbol;
    public Player(String name,Symbol symbol){
        this.name=name;
        this.symbol=symbol;
    }
    public String getName(){
        return name;

    }
    public Symbol getSymbol(){
        return symbol;
    }
}
