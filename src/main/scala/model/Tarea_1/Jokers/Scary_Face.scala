package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class Scary_Face extends IJokers with IScore{
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore ={
    var figures = 0
    for(card <- playedCards) {
      if(card._type() == "figure"){
        figures+=1
      }
    }
    Score(baseScore.Chips() + (figures * 30), baseScore.Multiplier())
  }
}
