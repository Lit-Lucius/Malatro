package model

import model.Tarea_1.Score.Score
import munit.FunSuite

class ScoreTest extends FunSuite{
  // testing score functions
  test("Correct chips") {
    val score = new Score(150, 2)
    assert(score.Chips() == 150)
  }

  test("Correct multiplier") {
    val score = new Score(150, 2)
    assert(score.Multiplier() == 2)
  }
}
