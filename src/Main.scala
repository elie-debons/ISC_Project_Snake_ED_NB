import hevs.graphics.FunGraphics

import java.awt.Color
import java.util.Scanner


object Main extends App {

  val scanner: Scanner = new Scanner(System.in)
  val grid = new FunGraphics(1500,1500)
  val cote: Int = 5
  val g: Array[Array[Int]] = Array.ofDim(cote,cote)

  for(col <- g){
    for(li <- col){

    }
  }



  // Prend une case grâce à son indice et modifie son état
  def setState(tile: Int, state: Int): Int = {
  -1
  }

  // Prend une case grâce à son indice et renvoie son état
  def getState(tile: Int ): Int = {
    -1
  }


}
