package model.Tarea_1.Ranks

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.IScore

class Rank(val _rank: String, val value: Int, val order: Set[Int], val _type: String) extends IRank {
  
  def applyToScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}