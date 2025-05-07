package model

import model.Tarea_1.PlayableCards.{Ace, Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten, J, Q, K}
import model.Tarea_1.Suits.{Diamond, Heart}
import munit.FunSuite

class CardTest extends FunSuite{
  val diamond = new Diamond()
  val heart = new Heart()

  // Initalizing cards
  val ace = new Ace(diamond)
  val two = new Two(heart)
  val three = new Three(diamond)
  val four = new Four(heart)
  val five = new Five(diamond)
  val six = new Six(heart)
  val seven = new Seven(diamond)
  val eight = new Eight(heart)
  val nine = new Nine(diamond)
  val ten = new Ten(heart)
  val jack = new J(diamond)
  val queen = new Q(heart)
  val king = new K(diamond)

// test for every single card
  test("Ace") {
    assert(ace.value() == 11)
    assert(ace.order() == Set(1, 14))
    assert(ace.suits() == diamond)
    assert(ace._type() == "impair")
    assert(ace.rank() == "As")
  }

  test("Two") {
    assert(two.value() == 2)
    assert(two.order() == Set(2))
    assert(two.suits() == heart)
    assert(two._type() == "pair")
    assert(two.rank() == "Dos")
  }

  test("Three") {
    assert(three.value() == 3)
    assert(three.order() == Set(3))
    assert(three.suits() == diamond)
    assert(three._type() == "impair")
    assert(three.rank() == "Tres")
  }

  test("Four") {
    assert(four.value() == 4)
    assert(four.order() == Set(4))
    assert(four.suits() == heart)
    assert(four._type() == "pair")
    assert(four.rank() == "Cuatro")
  }

  test("Five") {
    assert(five.value() == 5)
    assert(five.order() == Set(5))
    assert(five.suits() == diamond)
    assert(five._type() == "impair")
    assert(five.rank() == "Cinco")
  }

  test("Six") {
    assert(six.value() == 6)
    assert(six.order() == Set(6))
    assert(six.suits() == heart)
    assert(six._type() == "pair")
    assert(six.rank() == "Seis")
  }

  test("Seven") {
    assert(seven.value() == 7)
    assert(seven.order() == Set(7))
    assert(seven.suits() == diamond)
    assert(seven._type() == "impair")
    assert(seven.rank() == "Siete")
  }

  test("Eight") {
    assert(eight.value() == 8)
    assert(eight.order() == Set(8))
    assert(eight.suits() == heart)
    assert(eight._type() == "pair")
    assert(eight.rank() == "Ocho")
  }

  test("Nine") {
    assert(nine.value() == 9)
    assert(nine.order() == Set(9))
    assert(nine.suits() == diamond)
    assert(nine._type() == "impair")
    assert(nine.rank() == "Nueve")
  }

  test("Ten") {
    assert(ten.value() == 10)
    assert(ten.order() == Set(10))
    assert(ten.suits() == heart)
    assert(ten._type() == "pair")
    assert(ten.rank() == "Diez")
  }

  test("J") {
    assert(jack.value() == 10)
    assert(jack.order() == Set(11))
    assert(jack.suits() == diamond)
    assert(jack._type() == "figure")
    assert(jack.rank() == "Jota")
  }

  test("Q") {
    assert(queen.value() == 10)
    assert(queen.order() == Set(12))
    assert(queen.suits() == heart)
    assert(queen._type() == "figure")
    assert(queen.rank() == "Reina")
  }

  test("K") {
    assert(king.value() == 10)
    assert(king.order() == Set(13))
    assert(king.suits() == diamond)
    assert(king._type() == "figure")
    assert(king.rank() == "Rey")
  }
}
