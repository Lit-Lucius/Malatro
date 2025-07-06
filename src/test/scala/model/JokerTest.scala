package model

import model.Tarea_1.Jokers.{Devious_Joker, Even_Steven, Greedy_Joker, Scary_Face}
import model.Tarea_1.PlayableCards.{Eight, Five, ICards, K, Nine, Seven, Six}
import model.Tarea_1.Score.Score
import model.Tarea_1.Suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

class JokerTest extends FunSuite{
  val baseScore = new Score(100, 1)

  /**
   * testing every joker
   */
  test("Devious_Joker") {
    val straightCards: Set[ICards] = Set(
      new Five(Heart),
      new Six(Heart),
      new Seven(Heart),
      new Eight(Heart),
      new Nine(Heart)
    )
    val joker = new Devious_Joker()
    val result = joker.effect(straightCards, baseScore)

    assert(result.getChips == 200)
    assert(result.getMultiplier == 1)
  }

  test("Even_Steven") {
    val cards: Set[ICards] = Set(
      new Eight(Heart),
      new Eight(Diamond),
      new Five(Club)
    )
    val joker = new Even_Steven()
    val result = joker.effect(cards, baseScore)

    assert(result.getMultiplier == 9)
    assert(result.getChips == 100)
  }

  test("Greedy_Joker") {
    val cards: Set[ICards] = Set(
      new Eight(Diamond),
      new K(Diamond),
      new Five(Club)
    )
    val joker = new Greedy_Joker()
    val result = joker.effect(cards, baseScore)

    assert(result.getMultiplier == 7)
    assert(result.getChips == 100)
  }

  test("Scary_Face") {
    val cards: Set[ICards] = Set(
      new K(Heart),
      new K(Diamond),
      new Five(Spade)
    )
    val joker = new Scary_Face()
    val result = joker.effect(cards, baseScore)

    assert(result.getChips == 160)
    assert(result.getMultiplier == 1)
  }

  test("applyToScore is equals to effect"){
    val cards: Set[ICards] = Set(new Five(Heart), new Six(Heart), new Seven(Heart), new Eight(Heart), new Nine(Heart))
    val devious = new Devious_Joker
    val even = new Even_Steven
    val greedy = new Greedy_Joker
    val scary = new Scary_Face
    val fromEDevious = devious.effect(cards, baseScore)
    val fromADevious = devious.applyToScore(baseScore, cards)
    val fromEEven = even.effect(cards, baseScore)
    val fromAEven = even.applyToScore(baseScore, cards)
    val fromEGreedy = greedy.effect(cards, baseScore)
    val fromAGreedy = greedy.applyToScore(baseScore, cards)
    val fromEScary = scary.effect(cards, baseScore)
    val fromAScary = scary.applyToScore(baseScore, cards)

    assertEquals(fromEDevious.getChips, fromADevious.getChips)
    assertEquals(fromEDevious.getMultiplier, fromADevious.getMultiplier)

    assertEquals(fromEEven.getChips, fromAEven.getChips)
    assertEquals(fromEEven.getMultiplier, fromAEven.getMultiplier)

    assertEquals(fromEGreedy.getChips, fromAGreedy.getChips)
    assertEquals(fromEGreedy.getMultiplier, fromAGreedy.getMultiplier)

    assertEquals(fromEScary.getChips, fromAScary.getChips)
    assertEquals(fromEScary.getMultiplier, fromAScary.getMultiplier)
  }

  test("Devious_Joker do not give bonus") {
    val cards: Set[ICards] = Set(new Five(Heart), new Seven(Heart), new Nine(Heart), new K(Heart))
    val joker = new Devious_Joker()
    val result = joker.effect(cards, baseScore)
    assertEquals(result.getChips, 100)
    assertEquals(result.getMultiplier, 1)
  }

  test("Even_Steven do not give bonuns") {
    val cards: Set[ICards] = Set(new Five(Club), new Seven(Spade))
    val joker = new Even_Steven()
    val result = joker.effect(cards, baseScore)
    assertEquals(result.getMultiplier, 1)
    assertEquals(result.getChips, 100)
  }

  test("Greedy_Joker do not give bonus") {
    val cards: Set[ICards] = Set(new Eight(Spade), new K(Heart), new Five(Club))
    val joker = new Greedy_Joker()
    val result = joker.effect(cards, baseScore)
    assertEquals(result.getMultiplier, 1)
    assertEquals(result.getChips, 100)
  }

  test("Scary_Face do not give bonus") {
    val cards: Set[ICards] = Set(new Five(Spade), new Six(Club))
    val joker = new Scary_Face()
    val result = joker.effect(cards, baseScore)
    assertEquals(result.getChips, 100)
    assertEquals(result.getMultiplier, 1)
  }

}
