/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: BaseCard Object class
// Course: CS 300 Fall 2024
//
// Author: Praneeth Gorrepati
// Email: pgorrepati@wisc.edu
// Lecturer: Blerina Gkotse
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Persons: none
// Online Sources: docs.oracle.com and javapoint.com to check to find certain methods and understand
/////////////////////////////// what some methods did
//
//
///////////////////////////////////////////////////////////////////////////////
import java.io.File;
/**
 * The BaseCard class is one of the 52 cards that are in the standard deck. 
 */
public class BaseCard extends Object {
  private static processing.core.PImage cardBack;
  private processing.core.PImage cardImage;
  protected boolean faceUp;
  private final int HEIGHT = 70;
  protected static processing.core.PApplet processing;
  protected int rank;
  protected String suit;
  private final int WIDTH = 50;
  private int x;
  private int y;

  public BaseCard(int rank, String suit) {
    if (processing == null) {
      throw new IllegalStateException();
    }
    this.rank = rank;
    this.suit = suit;
    this.faceUp = false;
    this.cardImage = processing
        .loadImage("images" + File.separator + rank + "_of_" + suit.toLowerCase() + ".png");
    if (cardBack == null) {
      cardBack = processing.loadImage("images" + File.separator + "back.png");
    }

  }

  public static void setProcessing(processing.core.PApplet processing) {
    BaseCard.processing = processing;

  }

  public int getRank() {
    if (suit.equals("Diamonds") && rank == 13) {
      return -1;
    }
    return rank;
  }

  public void setFaceUp(boolean faceup) {
    if (faceup == true) {
      this.faceUp = true;
    } else if (faceup == false) {
      this.faceUp = false;
    }
  }

  @Override
  public String toString() {
    return this.suit + " " + this.rank;
  }

  public void draw(int xPosition, int yPosition) {
    x = xPosition;
    y = yPosition;
    processing.fill(255);
    processing.rect(xPosition, yPosition, WIDTH, HEIGHT);
    if (faceUp) {
      processing.image(cardImage, xPosition, yPosition, WIDTH, HEIGHT);
    } else {
      processing.image(cardBack, xPosition, yPosition, WIDTH, HEIGHT);
    }

  }

  public boolean isMouseOver() {
    if (processing.mouseX >= x && processing.mouseX <= x + WIDTH && processing.mouseY >= y
        && processing.mouseY <= y + HEIGHT) {
      return true;
    }
    return false;
  }
}
