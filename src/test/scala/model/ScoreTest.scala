package model

import model.Tarea_1.Jokers.{Devious_Joker, Even_Steven}
import model.Tarea_1.PlayableCards.{Eight, Five, Four, ICards, J, Nine, Seven, Six, Ten, Three, Two}
import model.Tarea_1.PokerCombinations.Flush
import model.Tarea_1.Score.{FinalScoreCalculator, Score}
import model.Tarea_1.Suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

class ScoreTest extends FunSuite{
  /**
   * testing score functions
   */
  test("Correct chips") {
    val score = new Score(150, 2)
    assert(score.getChips == 150)
  }

  test("Correct multiplier") {
    val score = new Score(150, 2)
    assert(score.getMultiplier == 2)
  }

  test("applyScore with Flush combination and Devious Joker") {
    val score = new Score(35, 1)
    val flush = new Flush()
    val joker = new Devious_Joker()
    val playedCards: Set[ICards] = Set(
      new Two(Club),
      new Two(Club),
      new Four(Club),
      new Six(Club),
      new Six(Club)
    )
    val newScore = score.applyScore(flush, joker, playedCards)
    assertEquals(newScore.getChips, 35)
  }

  test("applyScore with Straight combination and Devious Joker") {
    val score = new Score(100, 1)
    val joker = new Devious_Joker()
    val playedCards: Set[ICards] = Set(
      new Two(Club),
      new Three(Club),
      new Four(Club),
      new Five(Club),
      new Six(Club)
    )
    val newScore = joker.applyToScore(score, playedCards)
    assertEquals(newScore.getChips, 200)
  }

  test("applyScore with card and list of jokers") {
    val score = new Score(50, 1)
    val card = new Six(Club)
    val jokers = List(new Devious_Joker(), new Even_Steven())
    val newScore = score.applyScore(card, jokers, Set(card))
    assertEquals(newScore.getChips, 50)
  }

  test("FinalScoreCalculator: without combination (high  card)") {
    val calculator = new FinalScoreCalculator()
    val cards: Set[ICards] = Set(
      new Two(Club),
      new Four(Heart),
      new Seven(Spade),
      new Nine(Diamond),
      new J(Club)
    )
    val result = calculator.calculateFinalScore(cards, List())
    assertEquals(result.getChips, 37)
    assertEquals(result.getMultiplier, 1)
  }

  test("FinalScoreCalculator: combination Flush") {
    val calculator = new FinalScoreCalculator()
    val cards: Set[ICards] = Set(
      new Two(Club),
      new Four(Club),
      new Six(Club),
      new Eight(Club),
      new Ten(Club)
    )
    val result = calculator.calculateFinalScore(cards, List())
    assertEquals(result.getChips, 65)
    assertEquals(result.getMultiplier, 4)
  }

  test("FinalScoreCalculator: Flush + Even_Steven joker with only pair cards") {
    val calculator = new FinalScoreCalculator()
    val cards: Set[ICards] = Set(
      new Two(Club),
      new Four(Club),
      new Six(Club),
      new Eight(Club),
      new Ten(Club)
    )
    val joker = new Even_Steven()
    val result = calculator.calculateFinalScore(cards, List(joker))

    assertEquals(result.getChips, 65)
    assertEquals(result.getMultiplier, 24)
  }

  test("FinalScoreCalculator: dos jokers aplicados correctamente") {
    val calculator = new FinalScoreCalculator()
    val cards: Set[ICards] = Set(
      new Two(Club),
      new Four(Club),
      new Six(Club),
      new Eight(Club),
      new Ten(Club)
    )
    val jokers = List(new Devious_Joker(), new Even_Steven())

    val finalScore = calculator.calculateFinalScore(cards, jokers)

    assertEquals(finalScore.getChips, 65)
    assertEquals(finalScore.getMultiplier, 24)
  }



}
