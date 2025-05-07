package model

import model.Tarea_1.Hand.Hand
import model.Tarea_1.Jokers.Devious_Joker
import model.Tarea_1.PlayableCards.{Ace, K, Q, Two}
import model.Tarea_1.Suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

class HandTest extends FunSuite{
  test("Agregar cartas a la mano") {
    val hand = new Hand(Set(), Set())
    val ace = new Ace(new Heart())
    hand.addCards(ace)

    assert(hand.cards.contains(ace))
  }

  test("Agregar y remover jokers") {
    val hand = new Hand(Set(), Set())
    val joker = new Devious_Joker()
    hand.addJokers(joker)

    assert(hand.jokers.contains(joker))

    hand.removeJokers(joker)
    assert(!hand.jokers.contains(joker))
  }

  test("Jugar una mano elimina las cartas") {
    val ace = new Ace(new Spade())
    val two = new Two(new Club())
    val hand = new Hand(Set(ace, two), Set())

    hand.playedHand(Set(ace))
    assert(!hand.cards.contains(ace))
    assert(hand.cards.contains(two))
  }

  test("Descartar cartas elimina correctamente") {
    val king = new K(new Diamond())
    val queen = new Q(new Diamond())
    val hand = new Hand(Set(king, queen), Set())

    hand.discard(Set(king))
    assert(!hand.cards.contains(king))
    assert(hand.cards.contains(queen))
  }
}
