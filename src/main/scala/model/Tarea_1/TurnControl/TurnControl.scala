package model.Tarea_1.TurnControl

//for future 
class TurnControl extends ITurnControl{
  private val maxPlays: Int = 3
  private val maxDiscards: Int = 3
  private var plays: Int = 0
  private var discards: Int = 0
  
  //new play add 1 to count
  def newPlay(): Unit={
    if(CanPlayMore){
      plays+=1
    }
  } 
  
  //new discard add 1 to count
  def newDiscard(): Unit={
    if(CanDiscardMore){
      discards+=1
    }
  }
  
  //can play if plays < 3
  def CanPlayMore: Boolean ={
    if(plays < maxPlays){
      true
    }
    else{
      false
    }
  }
  
  //can discard if discards < 3
  def CanDiscardMore: Boolean ={
    if(discards < maxDiscards){
      true
    }
    else{
      false
    }
  }
  
  //to reset the game (you lose or win)
  def reset(): Unit={
    plays = 0
    discards = 0
  } 
  
}