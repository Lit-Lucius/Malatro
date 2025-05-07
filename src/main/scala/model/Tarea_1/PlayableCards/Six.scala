package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Six(val suit: ISuits) extends ICards{
  def value(): Int = 6

  def order(): Set[Int] = Set(6)

  def suits(): ISuits = suit
  
  def _type(): String = "pair"
  
  def rank(): String = "Seis"
}
