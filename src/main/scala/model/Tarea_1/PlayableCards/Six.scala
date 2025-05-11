package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Six(override protected val suit: ISuits) extends AbstractCards(suit) {
  protected val value: Int = 6
  protected val order: Set[Int] = Set(6)
  protected val _type: String = "pair"
  protected val rank: String = "Seis"
}
