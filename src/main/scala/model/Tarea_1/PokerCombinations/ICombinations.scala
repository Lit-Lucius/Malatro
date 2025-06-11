package model.Tarea_1.PokerCombinations

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.IScore

trait ICombinations {
  def evaluate(cards: Set[ICards]): Option[IScore]
  
  def applyScore(score: IScore, jokers: IJokers, playedCards: Set[ICards]): IScore
}
