package model

object Main {
  def main(something: Array[String]): Unit = {
    val nombre = scala.io.StdIn.readLine("Ingresa tu nombre: ")
    Tarea0.greet(nombre)
  }
}
