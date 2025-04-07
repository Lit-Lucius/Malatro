package model.Tarea_1

class Jokers(val name: String) extends IJokers{
  var mult=0
  var chips=0
  def effect(): Unit ={
    if (name == "Greedy Joker")
      for (i <- Hand.suit)
        if (i == "Diamond")
          mult+=3
    else if (name == "Devios Joker") 
  }
}