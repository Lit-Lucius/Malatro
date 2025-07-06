import munit.FunSuite
import model.Tarea_1.GameController._
import model.Tarea_1.PlayableCards.{ICards, Two, Three}
import model.Tarea_1.Suits.Club

class GameControllerTest extends FunSuite {
  /**
   * Testing the move of states
   */
  test("Initial state") {
    val controller = new GameController()
    assert(controller.state.isInstanceOf[WaitingForStart])
  }

  test("Playing state at start game") {
    val controller = new GameController()
    controller.startGame()
    assert(controller.state.isInstanceOf[Playing])
  }

  test("Keep playing state at playing cards") {
    val controller = new GameController()
    controller.startGame()

    val cards: Set[ICards] = Set(new Two(Club), new Three(Club))
    controller.playCards(cards)
    assert(controller.state.isInstanceOf[Playing])
  }

  test("Keep playing state at discard cards") {
    val controller = new GameController()
    controller.startGame()

    val cards: Set[ICards] = Set(new Two(Club))
    controller.discardCards(cards)
    assert(controller.state.isInstanceOf[Playing])
  }

  test("Finished state") {
    val controller = new GameController()
    controller.startGame()

    controller.endGame()
    assert(controller.state.isInstanceOf[GameOver])
  }

  test("Reset game") {
    val controller = new GameController()
    controller.startGame()

    controller.getHand.addCards(new Two(Club))
    controller.resetGame()

    assert(controller.state.isInstanceOf[WaitingForStart])
    assert(controller.getHand.getCards.isEmpty)
    assert(controller.getHand.getJokers.isEmpty)
  }
}

