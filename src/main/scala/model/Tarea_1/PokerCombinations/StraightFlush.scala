package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * Straigh flush is when there are a stair of values with the same suit
 */
class StraightFlush extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //look is are 5 cards, if arent, cant be a SF
    if (cards.size != 5){
      return None
    }

    //look if are the same suit
    val firstSuit = cards.head.getSuits

    for (card <- cards){
      if (card.getSuits != firstSuit){
        return None
      }
    }

    //ace adjust with auxiliary values
    val orderedCards = cards.toList.sortBy(card => card.getOrder.max)
    val orderedValues = orderedCards.map(_.getOrder.max).sorted
    val acejustedValues = {
      if (orderedValues == List(2,3,4,5,14))
        List(1,2,3,4,5)
      else orderedValues
    }

    //look if are consecutive values
    for (i <- 0 until 4){
      if (acejustedValues(i+1) != acejustedValues(i) + 1 ){
        return None
      }
    }
    
    Some(Score(100,8))
  }

  def applyScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}
