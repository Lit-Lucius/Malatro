package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits

abstract class AbstractCards(protected val suit: ISuits) extends ICards{
  protected val value: Int
  protected val order: Set[Int]
  protected val _type: String
  protected val rank: String
  
  //getters
  def getValue(): Int = value
  def getOrder(): Set[Int] = order
  def getSuits(): ISuits = suit
  def get_Type(): String = _type
  def getRank(): String = rank
}
