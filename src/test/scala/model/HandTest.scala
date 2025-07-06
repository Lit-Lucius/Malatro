package model

import model.Tarea_1.Exceptions.{InvalidCardException, InvalidJokerException, MaxCardsException, MaxJokersException}
import model.Tarea_1.Hand.Hand
import model.Tarea_1.Jokers.{Devious_Joker, Even_Steven, Greedy_Joker}
import model.Tarea_1.PlayableCards.{Ace, Eight, Five, Four, K, Nine, Q, Seven, Six, Three, Two}
import model.Tarea_1.Suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

class HandTest extends FunSuite{
  /**
   * testing every function in hand
   */
  test("Add cards to hand") {
    val hand = new Hand(Set(), Set())
    val ace = new Ace(Heart)
    hand.addCards(ace)

    assert(hand.getCards.contains(ace))
  }

  test("Add and remove jokers") {
    val hand = new Hand(Set(), Set())
    val joker = new Devious_Joker()
    hand.addJokers(joker)

    assert(hand.getJokers.contains(joker))

    hand.removeJokers(joker)
    assert(!hand.getJokers.contains(joker))
  }

  test("Play hand") {
    val ace = new Ace(Spade)
    val two = new Two(Club)
    val hand = new Hand(Set(ace, two), Set())

    hand.playedHand(Set(ace))
    assert(!hand.getCards.contains(ace))
    assert(hand.getCards.contains(two))
  }

  test("Discard cards") {
    val king = new K(Diamond)
    val queen = new Q(Diamond)
    val hand = new Hand(Set(king, queen), Set())

    hand.discard(Set(king))
    assert(!hand.getCards.contains(king))
    assert(hand.getCards.contains(queen))
  }

  test("Can not add more then 8 cards") {
    val hand = new Hand(Set(new Ace(Heart), new Two(Diamond), new Three(Club), new Four(Spade), new Five(Heart), new Six(Diamond), new Seven(Club), new Eight(Spade)), Set())

    try {
      hand.addCards(new Nine(Heart))
    } catch {
      case e : MaxCardsException => println("Can not add more cards")
    }
  }
  
  test("Can not add more jokers"){
    val hand = new Hand(Set(), Set(new Devious_Joker(), new Even_Steven()))
    try {
      hand.addJokers(new Greedy_Joker())
    } catch {
      case e: MaxJokersException => println("Can not add more jokers")
    }
  }
  
  test("Can not remove jokers if you dont have it"){
    val hand = new Hand(Set(), Set())
    try {
      hand.removeJokers(Devious_Joker())
    } catch{
      case e: InvalidJokerException => ("This joker is not in your hand")
    }
  }
  
  test("Can not play a card if you dont have it"){
    val hand = new Hand(Set(new Ace(Heart), new Two(Diamond), new Three(Club), new Four(Spade), new Five(Heart), new Six(Diamond), new Seven(Club), new Eight(Spade)), Set())
    try{
      hand.playedHand(Set(new Nine(Diamond)))
    } catch{
      case e: InvalidCardException => ("This card is not in your hand")
    }
  }
  
  test("Can not discard a card if you dont have it") {
    val hand = new Hand(Set(new Ace(Heart), new Two(Diamond), new Three(Club), new Four(Spade), new Five(Heart), new Six(Diamond), new Seven(Club), new Eight(Spade)), Set())
    try {
      hand.discard(Set(new Nine(Diamond)))
    } catch {
      case e: InvalidCardException => ("This card is not in your hand")
    }
  }
}
