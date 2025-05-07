package model.Tarea_1.PokerCombinations

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class FullHouse extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //ver que sean 5 cartas, si no, no es un full house
    if (cards.size != 5){
      return None
    }

    val ordered = cards.toList.sortBy(card => card.order().max)
    val counts = scala.collection.mutable.Map[Int, Int]()

    for (card <- ordered) {
      val value = card.order().max
      if (counts.contains(value)) {
        counts(value) += 1
      } else {
        counts(value) = 1
      }
    }
    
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
}
