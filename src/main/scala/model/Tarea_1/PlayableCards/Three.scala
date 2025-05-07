package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Three(val suit: ISuits) extends ICards{
  def value(): Int = 3

  def order(): Set[Int] = Set(3)

  def suits(): ISuits = suit
  
  def _type(): String = "impair"
  
  def rank(): String = "Tres"
}
