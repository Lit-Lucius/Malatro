package model

import model.Tarea_1.TurnControl.TurnControl
import munit.FunSuite

class TurnControlTest extends FunSuite{
  //testing turn control 
  test("3 plays max") {
    val tc = new TurnControl()

    assert(tc.CanPlayMore)
    tc.newPlay()
    assert(tc.CanPlayMore)
    tc.newPlay()
    assert(tc.CanPlayMore)
    tc.newPlay()
    assert(!tc.CanPlayMore)
  }

  test("3 discards max") {
    val tc = new TurnControl()

    assert(tc.CanDiscardMore)
    tc.newDiscard()
    assert(tc.CanDiscardMore)
    tc.newDiscard()
    assert(tc.CanDiscardMore)
    tc.newDiscard()
    assert(!tc.CanDiscardMore)
  }

  test("restart") {
    val tc = new TurnControl()

    tc.newPlay()
    tc.newPlay()
    tc.newDiscard()
    tc.newDiscard()
    tc.newDiscard()

    assert(!tc.CanDiscardMore)
    assert(tc.CanPlayMore)

    tc.reset()

    assert(tc.CanPlayMore)
    assert(tc.CanDiscardMore)
  }
}
