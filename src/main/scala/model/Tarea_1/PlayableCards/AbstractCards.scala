package model.Tarea_1.PlayableCards

import model.Tarea_1.Suits.ISuits
import model.Tarea_1.Ranks.{IRank, Ranks}

/**
 * This is the main class for every card, whit getters to get any parameter of the card without moving it
 */
abstract class AbstractCards(protected val suit: ISuits, protected val rank: IRank) extends ICards{
  protected val value: Int = rank.value
  protected val order: Set[Int] = rank.order
  protected val _type: String = rank._type
  
  def getValue: Int = value
  def getOrder: Set[Int] = order
  def getSuits: ISuits = suit
  def get_Type: String = _type
  def getRank: IRank = rank
}
