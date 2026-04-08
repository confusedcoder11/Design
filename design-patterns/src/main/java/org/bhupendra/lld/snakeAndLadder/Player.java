package org.bhupendra.lld.snakeAndLadder;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Player {
  int id;
  String playerName;
  int position;

  public Player(String playerName, int pos) {
    this.playerName = playerName;
    this.position = pos;
  }
}
