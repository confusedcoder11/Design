package org.bhupendra.lld.tictoctoe;

import lombok.Getter;

abstract class Player {
    @Getter
    private Symbol symbol;
    private final MoveStrategy strategy;
    public Player(Symbol symbol,MoveStrategy moveStrategy) {
        this.symbol = symbol;
        this.strategy = moveStrategy;
    }

    public Move makeMove(Board board) {
        return strategy.getMove(board);
    }
}

class HumanPlayer extends Player {
    public HumanPlayer(Symbol symbol) {
        super(symbol, new HumanInput());
    }
}

class ComputerPlayer extends Player {
    public ComputerPlayer(Symbol symbol) {
        super(symbol, new RandomBot());
    }
}
