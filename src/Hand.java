/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: methods to manage a Players four cards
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
import java.util.ArrayList;
/**
 * The Hand class implements the main game logic each players four cards. It manages the hand,
 * and the cards inside of it.
 */
public class Hand extends Deck {

  private final int HAND_SIZE = 4;

  public Hand() {

    super(new ArrayList<BaseCard>());
  }

  @Override
  public void addCard(BaseCard card) {
    if (this.cardList.size() == HAND_SIZE) {
      throw new IllegalStateException();
    } else {
      this.cardList.add(card);
    }

  }

  public BaseCard swap(BaseCard newCard, int index) {
    BaseCard replace = cardList.get(index);
    this.cardList.set(index, newCard);
    return replace;
  }

  public void switchCards(int myIndex, Hand otherHand, int otherIndex) {
    BaseCard myCard = this.cardList.get(myIndex);
    BaseCard otherCard = otherHand.cardList.get(otherIndex);
    this.cardList.set(myIndex, otherCard);
    otherHand.cardList.set(otherIndex, myCard);
  }

  public void setFaceUp(int index, boolean faceUp) {
    this.cardList.get(index).setFaceUp(faceUp);
  }

  public void draw(int y) {
    for (int i = 0; i < this.cardList.size(); i++) {
      cardList.get(i).draw(50 + 60 * i, y);
    }

  }

  public int indexOfMouseOver() {
    for (int i = 0; i < this.cardList.size(); i++) {
      if (cardList.get(i).isMouseOver()) {
        return i;
      }
    }
    return -1;

  }

  public int getRankAtIndex(int index) {
    return this.cardList.get(index).getRank();
  }

  public int calcHand() {
    int value = 0;
    for (BaseCard base : this.cardList) {
      value += base.getRank();
    }
    return value;
  }
}

