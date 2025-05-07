package model.Tarea_1.PokerCombinations

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class Flush extends ICombinations {
  def evaluate(cards: Set[ICards]): Option[IScore] ={
    //ver si son 5 cartas, si no, no es un flush
    if(cards.size != 5){
      return None
    }

    //ver si son de la misma pinta
    val firstSuit = cards.head.suits().suit

    for (card <- cards) {
      if (card.suits().suit != firstSuit) {
        return None
      }
    }

    Some(Score(35, 4))
  }
}
