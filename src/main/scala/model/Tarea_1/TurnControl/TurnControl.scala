package model.Tarea_1.TurnControl

import model.Tarea_1.Exceptions.{InvalidIndToDiscardException, InvalidIndToPlayException, MaxCardsToDiscardException, MaxCardsToPlayException, MaxDiscardsException, MaxPlaysException, MinCardsToDiscardException, MinCardsToPlayException}

class TurnControl extends ITurnControl{
  private val maxPlays: Int = 3
  private val maxDiscards: Int = 3
  private var plays: Int = 0
  private var discards: Int = 0

  /**
   * The turn control class moves the game in turns, like every play made in the game
   */
  //new play add 1 to count
  def newPlay(): Unit={
    if(!CanPlayMore){
      throw new MaxPlaysException("Can not play more than 3 times.")
    }
    else if(CanPlayMore){
      plays+=1
    }
  }
  
  //new discard add 1 to count
  def newDiscard(): Unit={
    if (!CanDiscardMore){
      throw new MaxDiscardsException("Can not discard  more than 3 times.")
    }
    else if(CanDiscardMore){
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

  def indToPlay(indices: List[Int], maxInd: Int): Unit = {
    if(indices.isEmpty){
      throw new MinCardsToPlayException("Can not play less than 1 card.")
    }
    if(indices.length >= 5){
      throw new MaxCardsToPlayException("Can not play more than 5 cards.")
    }
    for(i <- indices){
      if(i<0 || i > maxInd){
        throw new InvalidIndToPlayException("One index is out of range.")
      }
    }
  }

  def indToDiscard(indices: List[Int], maxInd: Int): Unit = {
    if(indices.isEmpty){
      throw new MinCardsToDiscardException("Can not discard less than 1 card.")
    }
    if(indices.size >= 5){
      throw new MaxCardsToDiscardException("Can not discard more than 5 cards.")
    }
    for(i <- indices){
      if(i<0 || i > maxInd){
        throw new InvalidIndToDiscardException("One index is out of range.")
      }
    }
  }
}