/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: Class of a type of BaseCard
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
 * The ActionCard class is a subclass of BaseCard. It has a special feature where the player can
 * perform an action which is represented by actionType
 */
public class ActionCard extends BaseCard {
  private String actionType;

  public ActionCard(int rank, String suit, String actionType) {
    super(rank, suit);
    this.actionType = actionType;
  }

  public String getActionType() {
    return actionType;
  }
}
