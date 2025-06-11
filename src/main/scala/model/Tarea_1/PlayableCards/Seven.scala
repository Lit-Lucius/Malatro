package model.Tarea_1.PlayableCards

import model.Tarea_1.Ranks.Ranks
import model.Tarea_1.Suits.ISuits

class Seven(override protected val suit: ISuits) extends AbstractCards(suit, Ranks.Seven)
