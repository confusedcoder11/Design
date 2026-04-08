package org.bhupendra.year26.tictoctoe.threadSafeImp;

import java.util.concurrent.ConcurrentHashMap;

/**
 * GameService (Manages Multiple Games)
 * */
class GameService {

    private final ConcurrentHashMap<String, GameSession> games = new ConcurrentHashMap<>();

    public void createGame(String gameId, int n, int k) {
        games.put(gameId, new GameSession(n, k, 'X'));
    }

    public GameResult makeMove(String gameId, int row, int col, char player) {
        GameSession session = games.get(gameId);
        if (session == null) {
            throw new IllegalArgumentException("Game not found");
        }
        return session.makeMove(row, col, player);
    }

    public GameSession getGame(String gameId) {
        return games.get(gameId);
    }
}

