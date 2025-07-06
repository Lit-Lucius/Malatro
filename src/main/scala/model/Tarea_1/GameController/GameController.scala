package model.Tarea_1.GameController

import model.Tarea_1.Hand.{Hand, IHand}
import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards

/**
 * This is the main class to move de game
 * There are 3 states, Waiting for start, Playing and End game
 * The idea is when the game start, the state moves from Waiting for start to playing
 * and keep playing with any action
 * When there are no more plays, the game is over, and moves to game over state
 */
class GameController {
  private val hand: IHand = new Hand(Set.empty, Set.empty)

  var state: GameState = new WaitingForStart(this)

  def startGame(): Unit = state.startGame()
  def playCards(cards: Set[ICards]): Unit = state.playCards(cards)
  def discardCards(cards: Set[ICards]): Unit = state.discardCards(cards)
  def endGame(): Unit = state.endGame()

  def getHand: IHand = hand

  def resetGame(): Unit = {
    hand.getCards.foreach(c => hand.discard(Set(c)))
    hand.getJokers.foreach(j => hand.removeJokers(j))
    state = new WaitingForStart(this)
  }
}


