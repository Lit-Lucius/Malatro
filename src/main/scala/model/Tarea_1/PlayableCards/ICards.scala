package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

trait ICards {
  def value(): Int
  def order(): Set[Int]
  def suits(): ISuits
  def _type(): String 
  def rank(): String
}
