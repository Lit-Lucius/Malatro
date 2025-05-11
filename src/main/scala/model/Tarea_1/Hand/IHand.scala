package model.Tarea_1.Hand

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards

trait IHand {
  def getCards: Set[ICards]
  def getJokers: Set[IJokers]
  def playedHand(toPlay: Set[ICards]): Unit
  def discard(toDiscard: Set[ICards]): Unit
  def addCards(card:ICards): Unit
  def addJokers(joker:IJokers): Unit
  def removeJokers(joker:IJokers): Unit
}

