package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Q(val suit: ISuits) extends ICards{
  def value(): Int = 10

  def order(): Set[Int] = Set(12)

  def suits(): ISuits = suit
  
  def _type(): String = "figure"
  
  def rank(): String = "Reina"
}

