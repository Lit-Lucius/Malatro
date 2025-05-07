package model.Tarea_1.PokerCombinations

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class StraightFlush extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //ver si son 5 cartas, si no, no es un straightflush
    if (cards.size != 5){
      return None
    }

    //ver si son de la misma pinta
    val firstSuit = cards.head.suits().suit

    for (card <- cards){
      if (card.suits().suit != firstSuit){
        return None
      }
    }

    //ajsute para el As
    val orderedCards = cards.toList.sortBy(card => card.order().max)
    val orderedValues = orderedCards.map(_.order().max).sorted
    val acejustedValues = {
      if (orderedValues == List(2,3,4,5,14))
        List(1,2,3,4,5)
      else orderedValues
    }

    //verificar si son cartas de orden consecutivo
    for (i <- 0 until 4){
      if (acejustedValues(i+1) != acejustedValues(i) + 1 ){
        return None
      }
    }

    //si pasa todas las pruebas, retorna los chips extra y el multiplicador
    Some(Score(100,8))
  }
}
