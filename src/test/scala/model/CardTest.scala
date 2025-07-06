package model

import model.Tarea_1.PlayableCards.{Ace, Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten, J, Q, K}
import model.Tarea_1.Suits.{Diamond, Heart}
import munit.FunSuite

class CardTest extends FunSuite{
val diamond = Diamond
val heart = Heart

  /**
   * Initalizing cards
   */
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

  /**
   * test for every single card
   */
  test("Ace") {
    assert(ace.getValue == 11)
    assert(ace.getOrder == Set(1, 14))
    assert(ace.getSuits == diamond)
    assert(ace.get_Type == "impair")
    assert(ace.getRank._rank == "As")
  }

  test("Two") {
    assert(two.getValue == 2)
    assert(two.getOrder == Set(2))
    assert(two.getSuits == heart)
    assert(two.get_Type == "pair")
    assert(two.getRank._rank == "Dos")
  }

  test("Three") {
    assert(three.getValue == 3)
    assert(three.getOrder == Set(3))
    assert(three.getSuits == diamond)
    assert(three.get_Type == "impair")
    assert(three.getRank._rank == "Tres")
  }

  test("Four") {
    assert(four.getValue == 4)
    assert(four.getOrder == Set(4))
    assert(four.getSuits == heart)
    assert(four.get_Type == "pair")
    assert(four.getRank._rank == "Cuatro")
  }

  test("Five") {
    assert(five.getValue == 5)
    assert(five.getOrder == Set(5))
    assert(five.getSuits == diamond)
    assert(five.get_Type == "impair")
    assert(five.getRank._rank == "Cinco")
  }

  test("Six") {
    assert(six.getValue == 6)
    assert(six.getOrder == Set(6))
    assert(six.getSuits == heart)
    assert(six.get_Type == "pair")
    assert(six.getRank._rank == "Seis")
  }

  test("Seven") {
    assert(seven.getValue == 7)
    assert(seven.getOrder == Set(7))
    assert(seven.getSuits == diamond)
    assert(seven.get_Type == "impair")
    assert(seven.getRank._rank == "Siete")
  }

  test("Eight") {
    assert(eight.getValue == 8)
    assert(eight.getOrder == Set(8))
    assert(eight.getSuits == heart)
    assert(eight.get_Type == "pair")
    assert(eight.getRank._rank == "Ocho")
  }

  test("Nine") {
    assert(nine.getValue == 9)
    assert(nine.getOrder == Set(9))
    assert(nine.getSuits == diamond)
    assert(nine.get_Type == "impair")
    assert(nine.getRank._rank == "Nueve")
  }

  test("Ten") {
    assert(ten.getValue == 10)
    assert(ten.getOrder == Set(10))
    assert(ten.getSuits == heart)
    assert(ten.get_Type == "pair")
    assert(ten.getRank._rank == "Diez")
  }

  test("J") {
    assert(jack.getValue == 10)
    assert(jack.getOrder == Set(11))
    assert(jack.getSuits == diamond)
    assert(jack.get_Type == "figure")
    assert(jack.getRank._rank == "Jota")
  }

  test("Q") {
    assert(queen.getValue == 10)
    assert(queen.getOrder == Set(12))
    assert(queen.getSuits == heart)
    assert(queen.get_Type == "figure")
    assert(queen.getRank._rank == "Reina")
  }

  test("K") {
    assert(king.getValue == 10)
    assert(king.getOrder == Set(13))
    assert(king.getSuits == diamond)
    assert(king.get_Type == "figure")
    assert(king.getRank._rank == "Rey")
  }
}
