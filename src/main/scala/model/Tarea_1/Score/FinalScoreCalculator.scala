package model.Tarea_1.Score

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PokerCombinations.{Evaluator, ICombinations}

object FinalScoreCalculator {

  def calculateFinalScore(cards: Set[ICards], jokers: List[IJokers]): IScore = {
    val baseScore: IScore = new Score(0, 1)
    val evaluator = new Evaluator()

    val evaluated: Option[(IScore, ICombinations)] = evaluator.evaluate(cards)
    val combinationScore: IScore = evaluated match {
      case Some((score, _)) => score
      case None => baseScore
    }

    val afterCardsScore = cards.foldLeft(combinationScore) { (score, card) =>
      new Score(score.getChips + card.getValue, score.getMultiplier)
    }

    val afterRanksSuits = cards.foldLeft(afterCardsScore) { (score, card) =>
      val rankApplied = card.getRank.applyToScore(score, null, cards) // Pasamos null para joker porque lo aplicamos después
      card.getSuits.applyToScore(rankApplied, null, cards)
    }

    val afterJokers = jokers.foldLeft(afterRanksSuits) { (score, joker) =>
      joker.applyToScore(score, cards)
    }

    afterJokers
  }
}
