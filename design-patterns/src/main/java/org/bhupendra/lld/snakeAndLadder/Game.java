package org.bhupendra.lld.snakeAndLadder;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Game {
  private Queue<Player> players;
  private Dice dice;
  private GameBoard gameBoard;
  private int targetScore;

  // Create a new game board
  public Game() {
    players = new LinkedList<>();
    initializeGame();
  }

  private void initializeGame() {
    Scanner scanner = new Scanner(System.in);
    initializeDice(scanner);
    initializeGameBoard(scanner);
    initializePlayers(scanner);
  }

  private void initializeDice(Scanner scanner) {
    // select dice type
    System.out.print("Enter number of sides of dice : ");
    int sides = scanner.nextInt();
    dice = new Dice(sides);
  }

  private void initializeGameBoard(Scanner scanner) {
    // Create a new game board
    System.out.print("Enter size of board : ");
    int size = scanner.nextInt();
    targetScore = size;
    gameBoard = new GameBoard(size);

    System.out.print("Setting ladders & snakes for the board\n");
    // assign ladder and snake
    gameBoard.setLadders(setupLadders());
    gameBoard.setSnakes(setupSnakes());
  }

  private HashMap<Integer, Integer> setupLadders() {
    HashMap<Integer, Integer> ladders = new HashMap<>();
    ladders.put(0, 10);
    ladders.put(20, 34);
    ladders.put(30, 60);
    ladders.put(40, 90);
    return ladders;
  }

  private HashMap<Integer, Integer> setupSnakes() {
    HashMap<Integer, Integer> snakes = new HashMap<>();
    snakes.put(23, 3);
    snakes.put(87, 12);
    snakes.put(187, 12);
    snakes.put(287, 32);

    return snakes;
  }

  private void initializePlayers(Scanner scanner) {
    // Create players & Assign the players to Queue
    System.out.print("Enter how many players want to play : ");
    int numberOfPlayers = scanner.nextInt();
    scanner.nextLine();
    while (numberOfPlayers > 0) {
      System.out.print("Enter the player details : ");
      String name = scanner.nextLine();
      Player player = new Player(name, 0);
      players.add(player);
      numberOfPlayers--;
    }
  }

  public void play() {
    while (players.size() > 1) {
      int outcome = dice.rollDice();
      Player player = players.poll();
      processPlayerTurn(player, outcome);
    }
  }

  private void processPlayerTurn(Player player, int outcome) {
    int playerPos = player.getPosition();
    String playerName = player.getPlayerName();

    System.out.println(
        String.format(
            "Player %s is playing the game, current position %s and dice outcome %s",
            playerName, playerPos, outcome));

    int newPos = playerPos + outcome;
    if (newPos > targetScore) {
      players.add(player);
    } else if (newPos == targetScore) {
      System.out.println(String.format("Player %s won the game", playerName));
    } else {
      // check is snake is there on new position or ladder
      newPos = handleLadderAndSnake(newPos, playerName);
      // if nothing then leave it and set its position to newPos
      player.setPosition(newPos);
      players.add(player);
    }
  }

  private int handleLadderAndSnake(int position, String playerName) {
    if (gameBoard.getLadders().containsKey(position)) {
      position = gameBoard.getLadders().get(position);
      System.out.println(
          String.format("Player %s found the Ladder & New Pos %s", playerName, position));
    }
    if (gameBoard.getSnakes().containsKey(position)) {
      position = gameBoard.getSnakes().get(position);
      System.out.println(
          String.format("Player %s found the snake & New Pos %s", playerName, position));
    }
    return position;
  }
}
