package model.Tarea_1.Jokers

import model.Tarea_1.PlayableCards.ICards
import model.Tarea_1.Score.{IScore, Score}

class Greedy_Joker extends IJokers{
  def effect(playedCards: Set[ICards], baseScore: IScore): IScore ={
    var count = 0 //diamoind counter
    for (card <- playedCards){
      if (card.suits().suit == "Diamond"){
        count+=1 //for every diamond suit in playerdCards, the count add 1
      }
    }
    val multiplier = 3 * count
    new Score(baseScore.Chips(), baseScore.Multiplier() + multiplier)
  }
}
