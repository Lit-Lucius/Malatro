package model.Tarea_1.PokerCombinations

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.IScore

class Evaluator {

  private val handEvaluators = List(
    new StraightFlush(),
    new FourOfAKind(),
    new FullHouse(),
    new Flush(),
    new Straight(),
    new ThreeOfAKind(),
    new TwoPair(),
    new Pair(),
    new HighCard()
  )

  def evaluate(cards: Set[ICards]): Option[IScore] = {
    for (evaluator <- handEvaluators) {
      val score = evaluator.evaluate(cards)
      if (score.isDefined) return score
    }
    None
  }
}

