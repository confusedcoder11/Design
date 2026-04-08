package org.bhupendra.year26.tictoctoe.completeImp;

public interface Player {
    char getSymbol();
    Move nextMove(GameContext context);
}
