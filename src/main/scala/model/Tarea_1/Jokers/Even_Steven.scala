package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * This is the even steven joker, that give 4 more multiplier for every pair card in the play
 */
class Even_Steven extends IJokers{
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore ={
    var pairs = 0 
    for(card <- playedCards){
      if(card.get_Type == "pair"){
        pairs+=1 
      }
    }
    new Score(baseScore.getChips, baseScore.getMultiplier + (pairs*4))
  }

  def applyToScore(score: IScore, playedCards: Set[ICards]): IScore = {
    effect(playedCards, score)
  }
  
  
}
