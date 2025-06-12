package model.Tarea_1.Suits

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

abstract class AbstractSuit extends ISuits {
  protected val suit: String
  def getSuit: String = suit

  def applyToScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}
