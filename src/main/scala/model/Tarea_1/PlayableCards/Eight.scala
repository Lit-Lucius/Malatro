package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Eight(override protected val suit: ISuits) extends AbstractCards(suit) {
  protected val value: Int = 8
  protected val order: Set[Int] = Set(8)
  protected val _type: String = "pair"
  protected val rank: String = "Ocho"
}
