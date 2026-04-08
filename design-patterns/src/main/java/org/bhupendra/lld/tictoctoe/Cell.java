package org.bhupendra.lld.tictoctoe;

import lombok.Getter;
import lombok.Setter;

public class Cell {
    @Getter
    private int row;
    @Getter
    private int col;
    @Getter
    private Symbol symbol;

    public Cell(int r, int c) {
        this.row = r;
        this.col = c;
        this.symbol=Symbol.EMPTY;
    }

    public boolean isEmpty() {
        return this.symbol == Symbol.EMPTY;
    }

    public void setSymbol(Symbol symbol) {
        if(!isEmpty()){
            throw new IllegalStateException("Cell is not empty");
        }
        this.symbol = symbol;
    }


}
