package model.Tarea_1.Score

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.PokerCombinations.Evaluator

/**
 * Final score calculator take all the parameters in the game to calculate the score (ranks,
 * suits, cards, jokers, combinations and hierarchy), is like the hearth of the game
 */
class FinalScoreCalculator {

  private val evaluator = new Evaluator()

  def calculateFinalScore(cards: Set[ICards], jokers: List[IJokers]): IScore = {
    val combinationResult = evaluator.evaluate(cards)

    var currentScore: IScore = combinationResult match {
      case Some((score, _)) =>
        val cardValueTotal = cards.map(_.getValue).sum
        new Score(score.getChips + cardValueTotal, score.getMultiplier)
      case None =>
        new Score(cards.map(_.getValue).sum, 1)
    }

    for (joker <- jokers) {
      currentScore = joker.applyToScore(currentScore, cards)
    }

    currentScore
  }
}



