package model.Tarea_1.Suits

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * I prefer to use suits as objects, because when i try to use it like class, the main problem was
 * when i try to comapre two instances of a suit (A = new club and B = new club was not the same)
 */
abstract class AbstractSuit extends ISuits {
  protected val suit: String
  def getSuit: String = suit

  def applyToScore(score: IScore, joker: IJokers, playedCards: Set[ICards]): IScore = {
    joker.applyToScore(score, playedCards)
  }
}
