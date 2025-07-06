package model.Tarea_1.GameController

import model.Tarea_1.PlayableCards.ICards

/**
 * The game state trait
 */
trait GameState {
  def playCards(cards: Set[ICards]): Unit
  def discardCards(cards: Set[ICards]): Unit
  def startGame(): Unit
  def endGame(): Unit
}
