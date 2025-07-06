package model.Tarea_1.GameController

import model.Tarea_1.PlayableCards.ICards

/**
 *This is the game over state, with its corresponding prints
 */
class GameOver(controller: GameController) extends GameState {
  def playCards(cards: Set[ICards]): Unit = println("La partida termino, no se pueden jugar cartas")
  def discardCards(cards: Set[ICards]): Unit = println("La partida termino, no se pueden descartar cartas")
  def startGame(): Unit = println("La partida ya termino")
  def endGame(): Unit = println("La partida ya está terminada")
}

