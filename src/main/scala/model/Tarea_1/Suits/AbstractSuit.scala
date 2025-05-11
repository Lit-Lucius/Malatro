package model.Tarea_1.Suits

abstract class AbstractSuit extends ISuits {
  protected val suit: String
  def getSuit: String = suit
}
