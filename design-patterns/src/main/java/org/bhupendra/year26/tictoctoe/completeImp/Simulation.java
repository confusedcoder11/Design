package org.bhupendra.year26.tictoctoe.completeImp;

public class Simulation {
    public static void main(String[] args) {
        Player human = new HumanPlayer('X');
        Player computer = new Robot('O');

        GameEngine game = new GameEngine(3, 3, human, computer);
        game.start();
    }
}
