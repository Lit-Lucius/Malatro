package model.Tarea_1.PlayableCards

class Three(val number: Int, val suit: String) extends ICards{
  def value(): Int = number

  def order(): Set[Int] = Set(number)

  def suits(): String = suit

  def _type(): String = "impair"
}
