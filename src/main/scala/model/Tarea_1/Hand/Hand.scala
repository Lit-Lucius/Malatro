package model.Tarea_1.Hand

import model.Tarea_1.Exceptions.{InvalidCardException, InvalidJokerException, MaxCardsException, MaxJokersException}
import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards

class Hand(private var currentCards: Set[ICards], private var currentJokers: Set[IJokers]) extends IHand{
  //cards in hand
  def getCards: Set[ICards] = currentCards
  //jokers in hand
  def getJokers: Set[IJokers] = currentJokers
  //cards you want to play
  def playedHand(toPlay: Set[ICards]): Unit ={
    val handList = currentCards.toList
    for (card <- toPlay){
      if (!handList.contains(card)){
        throw new InvalidCardException("Card do not exist in hand.")
      }
    }
    currentCards = currentCards -- toPlay
  }
  //cards you want to discard
  def discard(toDiscard: Set[ICards]): Unit ={
    val handList = currentCards.toList
    for (card <- toDiscard){
      if (!handList.contains(card)){
        throw new InvalidCardException("Card do not exist in hand.")
      }
    }
    currentCards = currentCards -- toDiscard
  }
  //cards you add in your hand (before discard or playing)
  def addCards(card:ICards): Unit ={
    if (currentCards.size >= 8){
      throw new MaxCardsException("Can not have more than 8 cards in hand.")
    }
    currentCards += card
  }
  //jokers you add
  def addJokers(joker:IJokers): Unit ={
    if (currentJokers.size >= 2){
      throw new MaxJokersException("Can not have more than 2 jokers in hand.")
    }
    currentJokers += joker
  }
  //jokers you remove
  def removeJokers(joker:IJokers): Unit ={
    val jokerList = currentJokers.toList
    if (!jokerList.contains(joker)){
      throw new InvalidJokerException("Joker do not exist in hand.")
    }
    currentJokers -= joker
  }
}
