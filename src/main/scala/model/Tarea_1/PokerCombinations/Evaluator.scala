package model.Tarea_1.PokerCombinations

import model.Tarea_1.PlayableCards.{AbstractCards, ICards}
import model.Tarea_1.Score.IScore

/**
 * This class make the hierarchy of the poker combinations
 */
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

  def evaluate(cards: Set[ICards]): Option[(IScore, ICombinations)] = {
   var i = 0
    while (i < handEvaluators.length){
      val combination = handEvaluators(i)
      val scoreComb = combination.evaluate(cards)
      if (scoreComb.isDefined) {
        return Some((scoreComb.get, combination))
      }
      i += 1
    }
    None
  }
}

