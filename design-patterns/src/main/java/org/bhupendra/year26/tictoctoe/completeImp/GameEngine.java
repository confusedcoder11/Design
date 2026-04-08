package org.bhupendra.year26.tictoctoe.completeImp;

public class GameEngine {
    private final WinChecker checker;
    private final Player p1;
    private final Player p2;
    private Player currentPlayer;

    public GameEngine(int n,int k,Player human, Player robot){
        checker = new WinChecker(n,k);
        p1=human;
        p2=robot;
        currentPlayer=p1;
    }

    public void start(){
        while(true){
            GameContext context= new GameContext(checker.n,checker.board);
            char symbol = currentPlayer.getSymbol();

            Move move = currentPlayer.nextMove(context);

            boolean win=false;

            // check can make move
            if(checker.isCellEmpty(move.r,move.c)){
                // if yes make move
                win=checker.makeMove(move.r,move.c,symbol);
            }else{
                // otherwise continue or ask for enter again
                System.out.println("Invalid move: Cell already filled. Try again.");
                continue;
            }
            checker.printBoard();
            // check is win
            if(win){
                System.out.println(symbol + " wins!");
                break;
            }
            // check is board full

            if(checker.isBoardFull()){
                System.out.println("Game is a DRAW!");
                break;
            }

            currentPlayer = currentPlayer!=p1 ? p1 : p2;
        }
    }
}
