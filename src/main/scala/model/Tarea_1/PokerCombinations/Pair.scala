package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * Pair combination is auto explicative, two cards with the same value
 */
class Pair extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //look if are at least 2 cards, if not, is not a pair
    if (cards.size < 2) {
      return None
    }
    //auxiliary values (cards ordered by order and mutable map that will add the orders of cards)
    val ordered = cards.toList.sortBy(card => card.getOrder.max)
    val counts = scala.collection.mutable.Map[Int, Int]()

    //same logic in four of a kind
    for (card <- ordered) {
      val value = card.getOrder.max
      if (counts.contains(value)) {
        counts(value) += 1
      } else {
        counts(value) = 1
      }
    }

    //but this time only with two same orders
    var two = false

    for ((_, count) <- counts) {
      if (count == 2) two = true
    }

    if (two) {
      Some(Score(10, 2))
    }
    else {
      None
    }
  }

  def applyScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
  
  
}

