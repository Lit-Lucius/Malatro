package model.Tarea_1.GameController

import model.Tarea_1.PlayableCards.ICards

class WaitingForStart(controller: GameController) extends GameState {
  def playCards(cards: Set[ICards]): Unit = println("El juego no ha comenzado aún.")
  def discardCards(cards: Set[ICards]): Unit = println("El juego no ha comenzado aún.")
  def startGame(): Unit = {
    println("Iniciando la partida...")
    controller.state = new Playing(controller)
  }
  def endGame(): Unit = println("El juego aún no ha iniciado.")
}

