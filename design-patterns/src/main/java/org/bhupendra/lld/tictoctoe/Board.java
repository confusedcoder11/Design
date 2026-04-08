package org.bhupendra.lld.tictoctoe;

import lombok.Getter;

public class Board {
    @Getter
    private int size;
    private final Cell[][] grid;

    public Board(int size) {
        this.size = size;
        this.grid = new Cell[size][size];
        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++)
                grid[i][j] = new Cell(i, j);
    }

    public boolean markCell(int x, int y, Symbol symbol){
        if(grid[x][y].isEmpty()){
            grid[x][y].setSymbol(symbol);
            return true;
        }
        return false;
    }

    public boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean hasWinner(Symbol symbol) {
        // check rows
        boolean win=true;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j].getSymbol() != symbol) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        // check cols
        for (int j = 0; j < size; j++) {
            win = true;
            for (int i = 0; i < size; i++) {
                if (grid[i][j].getSymbol() != symbol) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // check diagonals
        win=true;
        for(int i=0;i<size;i++){
            if (grid[i][i].getSymbol() != symbol) {
                win=false;
                break;
            }
        }

        if(win) return true;
        win=true;
        for(int i=0;i<size;i++){
            if (grid[i][size-i-1].getSymbol() != symbol) {
                win=false;
                break;
            }
        }

        return win;
    }

    public void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Symbol s = grid[i][j].getSymbol();
                System.out.print(" " + (s == Symbol.EMPTY ? " " : s));
                if (j < size - 1) System.out.print(" |");
            }
            System.out.println();
            if (i < size - 1) {
                for (int j = 0; j < size; j++) {
                    System.out.print("---");
                    if (j < size - 1) System.out.print("+");
                }
                System.out.println();
            }
        }
    }

}
