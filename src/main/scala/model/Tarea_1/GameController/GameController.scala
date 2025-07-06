package model.Tarea_1.GameController

import model.Tarea_1.Hand.{Hand, IHand}
import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards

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


