package org.example;
import java.util.Scanner;
public class Game {
  private Player player1;
  private Player player2;
  private Board board;
  private Player currentPlayer;
    public Game(){
         board=new Board(3);
         player1=new Player("player 1",Symbol.X);
         player2=new Player("player 2",Symbol.O);
         currentPlayer=player1;
    }
    public void start() {
        Scanner sc = new Scanner(System.in);
        while(true) {
            board.printBoard();
            System.out.println(currentPlayer.getName() + "turn (" + currentPlayer.getSymbol() + ")");
            int row = sc.nextInt();
            int col = sc.nextInt();
            boolean moveMade = board.makeMove(row, col, currentPlayer.getSymbol());
            if (!moveMade) {
                System.out.println("invalid move try again please");
                continue;
            }
            if (board.checkWin(currentPlayer.getSymbol())) {
                board.printBoard();
                System.out.println("winner is " + currentPlayer.getName());
                break;
            }
            if (board.isFull()) {
                board.printBoard();
                System.out.println("Game is Draw");
                break;
            }
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
            sc.close();

    }
    public static void main(String[] args){
        Game game=new Game();
        game.start();
    }

}
