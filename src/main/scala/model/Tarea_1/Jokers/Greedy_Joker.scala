package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}
import model.Tarea_1.Suits.Diamond

class Greedy_Joker extends IJokers{
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore ={
    var count = 0 //diamond counter
    for (card <- playedCards){
      if (card.getSuits == Diamond){
        count+=1 //for every diamond suit in playerdCards, the count add 1
      }
    }
    val multiplier = 3 * count
    new Score(baseScore.getChips, baseScore.getMultiplier + multiplier)
  }

  def applyToScore(score: IScore, playedCards: Set[ICards]): IScore = {
    effect(playedCards, score)
  }
}
