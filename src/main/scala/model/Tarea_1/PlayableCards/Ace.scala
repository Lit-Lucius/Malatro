package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

class Ace(val number: Int, val suit: ISuits) extends ICards{
  def value(): Int = 11

  def order(): Set[Int] = Set(1,14)

  def suits(): ISuits = suit
  
  def _type(): String = "impair"
  
  def rank(): String = "As"
}