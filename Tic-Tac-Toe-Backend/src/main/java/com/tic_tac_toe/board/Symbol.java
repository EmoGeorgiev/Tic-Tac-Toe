package com.tic_tac_toe.board;

public enum Symbol {
    X('X'),
    O('O');

    private final char symbol;

    Symbol(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return String.valueOf(symbol);
    }
}
