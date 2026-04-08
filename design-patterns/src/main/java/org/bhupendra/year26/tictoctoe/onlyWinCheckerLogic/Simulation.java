package org.bhupendra.year26.tictoctoe.onlyWinCheckerLogic;

public class Simulation {
    public static void main(String[] args){
        WinChecker game = new WinChecker(3,3);
        game.makeMove(0, 0, 'O');
        game.makeMove(0, 1, 'O');
        boolean win = game.makeMove(0, 2, 'O');

        System.out.println(win); // true
    }
}
