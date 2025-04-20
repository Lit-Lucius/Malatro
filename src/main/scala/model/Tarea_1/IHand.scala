package model.Tarea_1

trait IHand {
  def play(): Map[Cards_prov, Number]
  def handstatus(): Map[Cards_prov, Number]
}
