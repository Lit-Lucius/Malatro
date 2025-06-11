package model.Tarea_1.Score

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Ranks.IRank
import model.Tarea_1.Suits.ISuits

trait IScore {
  
  def getChips: Int
  def getMultiplier: Int
  
}
