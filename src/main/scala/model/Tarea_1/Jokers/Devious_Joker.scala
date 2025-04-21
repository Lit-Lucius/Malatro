package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class Devious_Joker extends IJokers with IScore{
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore ={
    var pairs = 0
    for(card <- playedCards){
      if(card._type() == "pair"){
        pairs+=1
      }
    }
    Score(baseScore.Chips(), baseScore.Multiplier() + (pairs*4))
  }
}
