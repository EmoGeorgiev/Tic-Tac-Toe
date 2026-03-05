package com.tic_tac_toe.board;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Board {
    private static final int SIZE = 9;
    private static final int[][] WIN_COMBINATIONS = {
            {0, 1, 2},
            {3, 4, 5},
            {6, 7, 8},
            {0, 3, 6},
            {1, 4, 7},
            {2, 5, 8},
            {0, 4, 8},
            {2, 4, 6},
    };
    private final Symbol[] cells;
    private int emptyCellCount;

    public Board() {
        this.cells = new Symbol[SIZE];
        this.emptyCellCount = SIZE;
    }

    private Board(Symbol[] cells, int emptyCellCount) {
        this.cells = Arrays.copyOf(cells, SIZE);
        this.emptyCellCount = emptyCellCount;
    }

    public boolean makeMove(int position, Symbol symbol) {
        if (!isValidMove(position) || !isEmptyCell(position)) {
            return false;
        }

        cells[position] = symbol;
        emptyCellCount--;
        return true;
    }

    public boolean checkWinner(Symbol symbol) {
        for (int[] combination : WIN_COMBINATIONS) {
            int x = combination[0];
            int y = combination[1];
            int z = combination[2];
            if (cells[x] == symbol && cells[y] == symbol && cells[z] == symbol) {
                return true;
            }
        }
        return false;
    }

    public int getEmptyCellCount() {
        return emptyCellCount;
    }

    public List<Board> getChildren(Symbol symbol) {
        List<Board> children = new ArrayList<>();

        for (int i = 0; i < SIZE; i++) {
            if (isEmptyCell(i)) {
                Board board = getCopy();
                board.makeMove(i, symbol);
                children.add(board);
            }
        }

        return children;
    }

    public Board getCopy() {
        return new Board(cells, emptyCellCount);
    }

    private boolean isValidMove(int position) {
        return position >= 0 && position < SIZE;
    }

    private boolean isEmptyCell(int position) {
        return cells[position] == null;
    }
}
