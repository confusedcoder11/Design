package org.bhupendra.lld.tictoctoe;

import java.util.Random;
import java.util.Scanner;

public interface MoveStrategy {
    Move getMove(Board board);
}


class HumanInput implements MoveStrategy {
    private final Scanner scanner=new Scanner(System.in);
    @Override
    public Move getMove(Board board) {
        System.out.println("Enter your move (row and column): ");
        // Get move from user input
        int row=scanner.nextInt();
        int column=scanner.nextInt();
        return new Move(row, column); // Placeholder
    }
}

class RandomBot implements MoveStrategy {
    private final Random random=new Random();
    @Override
    public Move getMove(Board board) {
        System.out.println("Random bot is making a move...");
        int size=board.getSize();
        int x,y;
        do {
            x = random.nextInt(size);
            y = random.nextInt(size);
        }while (!board.markCell(x,y,Symbol.EMPTY));
        return new Move(x, y); // Placeholder
    }
}