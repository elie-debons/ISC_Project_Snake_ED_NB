import hevs.graphics.FunGraphics

import java.awt.Color
import javax.swing.JRootPane

object Grid extends App
{
  // Création de la grille et définition des couleurs de bases

  val widht: Int = 1100
  val length: Int = 1200
  val squareSize: Int = 50

  val gridDisplay: FunGraphics = new FunGraphics(widht, length)

  val blueColor: Color = new Color(154, 200, 227)
  val yellowColor: Color = new Color(245, 244, 173)
  val purpleColor: Color = new Color(171, 147, 189)
  val pinkColor: Color = new Color(225, 178, 190)
  val greenColor: Color = new Color(157, 200, 194)
  val greenAlternativeColor: Color = new Color(126, 212, 95)

  // Couleur de fond du tableau et dessin de fond du tableau
  gridDisplay.setColor(purpleColor)
  gridDisplay.drawFillRect(0, 0, widht, Grid.length)

  // Dessiner les carrés de la surface de jeu (20 CASES x 20 CASES)
  for (line <- 0 until 20)
  {
    for (column <- 0 until 20)
    {

      // Alterner la couleur des carés
      if ((line + column) % 2 == 1)
      {
        gridDisplay.setColor(greenColor)
      }
      else
      {
        gridDisplay.setColor(greenAlternativeColor)
      }

      gridDisplay.drawFillRect(50, 150, squareSize, squareSize)
    }
  }


}
