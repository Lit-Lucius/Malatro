package model

import model.Tarea_1.Jokers.{Devious_Joker, Even_Steven, Greedy_Joker, Scary_Face}
import model.Tarea_1.PlayableCards.{Eight, Five, ICards, K, Nine, Seven, Six}
import model.Tarea_1.Score.Score
import model.Tarea_1.Suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

class JokerTest extends FunSuite{
  val baseScore = new Score(100, 1)
// testing every joker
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
}
