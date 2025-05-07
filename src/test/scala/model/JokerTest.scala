package model

import model.Tarea_1.Jokers.{Devious_Joker, Even_Steven, Greedy_Joker, Scary_Face}
import model.Tarea_1.PlayableCards.{Eight, Five, K, Seven, Six, Nine}
import model.Tarea_1.Score.Score
import model.Tarea_1.Suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

class JokerTest extends FunSuite{
  val baseScore = new Score(100, 1)
// testing every joker
  test("Devious_Joker") {
    val straightCards = Set(
      new Five(new Heart()),
      new Six(new Heart()),
      new Seven(new Heart()),
      new Eight(new Heart()),
      new Nine(new Heart())
    )
    val joker = new Devious_Joker()
    val result = joker.effect(straightCards, baseScore)

    assert(result.Chips() == 200)
    assert(result.Multiplier() == 1)
  }

  test("Even_Steven") {
    val cards = Set(
      new Eight(new Heart()),
      new Eight(new Diamond()),
      new Five(new Club())
    )
    val joker = new Even_Steven()
    val result = joker.effect(cards, baseScore)

    assert(result.Multiplier() == 9)
    assert(result.Chips() == 100)
  }

  test("Greedy_Joker") {
    val cards = Set(
      new Eight(new Diamond()),
      new K(new Diamond()),
      new Five(new Club())
    )
    val joker = new Greedy_Joker()
    val result = joker.effect(cards, baseScore)

    assert(result.Multiplier() == 7)
    assert(result.Chips() == 100)
  }

  test("Scary_Face") {
    val cards = Set(
      new K(new Heart()),
      new K(new Diamond()),
      new Five(new Spade())
    )
    val joker = new Scary_Face()
    val result = joker.effect(cards, baseScore)

    assert(result.Chips() == 160)
    assert(result.Multiplier() == 1)
  }
}
