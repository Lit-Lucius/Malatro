package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Ten(val suit: ISuits) extends ICards{
  def value(): Int = 10

  def order(): Set[Int] = Set(10)

  def suits(): ISuits = suit
  
  def _type(): String = "pair"
  
  def rank(): String = "Diez"
}
