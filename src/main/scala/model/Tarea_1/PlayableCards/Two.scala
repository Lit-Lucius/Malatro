package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Two(val suit: ISuits) extends ICards{
  def value(): Int = 2

  def order(): Set[Int] = Set(2)

  def suits(): ISuits = suit
  
  def _type(): String = "pair"
  
  def rank(): String = "Dos"
}
