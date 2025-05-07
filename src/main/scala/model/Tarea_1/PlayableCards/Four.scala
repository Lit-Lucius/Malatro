package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Four(val suit: ISuits) extends ICards{
  def value(): Int = 4

  def order(): Set[Int] = Set(4)

  def suits(): ISuits = suit
  
  def _type(): String = "pair"
  
  def rank(): String = "Cuatro"
}
