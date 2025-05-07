package model.Tarea_1.TurnControl

class TurnControl extends ITurnControl{
  private val maxPlays: Int = 3
  private val maxDiscards: Int = 3
  private var plays: Int = 0
  private var discards: Int = 0
  
  def newPlay(): Unit={
    if(CanPlayMore){
      plays+=1
    }
  } 
  
  def newDiscard(): Unit={
    if(CanDiscardMore){
      discards+=1
    }
  }
  
  def CanPlayMore: Boolean ={
    if(plays < maxPlays){
      true
    }
    else{
      false
    }
  }
  
  def CanDiscardMore: Boolean ={
    if(discards < maxDiscards){
      true
    }
    else{
      false
    }
  }
  
  def reset(): Unit={
    plays = 0
    discards = 0
  }
}