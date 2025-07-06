package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * Four of a kind combination means that there are 4 cards with the same value
 */
class FourOfAKind extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //if are less than 4 cards, cant be a FOK
    if (cards.size < 4) {
      return None
    }
    //auxiliary values (cards ordered by order and mutable map that will add the orders of cards)
    val ordered = cards.toList.sortBy(card => card.getOrder.max)
    val counts = scala.collection.mutable.Map[Int, Int]()
    
    //adding the orders in the mutable map
    for (card <- ordered) {
      val value = card.getOrder.max
      if (counts.contains(value)) {
        counts(value) += 1
      } else {
        counts(value) = 1
      }
    }

    //if an order is in the map 4 times, assigns the score
    var four = false

    for ((_, count) <- counts) {
      if (count == 4) four = true
    }

    if (four) {
      Some(Score(60, 7))
    }
    else {
      None
    }
  }

  def applyScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}

