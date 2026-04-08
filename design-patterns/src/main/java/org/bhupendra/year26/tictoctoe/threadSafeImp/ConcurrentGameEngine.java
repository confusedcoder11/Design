package org.bhupendra.year26.tictoctoe.threadSafeImp;


/**
 * Concurrent Game Engine (Uses Service)
 * */
class ConcurrentGameEngine {

    private final GameService service;
    private final String gameId;
    private final Player p1;
    private final Player p2;
    private Player current;

    ConcurrentGameEngine(GameService service, String gameId,
                         Player p1, Player p2) {
        this.service = service;
        this.gameId = gameId;
        this.p1 = p1;
        this.p2 = p2;
        this.current = p1;
    }

    public void start() {
        while (true) {
            GameSession session = service.getGame(gameId);
            GameContext ctx =
                    new GameContext(session.getSize(),session.getBoard());

            Move move = current.nextMove(ctx);

            try {
                GameResult result =
                        service.makeMove(gameId, move.r, move.c, current.getSymbol());

                printBoard(session.getBoard());

                if (result == GameResult.WIN) {
                    System.out.println(current.getSymbol() + " wins!");
                    break;
                }

                if (result == GameResult.DRAW) {
                    System.out.println("Game is a DRAW!");
                    break;
                }

                current = (current == p1) ? p2 : p1;

            } catch (Exception e) {
                System.out.println("Invalid move: " + e.getMessage());
            }
        }
    }

    private void printBoard(char[][] board) {
        for (char[] row : board) {
            for (char c : row) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}

