package org.bhupendra.year26.tictoctoe.threadSafeImp;

import java.util.Scanner;

public class HumanPlayer implements Player {
    private final char symbol;
    private final Scanner scanner = new Scanner(System.in);

    public HumanPlayer(char symbol){
        this.symbol=symbol;
    }

    @Override
    public char getSymbol() {
        return symbol;
    }

    @Override
    public Move nextMove(GameContext context) {
        System.out.println("Enter row & col");
        int row = scanner.nextInt();
        int col = scanner.nextInt();
        return new Move(row,col);
    }
}
