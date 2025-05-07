package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Five(val suit: ISuits) extends ICards{
  def value(): Int = 5

  def order(): Set[Int] = Set(5)

  def suits(): ISuits = suit
  
  def _type(): String = "impair"
  
  def rank(): String = "Cinco"
}
