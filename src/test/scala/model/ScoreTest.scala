package model

import model.Tarea_1.Score.Score
import munit.FunSuite

class ScoreTest extends FunSuite{
  test("Score returns correct chips") {
    val score = new Score(150, 2)
    assert(score.Chips() == 150)
  }

  test("Score returns correct multiplier") {
    val score = new Score(150, 2)
    assert(score.Multiplier() == 2)
  }
}
