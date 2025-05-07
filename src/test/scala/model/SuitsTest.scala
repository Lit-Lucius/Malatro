package model

import model.Tarea_1.Suits.{Diamond, Heart, Club, Spade}
import munit.FunSuite

class SuitsTest extends FunSuite{
  // testing correct suit names
  test("Diamond suit returns correct name") {
    val diamond = new Diamond()
    assert(diamond.suit == "Diamond")
  }

  test("Heart suit returns correct name") {
    val heart = new Heart()
    assert(heart.suit == "Heart")
  }

  test("Club suit returns correct name") {
    val club = new Club()
    assert(club.suit == "Club")
  }

  test("Spade suit returns correct name") {
    val spade = new Spade()
    assert(spade.suit == "Spade")
  }
}
