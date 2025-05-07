package model

import model.Tarea_1.PlayableCards.{Ace, J, K, Q, Ten, Two, Three, Four, Five, Six, Seven}
import model.Tarea_1.PokerCombinations.Evaluator
import model.Tarea_1.Suits.{Diamond, Heart, Spade, Club}
import munit.FunSuite

class CombinationsTest extends FunSuite{
  //not much to coment but every single poker combination tested using evaluator to see the hierarchy
  test("StraightFlush") {
    val cards = Set(
      new Ace(new Heart),
      new K(new Heart),
      new Q(new Heart),
      new J(new Heart),
      new Ten(new Heart)
    )
    val evaluator = new Evaluator()
    val result = evaluator.evaluate(cards)
    assert(result.get.Chips() == 100)
    assert(result.get.Multiplier() == 8)
  }

  test("FourOfAKind") {
    val cards = Set(
      new Ace(new Heart),
      new Ace(new Diamond),
      new Ace(new Spade),
      new Ace(new Club),
      new K(new Heart)
    )
    val evaluator = new Evaluator()
    val result = evaluator.evaluate(cards)
    assert(result.get.Chips() == 60)
    assert(result.get.Multiplier() == 7)
  }

  test("FullHouse") {
    val cards = Set(
      new Ace(new Heart),
      new Ace(new Diamond),
      new Ace(new Spade),
      new K(new Heart),
      new K(new Diamond)
    )
    val evaluator = new Evaluator()
    val result = evaluator.evaluate(cards)
    assert(result.get.Chips() == 40)
    assert(result.get.Multiplier() == 4)
  }

  test("Flush") {
    val cards = Set(
      new Ace(new Heart),
      new Five(new Heart),
      new Two(new Heart),
      new J(new Heart),
      new Seven(new Heart)
    )
    val evaluator = new Evaluator()
    val result = evaluator.evaluate(cards)
    assert(result.get.Chips() == 35)
    assert(result.get.Multiplier() == 4)
  }

  test("Straight") {
    val cards = Set(
      new Ace(new Heart),
      new Two(new Diamond),
      new Three(new Spade),
      new Four(new Club),
      new Five(new Heart)
    )
    val evaluator = new Evaluator()
    val result = evaluator.evaluate(cards)
    assert(result.get.Chips() == 30)
    assert(result.get.Multiplier() == 4)
  }

  test("ThreeOfAKind") {
    val cards = Set(
      new Ace(new Heart),
      new Ace(new Diamond),
      new Ace(new Spade),
      new K(new Club),
      new Q(new Heart)
    )
    val evaluator = new Evaluator()
    val result = evaluator.evaluate(cards)
    assert(result.get.Chips() == 30)
    assert(result.get.Multiplier() == 3)
  }

  test("TwoPair") {
    val cards = Set(
      new Ace(new Heart),
      new Ace(new Diamond),
      new K(new Spade),
      new K(new Club),
      new Q(new Heart)
    )
    val evaluator = new Evaluator()
    val result = evaluator.evaluate(cards)
    assert(result.get.Chips() == 20)
    assert(result.get.Multiplier() == 2)
  }

  test("Pair") {
    val cards = Set(
      new Ace(new Heart),
      new Ace(new Diamond),
      new K(new Spade),
      new Q(new Club),
      new J(new Heart)
    )
    val evaluator = new Evaluator()
    val result = evaluator.evaluate(cards)
    assert(result.get.Chips() == 10)
    assert(result.get.Multiplier() == 2)
  }

  test("HighCard") {
    val cards = Set(
      new Ace(new Heart),
      new Seven(new Diamond),
      new Six(new Spade),
      new Two(new Club),
      new Ten(new Heart)
    )
    val evaluator = new Evaluator()
    val result = evaluator.evaluate(cards)
    assert(result.get.Chips() == 5)
    assert(result.get.Multiplier() == 1)
  }
}
