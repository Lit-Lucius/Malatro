package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * Two pairs is when in the play are two pairs (haha) 
 */
class TwoPair extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //look if are at least 4 cards, if arnet, cant be a two pair
    if (cards.size < 4) {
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
    //but this time with 2 pair of two same orders (not the same)
    var pair = 0
    for ((_, count) <- counts) {
      if (count == 2) {
        pair += 1
      }
    }

    if (pair == 2) {
      Some(Score(20, 2))
    } 
    else {
      None
    }
  }

  def applyScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}


