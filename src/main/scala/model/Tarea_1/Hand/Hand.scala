package model.Tarea_1.Hand

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards

class Hand extends IHand{
  def cards: Set[ICards]
  def jokers: Set[IJokers]
}
