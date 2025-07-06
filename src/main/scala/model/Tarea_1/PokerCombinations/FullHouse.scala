package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * Full house is when in the play are a pair and a Three of a kind
 */
class FullHouse extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //if cards are not 5, cant be a FH
    if (cards.size != 5){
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
    //but this time, whit three same orders and other two same orders
    var three = false
    var two = false

    for ((_, count) <- counts) {
      if (count == 3) three = true
      if (count == 2) two = true
    }
    
    if (three && two){
      Some(Score(40,4))
    }
    else{
      None
    }
  }

  def applyScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}
