package org.bhupendra.year26.tictoctoe.threadSafeImp;

public interface Player {
    char getSymbol();
    Move nextMove(GameContext context);
}
