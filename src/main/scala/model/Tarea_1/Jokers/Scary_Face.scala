package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

/**
 * This is the scary face joker, that give 30 more chips for every figure card in the play
 */
class Scary_Face extends IJokers{
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore ={
    var figures = 0 
    for(card <- playedCards) {
      if(card.get_Type == "figure"){
        figures+=1 
      }
    }
    new Score(baseScore.getChips + (figures * 30), baseScore.getMultiplier)
  }

  def applyToScore(score: IScore, playedCards: Set[ICards]): IScore = {
    effect(playedCards, score)
  }
}
