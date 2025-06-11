package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

trait IJokers {
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore

  def applyToScore(score: IScore, playedCards: Set[ICards]): IScore
}
