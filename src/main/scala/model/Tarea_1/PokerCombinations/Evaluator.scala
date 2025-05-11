package model.Tarea_1.PokerCombinations

import model.Tarea_1.PlayableCards.{AbstractCards, ICards}
import model.Tarea_1.Score.IScore

class Evaluator {

  private val handEvaluators = List(
    // the order of hierarchy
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
    //for evaluate for every poker combination and return the first one that satisfy the combination (by hierarchy)
    for (evaluator <- handEvaluators) {
      val score = evaluator.evaluate(cards)
      if (score.isDefined) return score
    }
    None
  }
}

