package model.Tarea_1.GameController

import model.Tarea_1.PlayableCards.ICards

class GameOver(controller: GameController) extends GameState {
  def playCards(cards: Set[ICards]): Unit = println("La partida terminó, no se pueden jugar cartas.")
  def discardCards(cards: Set[ICards]): Unit = println("La partida terminó, no se pueden descartar cartas.")
  def startGame(): Unit = println("La partida ya terminó.")
  def endGame(): Unit = println("La partida ya está terminada.")
}

