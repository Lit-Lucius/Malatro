package model.Tarea_1.PlayableCards

import model.Tarea_1.Ranks.IRank
import model.Tarea_1.Suits.ISuits

trait ICards {
  def getValue: Int 
  def getOrder: Set[Int]
  def getSuits: ISuits
  def get_Type: String
  def getRank: IRank
}
