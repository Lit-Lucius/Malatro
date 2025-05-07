package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Seven(val suit: ISuits) extends ICards{
  def value(): Int = 7

  def order(): Set[Int] = Set(7)

  def suits(): ISuits = suit
  
  def _type(): String = "impair"
  
  def rank(): String = "Siete"
}
