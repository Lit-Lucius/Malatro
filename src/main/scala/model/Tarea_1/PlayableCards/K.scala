package model.Tarea_1.PlayableCards

class K(val number: Int, val suit: String) extends ICards{
  def value(): Int = 10

  def order(): Set[Int] = Set(number)

  def suits(): String = suit

  def _type(): String = "figure"
}

