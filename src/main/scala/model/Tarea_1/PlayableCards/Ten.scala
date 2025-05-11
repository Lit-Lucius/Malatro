package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Ten(override protected val suit: ISuits) extends AbstractCards(suit) {
  protected val value: Int = 10
  protected val order: Set[Int] = Set(10)
  protected val _type: String = "pair"
  protected val rank: String = "Diez"
}
