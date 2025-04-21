package model.Tarea_1.PlayableCards

class Ace(val number: Int, val suit: String) extends ICards{
  def value(): Int = 11

  def order(): Set[Int] = Set(1,14)

  def suits(): String = suit
  
  def _type(): String = "impair"
}