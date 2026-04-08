package org.bhupendra.year26.tictoctoe.threadSafeImp;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Robot implements Player {
    private final char symbol;
    private final Random random = new Random();

    public Robot(char symbol){
        this.symbol=symbol;
    }

    @Override
    public char getSymbol() {
        return symbol;
    }

    @Override
    public Move nextMove(GameContext context) {
        List<Move> emptyCells = new ArrayList<>();
        for(int i=0;i<context.n;i++){
            for(int j=0;j<context.n;j++){
                if(context.board[i][j]=='.'){
                    emptyCells.add(new Move(i,j));
                }
            }
        }
        return emptyCells.get(random.nextInt(emptyCells.size()));
    }
}
