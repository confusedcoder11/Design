package org.bhupendra.year26.tictoctoe.onlyWinCheckerLogic;

import java.util.Arrays;

public class WinChecker {
    private final int n;
    private final int winLength;

    private final char[][] board;

    public WinChecker(int n, int winLength) {
        this.n = n;
        this.winLength = winLength;
        this.board= new char[n][n];

        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.'); // empty
        }
    }

    // someone will make move & on each move check the win

    public boolean makeMove(int row, int col, char symbol){
        if(!isCellEmpty(row,col)){
            System.out.println("Cell is already marked, try next time or any other cell");
        }
        board[row][col]=symbol;
        boolean win = checkWin(symbol,row,col);
        if(win) return true;
        if(isBoardFull()){
            System.out.println("Game Draw,because board is full");
        }
        return false;
    }

    public boolean isCellEmpty(int r, int c){
        return board[r][c]=='.';
    }

    public boolean isBoardFull(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='.') return false;
            }
        }
        return true;
    }

    private boolean checkWin(char symbol,int row, int col){
        int[][] directions = {
                {0, 1},   // →
                {1, 0},   // ↓
                {1, 1},  // top right
                {1, -1}  // top left
        };


        for(int[] dir : directions){
            int count=1;

            count+= countInDirection(row, col,dir[0],dir[1],symbol);
            count+= countInDirection(row, col,-dir[0],-dir[1],symbol);

            if(count>=winLength){
                return true;
            }
        }

        return false;
    }

    private int countInDirection(int r, int c,int rd, int cd, char symbol){
        int cr=r+rd;
        int cc=c+cd;
        int cnt=0;
        while(cr>=0 && cc>=0 && cr<n && cc<n && board[cr][cc]==symbol){
            cnt++;
            cr+=rd;
            cc+=cd;
        }
        return cnt;
    }


    // logic to parse whole board for this particular symbol
    public boolean checkWinByScanningCompleteBoard(char symbol){

        // rows
        for(int i=0;i<n;i++){
            boolean win = true;
            for(int j=0;j<n;j++){
                if(board[i][j]!=symbol){
                    win=false;
                    break;
                }
            }
            if(win) return true;
        }

        // cols
        for(int j=0;j<n;j++){
            boolean win=true;
            for(int i=0;i<n;i++){
                if(board[i][j]!=symbol){
                    win=false;
                    break;
                }
            }
            if(win) return true;
        }

        // diagonal top left to bottom right
        boolean win=true;
        for(int i=0;i<n;i++){
            if(board[i][i]!=symbol){
                win=false;
                break;
            }
        }
        if(win) return true;


        win=true;
        for(int i=0;i<n;i++){
            if(board[i][n-1-i]!=symbol){
                win=false;
                break;
            }
        }
        if(win) return true;

        return false;
    }


}
