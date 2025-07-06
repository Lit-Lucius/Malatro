package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * Straight combination is when there are a stair of values (five consecutive values)
 * In this class there are a acejustedValues val, to adjust the ace (that can be 1 or 14 order)
 */
class Straight extends ICombinations{
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    //look if are 5 cards, if arent, cant be a straight
    if (cards.size != 5) {
      return None
    }
    //ace adjust whit auxiliary values
    val orderedCards = cards.toList.sortBy(card => card.getOrder.max)
    val orderedValues = orderedCards.map(_.getOrder.max)
    val acejustedValues = {
      if (orderedValues == List(2, 3, 4, 5, 14))
        List(1, 2, 3, 4, 5)
      else orderedValues
    }

    //look if are consecutive values
    for (i <- 0 until 4) {
      if (acejustedValues(i + 1) != acejustedValues(i) + 1) {
        return None
      }
    }
    
    Some(Score(30,4))
  }

  def applyScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}  
