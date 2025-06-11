package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.PokerCombinations.Straight
import model.Tarea_1.Score.{IScore, Score}

class Devious_Joker extends IJokers{
  def effect(playedCards: Set[ICards], baseScore: IScore) = {
    //if straight is true, the jokers add the bonus
    val straight = new Straight()
    if (straight.evaluate(playedCards).isDefined){
      new Score(baseScore.getChips + 100, baseScore.getMultiplier)
    }
    else{
      new Score(baseScore.getChips, baseScore.getMultiplier)
    }
  }

  def applyToScore(score: IScore, playedCards: Set[ICards]): IScore = {
    effect(playedCards, score)
  }
}
