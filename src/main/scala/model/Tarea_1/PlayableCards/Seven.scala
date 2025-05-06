package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Seven(val number: Int, val suit: ISuits) extends ICards{
  def value(): Int = number

  def order(): Set[Int] = Set(number)

  def suits(): ISuits = suit
  
  def _type(): String = "impair"
  
  def rank(): String = "Siete"
}
