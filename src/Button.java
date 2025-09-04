/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: creation of Buttons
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
/**
 * The BUtton class implements the main actions a player can take as buttons. Each button represents
 * a certain action that could e taken
 */
public class Button {
  private boolean active;
  private int height;
  private String label;
  protected static processing.core.PApplet processing;
  private int width;
  private int x;
  private int y;

  public Button(String label, int x, int y, int width, int height) {
    if (processing == null) {
      throw new IllegalStateException();
    }
    this.label = label;
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
  }

  public static void setProcessing(processing.core.PApplet processing) {
    Button.processing = processing;
  }

  public String getLabel() {
    return label;
  }

  public void setLabel(String label) {
    this.label = label;
  }

  public boolean isActive() {
    return active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  public void draw() {
    if (this.isActive()) {
      if (this.isMouseOver()) {
        processing.fill(150);
      } else {
        processing.fill(200);
      }
    } else {
      processing.fill(255, 51, 51);
    }
    processing.rect(x, y, width, height, 5);
    processing.fill(0);
    processing.textSize(14);
    processing.textAlign(processing.CENTER, processing.CENTER);
    processing.text(label, x + 75, y + 20);
  }

  public boolean isMouseOver() {
    if (processing.mouseX >= x && processing.mouseX <= x + width && processing.mouseY >= y
        && processing.mouseY <= y + height) {
      return true;
    }
    return false;
  }
}
