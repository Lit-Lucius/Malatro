package model.Tarea_1

trait IHand {
  def play(): Map[Cards, Number]
  def handstatus(): Map[Cards, Number]
}
