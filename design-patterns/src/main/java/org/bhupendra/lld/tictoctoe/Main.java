package org.bhupendra.lld.tictoctoe;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Player p1 = new HumanPlayer(Symbol.X);
        Player p2 = new ComputerPlayer(Symbol.O);
        Game game = new Game(3, Arrays.asList(p1, p2));
        game.start();
    }
}
