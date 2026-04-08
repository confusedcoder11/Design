package org.bhupendra.lld.snakeAndLadder;

import lombok.Getter;

@Getter
public class Jumper {
  int start;
  int end;

  public Jumper(int start, int end) {
    this.start = start;
    this.end = end;
  }
}
