package org.bhupendra.year26.tictoctoe.threadSafeImp;

import java.util.concurrent.locks.ReentrantLock;

class GameSession {

    private final ReentrantLock lock = new ReentrantLock();
    private final WinChecker checker;
    private char currentPlayer;
    private boolean finished = false;

    GameSession(int n, int k, char firstPlayer) {
        this.checker = new WinChecker(n, k);
        this.currentPlayer = firstPlayer;
    }

    public GameResult makeMove(int row, int col, char player) {
        lock.lock(); // 🔐 START critical section
        try {
            if (finished) {
                throw new IllegalStateException("Game already finished");
            }

            if (player != currentPlayer) {
                throw new IllegalStateException("Not your turn");
            }

            if (!checker.isCellEmpty(row, col)) {
                throw new IllegalStateException("Cell already filled");
            }

            boolean win = checker.makeMove(row, col, player);

            if (win) {
                finished = true;
                return GameResult.WIN;
            }

            if (checker.isBoardFull()) {
                finished = true;
                return GameResult.DRAW;
            }

            currentPlayer = (player == 'X') ? 'O' : 'X';
            return GameResult.IN_PROGRESS;

        } finally {
            lock.unlock(); // 🔓 END critical section
        }
    }

    public char[][] getBoard() {
        return checker.board;
    }

    public int getSize() {
        return checker.n;
    }
}

