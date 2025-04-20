package model.Tarea_1

import model.Tarea_1.Jokers.IJokers

class Joker(val name: String) extends IJokers with IScore{
  var mult=0
  var chips=0
  def effect(): Unit ={
    if (name == "Greedy Joker")
      for (i <- play.suit)
        if (i == "Diamond")
          mult+=3
    else if (name == "Devious Joker")
      //aun no se como implementar esto
    else if (name == "Even Steven")
      for (i <- play._type)
        if (i == "pair")
          mult+=4
    else if (name == "Scary Face")
      for (i <- play.number)
        if (i>10)
          chips+=30
  }
}