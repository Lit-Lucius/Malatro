package model.Tarea_1.GameController

import model.Tarea_1.PlayableCards.ICards

class GameController {
  var state: GameState = new WaitingForStart(this)

  def playCards(cards: Set[ICards]): Unit = state.playCards(cards)
  def discardCards(cards: Set[ICards]): Unit = state.discardCards(cards)
  def startGame(): Unit = state.startGame()
  def endGame(): Unit = state.endGame()
}

