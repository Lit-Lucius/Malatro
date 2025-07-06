package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * Three of a kind is three cards with the same value
 */
class ThreeOfAKind extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //look if are at least 3 cards, if arent, cant be a TOK
    if (cards.size < 3){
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
    //but this time with 3 same orders
    var three = false

    for ((_, count) <- counts) {
      if (count == 3) three = true
    }

    if (three){
      Some(Score(30,3))
    }
    else{
      None
    }
  }

  def applyScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}
