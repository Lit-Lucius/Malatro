package model.Tarea_1

class Jokers(val name: String) extends IJokers{
  var mult=0
  def effect(): Unit ={
    if (name == "Greedy Joker")
      for ("Diamond" in Hand) <- mult+=3
    else if  
  }
}