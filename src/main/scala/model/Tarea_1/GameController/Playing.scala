package model.Tarea_1.GameController

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.FinalScoreCalculator
import model.Tarea_1.TurnControl.TurnControl

/**
 * This is the heart of the game controller, this is the state when the player is doing actions in the game
 * Is important to keep in the state in every game action
 */
class Playing(controller: GameController) extends GameState {
  private val turnControl = new TurnControl()
  private val scoreCalculator = new FinalScoreCalculator()

  override def startGame(): Unit = println("Ya está en juego, no puedes iniciar")

  override def playCards(cards: Set[ICards]): Unit = {
    try {
      if (!turnControl.CanPlayMore) {
        println("No puedes jugar mas cartas, la partida esta finalizada")
        controller.endGame()
        return
      }
      
      val handCards = controller.getHand.getCards
      cards.foreach { c =>
        if (!handCards.contains(c))
          throw new Exception("Carta a jugar no esta en la mano")
      }
      
      controller.getHand.playedHand(cards)
      turnControl.newPlay()
      
      val jokers = controller.getHand.getJokers.toList
      val score = scoreCalculator.calculateFinalScore(cards, jokers)

      println(s"Jugaste cartas: $cards con puntaje: Chips=${score.getChips}, Multiplicador=${score.getMultiplier}")

      if (!turnControl.CanPlayMore) {
        println("No quedan jugadas, la partida termina")
        controller.endGame()
      }
    } catch {
      case e: Exception => println(s"Error jugando cartas: ${e.getMessage}")
    }
  }

  override def discardCards(cards: Set[ICards]): Unit = {
    try {
      if (!turnControl.CanDiscardMore) {
        println("No puedes descartar mas cartas")
        return
      }

      val handCards = controller.getHand.getCards
      cards.foreach { c =>
        if (!handCards.contains(c))
          throw new Exception("Carta a descartar no está en la mano")
      }

      controller.getHand.discard(cards)
      turnControl.newDiscard()
      println(s"Descartaste cartas: $cards")

    } catch {
      case e: Exception => println(s"Error descartando cartas: ${e.getMessage}")
    }
  }

  override def endGame(): Unit = {
    println("La partida terminó")
    controller.state = new GameOver(controller)
  }
}


