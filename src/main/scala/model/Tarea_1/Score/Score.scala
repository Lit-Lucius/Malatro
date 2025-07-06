package model.Tarea_1.Score

import model.Tarea_1.Jokers.IJokers
import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.PokerCombinations.{Evaluator, ICombinations}
import model.Tarea_1.Ranks.IRank
import model.Tarea_1.Suits.ISuits

/**
 * The basic structure to get score in the game
 */
class Score(private val chips: Int , private val mult: Int) extends IScore{
  def getChips: Int = chips //chips
  def getMultiplier: Int = mult //and multiplier
  
  private val evaluator = new Evaluator()

  def applyScore(combination: ICombinations, joker: IJokers, playedCards: Set[ICards]): IScore = {
    combination.applyScore(this, joker, playedCards)
  }
  def applyScore(rank: IRank, joker: IJokers, playedCards: Set[ICards]): IScore = {
    rank.applyToScore(this, joker, playedCards)
  }
  def applyScore(suit: ISuits, joker: IJokers, playedCards: Set[ICards]): IScore = {
    suit.applyToScore(this, joker, playedCards)
  }
  def applyScore(cards: ICards, jokers: List[IJokers], playedCards: Set[ICards]): IScore = {
    val combinationP = evaluator.evaluate(Set(cards))
    var currentScore: IScore = this
    
    if (combinationP.isDefined) {
      val (scoreFromCombination, combination) = combinationP.get
      
      var scoreT = currentScore
      var i = 0
      while (i < jokers.length) {
        scoreT = combination.applyScore(scoreT, jokers(i), Set(cards))
        i += 1
      }
      currentScore = scoreT
    }
    var j = 0
    while (j < jokers.length){
      currentScore = cards.getRank.applyToScore(currentScore, jokers(j), Set(cards))
      currentScore = cards.getSuits.applyToScore(currentScore, jokers(j), Set(cards))
      j += 1
    }
    currentScore
  }
}
