package model.Tarea_1.GameController

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.TurnControl.TurnControl
import model.Tarea_1.Score.FinalScoreCalculator
import model.Tarea_1.Jokers.IJokers

class Playing(controller: GameController) extends GameState {
  
  private val turnControl = new TurnControl()
  
  private var currentCards: Set[ICards] = Set.empty
  private var currentJokers: List[IJokers] = List.empty

  override def playCards(cards: Set[ICards]): Unit = {
    try {
      if (!turnControl.CanPlayMore) {
        println("No puedes jugar más cartas en esta partida.")
        controller.endGame()
        return
      }
      
      if (!cards.subsetOf(currentCards)) {
        println("Algunas cartas a jugar no están en la mano actual.")
        return
      }
      
      currentCards = currentCards -- cards
      
      turnControl.newPlay()
      
      val score = FinalScoreCalculator.calculateFinalScore(cards, currentJokers)
      println(s"Jugaste cartas: $cards. Puntaje obtenido: Chips=${score.getChips}, Multiplicador=${score.getMultiplier}")
      
      if (!turnControl.CanPlayMore) {
        println("Se acabaron tus jugadas disponibles. Fin del juego.")
        controller.endGame()
      }

    } catch {
      case ex: Exception =>
        println(s"Error al jugar cartas: ${ex.getMessage}")
    }
  }

  override def discardCards(cards: Set[ICards]): Unit = {
    try {
      if (!turnControl.CanDiscardMore) {
        println("No puedes descartar más cartas en esta partida.")
        return
      }
      if (!cards.subsetOf(currentCards)) {
        println("Algunas cartas a descartar no están en la mano actual.")
        return
      }
      
      currentCards = currentCards -- cards
      
      turnControl.newDiscard()

      println(s"Descarte realizado: $cards")

    } catch {
      case ex: Exception =>
        println(s"Error al descartar cartas: ${ex.getMessage}")
    }
  }

  override def startGame(): Unit = println("El juego ya está en curso.")

  override def endGame(): Unit = {
    println("Terminando la partida...")
    controller.state = new GameOver(controller)
  }
  
  def setHand(cards: Set[ICards], jokers: List[IJokers]): Unit = {
    currentCards = cards
    currentJokers = jokers
  }

  def getHand: (Set[ICards], List[IJokers]) = (currentCards, currentJokers)
}

