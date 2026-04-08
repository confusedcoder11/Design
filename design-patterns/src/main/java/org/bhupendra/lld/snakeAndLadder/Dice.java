package org.bhupendra.lld.snakeAndLadder;

public class Dice {
  int sides;

  public Dice(int s) {
    sides = s;
  }

  public int rollDice() {
    return (int) (Math.random() * sides) + 1;
  }
}
