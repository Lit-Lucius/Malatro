package model.Tarea_1.Suits

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.IScore

trait ISuits {
  def getSuit: String

  def applyToScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore
}
