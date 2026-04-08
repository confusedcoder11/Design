package org.bhupendra.year26.tictoctoe.threadSafeImp;

public class Simulation {
    public static void main(String[] args) {
        GameService service = new GameService();
        service.createGame("g1", 3, 3);

        Runnable playerX = () -> {
            try {
                service.makeMove("g1", 0, 0, 'X');
            } catch (Exception e) {
                System.out.println("X failed: " + e.getMessage());
            }
        };

        Runnable playerO = () -> {
            try {
                service.makeMove("g1", 0, 0, 'O');
            } catch (Exception e) {
                System.out.println("O failed: " + e.getMessage());
            }
        };

        new Thread(playerX).start();
        new Thread(playerO).start();
    }
}
