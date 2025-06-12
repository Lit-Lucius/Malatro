package model.Tarea_1.Score

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.PokerCombinations.ICombinations
import model.Tarea_1.Ranks.IRank
import model.Tarea_1.Suits.ISuits

class Score(private val chips: Int , private val mult: Int) extends IScore{
  def getChips: Int = chips //chips
  def getMultiplier: Int = mult //and multiplier 

  def applyScore(combination: ICombinations, joker: IJokers, playedCards: Set[ICards]): IScore = {
    combination.applyScore(this, joker, playedCards)
  }
  def applyScore(rank: IRank, joker: IJokers, playedCards: Set[ICards]): IScore = {
    rank.applyToScore(this, joker, playedCards)
  }
  def applyScore(suit: ISuits, joker: IJokers, playedCards: Set[ICards]): IScore = {
    suit.applyScore(this, joker, playedCards)
  }
  def applyScore(cards: ICards, jokers: List[IJokers]): IScore = {
    var currentScore: IScore = this
    var i = 0

    while (i < jokers.length) {
      val joker = jokers(i)
      currentScore = cards.getRank.applyToScore(currentScore, joker, Set(cards))
      currentScore = cards.getSuits.applyScore(currentScore, joker, Set(cards))
      i += 1
    }
    
    currentScore
  }
}
