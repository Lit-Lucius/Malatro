package model.Tarea_1.Ranks

/**
 * I prefer to use ranks as objects to make easier to get 
 */
object Ranks {
  val Ace = new Rank("As", 11, Set(1, 14), "impair")
  val Two = new Rank("Dos", 2, Set(2), "pair")
  val Three = new Rank("Tres", 3, Set(3), "impair")
  val Four = new Rank("Cuatro", 4, Set(4), "pair")
  val Five = new Rank("Cinco", 5, Set(5), "impair")
  val Six = new Rank("Seis", 6, Set(6), "pair")
  val Seven = new Rank("Siete", 7, Set(7), "impair")
  val Eight = new Rank("Ocho", 8, Set(8), "pair")
  val Nine = new Rank("Nueve", 9, Set(9), "impair")
  val Ten = new Rank("Diez", 10, Set(10), "pair")
  val J = new Rank("Jota", 10, Set(11), "figure")
  val Q = new Rank("Reina", 10, Set(12), "figure")
  val K = new Rank("Rey", 10, Set(13), "figure")
}
