package model.Tarea_1.PokerCombinations

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class Pair extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //ver que sean al menos 2 cartas, si no, no es un Pair
    if (cards.size < 2) {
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
}

