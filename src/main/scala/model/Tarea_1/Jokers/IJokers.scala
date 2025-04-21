package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.IScore

trait IJokers {
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore
}
