package model

import model.Tarea_1.Hand.Hand
import model.Tarea_1.Jokers.Devious_Joker
import model.Tarea_1.PlayableCards.{Ace, K, Q, Two}
import model.Tarea_1.Suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

class HandTest extends FunSuite{
  //testing every function in hand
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
}
