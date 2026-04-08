package org.bhupendra.lld.tictoctoe;

import java.util.List;

public class Game {
    private Board board;
    List<Player> players;
    private int currentPlayerIndex;

    public Game(int size, List<Player> players) {
        this.players = players;
        this.board = new Board(size);
        this.currentPlayerIndex = 0;
    }

    public void start(){
        while(true){
            board.printBoard();
            // get current player
            Player currentPlayer = players.get(currentPlayerIndex);
            System.out.println("Player " + currentPlayer.getSymbol() + "'s turn.");

            // get move from player
            Move move=currentPlayer.makeMove(board);
            // get player symbol
            Symbol symbol=currentPlayer.getSymbol();

            // make move on

            boolean success=board.markCell(move.x, move.y, symbol);

            System.out.println("Player "+currentPlayer.getSymbol()+" made move at "+move.x+" "+move.y);

            if(!success){
                System.out.println("Invalid Move try again.");
                continue;
            }

            // check if player has won
            if(board.hasWinner(symbol)){
                board.printBoard();
                System.out.println("Player "+currentPlayer.getSymbol()+" has won the game");
                break;
            }

            if(board.isFull()){
                board.printBoard();
                System.out.println("Game is draw");
                break;
            }

            currentPlayerIndex++;
            currentPlayerIndex %= players.size();

        }
    }

}
