package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class Even_Steven extends IJokers{
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore ={
    var pairs = 0 //pair counter
    for(card <- playedCards){
      if(card.get_Type == "pair"){
        pairs+=1 //for every pair card in playedCards, the count add 1
      }
    }
    new Score(baseScore.getChips, baseScore.getMultiplier + (pairs*4))
  }

  def applyToScore(score: IScore, playedCards: Set[ICards]): IScore = {
    effect(playedCards, score)
  }
}
