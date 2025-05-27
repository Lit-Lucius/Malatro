package model.Tarea_1.TurnControl

trait ITurnControl {
  def CanPlayMore: Boolean
  def CanDiscardMore: Boolean
  def MaxCards: Int
  def MaxJokers: Int
  def ValidCard: Boolean
  def ValidJoker: Boolean
  def MaxCombination: Int
  def MaxCardsToPlay: Int
  def MinCardsToPlay: Int
  def ValidIndToPlay: Boolean
  def MaxDiscardToDo: Int
  def MinDiscardToDo: Int
  def ValidIndToDiscard: Boolean
}
