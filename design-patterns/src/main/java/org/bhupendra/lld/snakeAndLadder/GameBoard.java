package org.bhupendra.lld.snakeAndLadder;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;

@Getter
@Setter
public class GameBoard {
  final int size;
  HashMap<Integer, Integer> ladders;
  HashMap<Integer, Integer> snakes;

  public GameBoard(int size) {
    this.size = size;
  }
}
