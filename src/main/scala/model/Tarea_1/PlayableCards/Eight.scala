package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Eight(val suit: ISuits) extends ICards {
  def value(): Int = 8

  def order(): Set[Int] = Set(8)

  def suits(): ISuits = suit
  
  def _type(): String = "pair"
  
  def rank(): String = "Ocho"
}
