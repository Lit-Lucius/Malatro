package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Nine(override protected val suit: ISuits) extends AbstractCards(suit) {
  protected val value: Int = 9
  protected val order: Set[Int] = Set(9)
  protected val _type: String = "impair"
  protected val rank: String = "Nueve"
}
