package org.bhupendra.year26.tictoctoe.threadSafeImp;

public class GameContext {
    final int n;
    final char[][] board;

    public GameContext(int n,char[][] board){
        this.n=n;
        this.board=board;
    }
}
