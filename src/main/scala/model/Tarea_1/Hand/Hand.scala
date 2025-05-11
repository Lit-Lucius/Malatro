package model.Tarea_1.Hand

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards

class Hand(private var currentCards: Set[ICards], private var currentJokers: Set[IJokers]) extends IHand{
  //cards in hand
  def getCards: Set[ICards] = currentCards
  //jokers in hand
  def getJokers: Set[IJokers] = currentJokers
  //cards you want to play
  def playedHand(toPlay: Set[ICards]): Unit ={
    currentCards = currentCards -- toPlay
  }
  //cards you want to discard
  def discard(toDiscard: Set[ICards]): Unit ={
    currentCards = currentCards -- toDiscard
  }
  //cards you add in your hand (before discard or playing)
  def addCards(card:ICards): Unit ={
    currentCards += card
  }
  //jokers you add
  def addJokers(joker:IJokers): Unit ={
    currentJokers += joker
  }
  //jokers you remove
  def removeJokers(joker:IJokers): Unit ={
    currentJokers -= joker
  }
}
