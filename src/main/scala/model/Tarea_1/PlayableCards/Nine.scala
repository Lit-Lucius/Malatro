package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Nine(val suit: ISuits) extends ICards{
  def value(): Int = 9

  def order(): Set[Int] = Set(9)

  def suits(): ISuits = suit
  
  def _type(): String = "impair"
  
  def rank(): String = "Nueve"
}
