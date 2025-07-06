package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * When in a play are not combinations, this is the base combination, that take the highest card value in the play
 */
class HighCard extends ICombinations{
  //if no one poker combination return score, highcard return
  def evaluate(cards: Set[ICards]): Option[IScore] = {
    val ordered = cards.toList.sortBy(card => card.getOrder.max)
    val highest = ordered.last.getOrder.max //future use

    Some(Score(5, 1)) 
  }

  def applyScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}

