package model

import model.Tarea_1.PlayableCards.{Ace, Five, Four, ICards, J, K, Q, Seven, Six, Ten, Three, Two}
import model.Tarea_1.PokerCombinations.Evaluator
import model.Tarea_1.Suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

class CombinationsTest extends FunSuite{
  /**
   * not much to coment but every single poker combination tested using evaluator to see the hierarchy
   */
  test("StraightFlush") {
    val cards: Set[ICards] = Set(
      new Ace(Heart),
      new K(Heart),
      new Q(Heart),
      new J(Heart),
      new Ten(Heart)
    )
    val evaluator = new Evaluator()
    val Some((result, _)) = evaluator.evaluate(cards)
    assert(result.getChips == 100)
    assert(result.getMultiplier == 8)
  }

  test("FourOfAKind") {
    val cards: Set[ICards] = Set(
      new Ace(Heart),
      new Ace(Diamond),
      new Ace(Spade),
      new Ace(Club),
      new K(Heart)
    )
    val evaluator = new Evaluator()
    val Some((result, _)) = evaluator.evaluate(cards)
    assert(result.getChips == 60)
    assert(result.getMultiplier == 7)
  }

  test("FullHouse") {
    val cards: Set[ICards] = Set(
      new Ace(Heart),
      new Ace(Diamond),
      new Ace(Spade),
      new K(Heart),
      new K(Diamond)
    )
    val evaluator = new Evaluator()
    val Some((result, _)) = evaluator.evaluate(cards)
    assert(result.getChips == 40)
    assert(result.getMultiplier == 4)
  }

  test("Flush") {
    val cards: Set[ICards] = Set(
      new Ace(Heart),
      new Five(Heart),
      new Two(Heart),
      new J(Heart),
      new Seven(Heart)
    )
    val evaluator = new Evaluator()
    val Some((result, _)) = evaluator.evaluate(cards)
    assert(result.getChips == 35)
    assert(result.getMultiplier == 4)
  }

  test("Straight") {
    val cards: Set[ICards] = Set(
      new Ace(Heart),
      new Two(Diamond),
      new Three(Spade),
      new Four(Club),
      new Five(Heart)
    )
    val evaluator = new Evaluator()
    val Some((result, _)) = evaluator.evaluate(cards)
    assert(result.getChips == 30)
    assert(result.getMultiplier == 4)
  }

  test("ThreeOfAKind") {
    val cards: Set[ICards] = Set(
      new Ace(Heart),
      new Ace(Diamond),
      new Ace(Spade),
      new K(Club),
      new Q(Heart)
    )
    val evaluator = new Evaluator()
    val Some((result, _)) = evaluator.evaluate(cards)
    assert(result.getChips == 30)
    assert(result.getMultiplier == 3)
  }

  test("TwoPair") {
    val cards: Set[ICards] = Set(
      new Ace(Heart),
      new Ace(Diamond),
      new K(Spade),
      new K(Club),
      new Q(Heart)
    )
    val evaluator = new Evaluator()
    val Some((result, _)) = evaluator.evaluate(cards)
    assert(result.getChips == 20)
    assert(result.getMultiplier == 2)
  }

  test("Pair") {
    val cards: Set[ICards] = Set(
      new Ace(Heart),
      new Ace(Diamond),
      new K(Spade),
      new Q(Club),
      new J(Heart)
    )
    val evaluator = new Evaluator()
    val Some((result, _)) = evaluator.evaluate(cards)
    assert(result.getChips == 10)
    assert(result.getMultiplier == 2)
  }

  test("HighCard") {
    val cards: Set[ICards] = Set(
      new Ace(Heart),
      new Seven(Diamond),
      new Six(Spade),
      new Two(Club),
      new Ten(Heart)
    )
    val evaluator = new Evaluator()
    val Some((result, _)) = evaluator.evaluate(cards)
    assert(result.getChips == 5)
    assert(result.getMultiplier == 1)
  }
}
