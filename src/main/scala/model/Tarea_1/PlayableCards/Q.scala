package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Q(override protected val suit: ISuits) extends AbstractCards(suit) {
  protected val value: Int = 10
  protected val order: Set[Int] = Set(12)
  protected val _type: String = "figure"
  protected val rank: String = "Reina"
}

