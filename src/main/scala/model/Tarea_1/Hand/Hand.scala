package model.Tarea_1.Hand

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards

class Hand(private var currentCards: Set[ICards], private var currentJokers: Set[IJokers]) extends IHand{
  def cards: Set[ICards] = currentCards
  
  def jokers: Set[IJokers] = currentJokers
  
  def playedHand(toPlay: Set[ICards]): Unit ={
    currentCards = currentCards -- toPlay
  }
  def discard(toDiscard: Set[ICards]): Unit ={
    currentCards = currentCards -- toDiscard
  }
  def addCards(card:ICards): Unit ={
    currentCards += card
  }
  def addJokers(joker:IJokers): Unit ={
    currentJokers += joker
  }
  def removeJokers(joker:IJokers): Unit ={
    currentJokers -= joker
  }
}
