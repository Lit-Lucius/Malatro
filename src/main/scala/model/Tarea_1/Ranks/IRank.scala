package model.Tarea_1.Ranks

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.IScore

trait IRank {
  def _rank: String
  def value: Int
  def order: Set[Int]
  def _type: String
  
  def applyToScore(score: IScore, jokers: IJokers, playedCards: Set[ICards]): IScore
}
