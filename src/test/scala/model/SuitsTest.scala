package model

import model.Tarea_1.Jokers.Devious_Joker
import model.Tarea_1.PlayableCards.{K, Six}
import model.Tarea_1.Score.Score
import model.Tarea_1.Suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

class SuitsTest extends FunSuite{
  /** 
   * testing correct suit names
   */
  test("Diamond suit returns correct name") {
    val diamond = Diamond
    assert(diamond.suit == "Diamond")
  }

  test("Heart suit returns correct name") {
    val heart = Heart
    assert(heart.suit == "Heart")
  }

  test("Club suit returns correct name") {
    val club = Club
    assert(club.suit == "Club")
  }

  test("Spade suit returns correct name") {
    val spade = Spade
    assert(spade.suit == "Spade")
  }

  test("Diamond applyToScore") {
    val card = new Six(Diamond)
    val joker = new Devious_Joker()
    val baseScore = new Score(100, 1)
    val newScore = Diamond.applyToScore(baseScore, joker, Set(card))
    assertEquals(newScore.getChips, 100)
  }

  test("Heart applyToScore") {
    val card = new K(Heart)
    val joker = new Devious_Joker()
    val baseScore = new Score(50, 2)
    val newScore = Heart.applyToScore(baseScore, joker, Set(card))
    assertEquals(newScore.getChips, 50)
  }

  test("Club applyToScore") {
    val card = new K(Club)
    val joker = new Devious_Joker()
    val baseScore = new Score(200, 3)
    val newScore = Club.applyToScore(baseScore, joker, Set(card))
    assertEquals(newScore.getChips, 200)
  }

  test("Spade applyToScore") {
    val card = new Six(Spade)
    val joker = new Devious_Joker()
    val baseScore = new Score(80, 2)
    val newScore = Spade.applyToScore(baseScore, joker, Set(card))
    assertEquals(newScore.getChips, 80)
  }
}
