package model.Tarea_1

import model.Tarea_1.PlayableCards.ICards

class Cards_prov(val number: Int, val suit: String) extends ICards{
  def value(): Int = {
    var pts = number
    if (pts==1)
      pts = 11
    else if (pts>10)
      pts = 10
    else
      pts = number
    pts
  }

  def suits(): String = suit

  def _type(): String ={
    var typ = ""
    if (number%2 == 0)
      typ = "pair"
    else if (number>10)
      typ = "figure"
    else
      typ = "impair"
    typ  
  }
}
