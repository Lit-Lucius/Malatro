package model

import model.Tarea_1.Cards_prov
import model.Tarea_1.Joker
import munit.FunSuite

class CardTest extends FunSuite{
  var GJ: Joker = ???
  var ES: Joker = ???
  var _Ah: Cards_prov = ???
  var _2h: Cards_prov = ???

  override def beforeEach(context: BeforeEach): Unit = {
    GJ = new Joker("Greedy Joker")
    ES = new Joker("Even Steven")
    _Ah = new Cards_prov(1, "Heart")
    _2h = new Cards_prov(2, "Spade")
  }
  test("equal trivial"){
    assertEquals(_Ah, _Ah)
    assertEquals(GJ, GJ)
    assertNotEquals(_Ah, _2h)
    assertNotEquals(GJ, ES)
  }
}
