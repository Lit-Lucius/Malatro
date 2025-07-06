package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * Flush combination means that every card suit in the play is the same
 */
class Flush extends ICombinations {
  def evaluate(cards: Set[ICards]): Option[IScore] ={
    //if are not 5 cards, cant be a flush
    if(cards.size != 5){
      return None
    }

    //if are not same suit, cant be a flush
    val firstSuit = cards.head.getSuits

    for (card <- cards) {
      if (card.getSuits != firstSuit) {
        return None
      }
    }
    // if pass every "if", assigns the score
    Some(Score(35, 4))
  }

  def applyScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}
