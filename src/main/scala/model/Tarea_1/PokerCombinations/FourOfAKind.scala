package model.Tarea_1.PokerCombinations

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class FourOfAKind {
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //ver que sean al menos 4 cartas, si no, no es un Four of a kind
    if (cards.size < 4) {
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
}

