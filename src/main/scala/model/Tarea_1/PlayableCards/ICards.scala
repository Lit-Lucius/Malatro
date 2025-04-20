package model.Tarea_1.PlayableCards

trait ICards {
  def value(): Int
  def order(): Int
  def suits(): String
  def _type(): String 
}
