package model.Tarea_1.PokerCombinations

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class HighCard extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    val ordered = cards.toList.sortBy(card => card.order().max)
    val highest = ordered.last.order().max

    Some(Score(5, 1)) 
  }
}

