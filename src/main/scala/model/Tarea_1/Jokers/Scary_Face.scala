package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class Scary_Face extends IJokers{
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore ={
    var figures = 0 //figures counter
    for(card <- playedCards) {
      if(card.get_Type == "figure"){
        figures+=1 //for every figure in playedCards, the count add 1
      }
    }
    new Score(baseScore.getChips + (figures * 30), baseScore.getMultiplier)
  }

  def applyToScore(score: IScore, playedCards: Set[ICards]): IScore = {
    effect(playedCards, score)
  }
}
