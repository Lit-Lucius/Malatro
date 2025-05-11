package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Ace(override protected val suit: ISuits) extends AbstractCards(suit) {
  protected val value : Int = 11
  protected val order : Set[Int] = Set(1,14)
  protected val _type: String = "impair"
  protected val rank : String = "As"
  
}