/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: creation of a Player in CABO game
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
 * The Player class implements the main game logic of each Player. It manages there name and label,
 * create a hand of four cards, see if they are a computer
 */
public class Player {
  private Hand hand;
  private boolean isComputer;
  private int label;
  private String name;

  public Player(String name, int label, boolean isComputer) {
    this.name = name;
    this.label = label;
    this.isComputer = isComputer;
    hand = new Hand();
  }

  public String getName() {
    return name;
  }

  public int getLabel() {
    return label;
  }

  public Hand getHand() {
    return hand;
  }

  public boolean isComputer() {
    if (isComputer) {
      return true;
    } else {
      return false;
    }
  }

  public void addCardToHand(BaseCard card) {
    hand.addCard(card);

  }
}
