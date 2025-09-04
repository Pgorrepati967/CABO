/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: creation of CABO Game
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
import processing.core.PApplet;

/**
 * The CaboGame class implements the main game logic for the card game CABO. It manages the deck,
 * discard pile, players, game state, and user interactions.
 */
public class CaboGame extends processing.core.PApplet {

  /**
   * Enum representing the different action states in the game (e.g., swapping cards, peeking,
   * spying, switching).
   * 
   * This allows us to easily restrict the possible values of a variable.
   */

  private enum ActionState {
    NONE, SWAPPING, PEEKING, SPYING, SWITCHING
  }

  private ActionState actionState = ActionState.NONE;

  // provided data fields for tracking the players' moves through the game
  private ArrayList<String> gameMessages = new ArrayList<>();
  private Button[] buttons;
  private int caboPlayer;
  private int currentPlayer;
  private Deck deck;
  private Deck discard;
  private BaseCard drawnCard;
  private boolean gameOver;
  private Player[] players;
  private int selectedCardFromCurrentPlayer;

  /**
   * Launch the game window; PROVIDED. Note: the argument to PApplet.main() must match the name of
   * this class, or it won't run!
   * 
   * @param args unused
   */
  public static void main(String[] args) {
    PApplet.main("CaboGame");
  }

  /**
   * Sets up the initial window size for the game; PROVIDED.
   */
  @Override
  public void settings() {
    size(1000, 800);
  }

  /**
   * Sets up the game environment, including the font, game state, and game elements.
   */
  @Override
  public void setup() {
    textFont(createFont("Arial", 16));
    BaseCard.setProcessing(this);
    Deck.setProcessing(this);
    Button.setProcessing(this);
    deckCheck();
    deck = new Deck(Deck.createDeck());
    discard = new Deck(new ArrayList<BaseCard>());
    drawnCard = null;
    players = new Player[4];
    players[0] = new Player("Cyntra", 0, false);
    players[1] = new AIPlayer("Avalon", 1, true);
    players[2] = new AIPlayer("Balthor", 2, true);
    players[3] = new AIPlayer("Ophira", 3, true);
    currentPlayer = 0;
    caboPlayer = -1;
    selectedCardFromCurrentPlayer = -1;
    setGameStatus("Turn for " + players[currentPlayer].getName());
    for (int i = 0; i < 4; i++) {
      players[0].addCardToHand(deck.drawCard());
      players[1].addCardToHand(deck.drawCard());
      players[2].addCardToHand(deck.drawCard());
      players[3].addCardToHand(deck.drawCard());
    }
    players[0].getHand().setFaceUp(0, true);
    players[0].getHand().setFaceUp(1, true);
    buttons = new Button[5];
    buttons[0] = new Button("Draw from Deck", 50, 700, 150, 40);
    buttons[1] = new Button("Swap a Card", 220, 700, 150, 40);
    buttons[2] = new Button("Declare Cabo", 390, 700, 150, 40);
    buttons[3] = new Button("Use Action", 390 + 170, 700, 150, 40);
    buttons[4] = new Button("End Turn", 390 + 170 + 170, 700, 150, 40);
    updateButtonStates();
  }


  /**
   * Console-only output for verifying the setup of the card objects and the deck containing them
   */
  public void deckCheck() {
    ArrayList<BaseCard> deck = Deck.createDeck();
    int heartCount = 0;
    int clubCount = 0;
    int spadeCount = 0;
    int diamondCount = 0;
    int spyCount = 0;
    int peekCount = 0;
    int switchCount = 0;
    int kingRank = 0;
    for (BaseCard card : deck) {
      if (card.toString().contains("Hearts")) {
        heartCount++;
      }
      if (card.toString().contains("Clubs")) {
        clubCount++;
      }
      if (card.toString().contains("Diamonds")) {
        spadeCount++;
      }
      if (card.toString().contains("Spades")) {
        diamondCount++;
      }
      if (card instanceof ActionCard) {
        if (((ActionCard) card).getActionType().equals("peek")) {
          peekCount++;
        }
        if (((ActionCard) card).getActionType().equals("spy")) {
          spyCount++;
        }
        if (((ActionCard) card).getActionType().equals("switch")) {
          switchCount++;
        }
      }

    }
    if (deck.size() == 52) {
      System.out.println("deck size is 52: true");
    }
    for (BaseCard card : deck) {
      if (card.getRank() == -1) {
        System.out.println("King of Diamonds found");
        break;
      }
    }
    System.out.println("");
    if (spyCount == 8 && peekCount == 8 && switchCount == 8) {
      System.out.println("Found correct numbers of action cards: true");
    }
    if (heartCount == 13 && clubCount == 13 && spadeCount == 13 && diamondCount == 13) {
      System.out.println("Found correct numbers of each suit: true");
    }
  }

  /**
   * Updates the state of the action buttons based on the current game state. Activates or
   * deactivates buttons depending on whether it's the start of a player's turn, a card has been
   * drawn, or the player is an AI.
   */
  public void updateButtonStates() {
    if (currentPlayer != 0) {
      for (int i = 0; i < buttons.length; i++) {
        buttons[i].setActive(false);
      }
      return;
    }
    if (drawnCard == null) {
      buttons[0].setActive(true);
      if (caboPlayer == -1) {
        buttons[2].setActive(true);
      }

    } // else if(actionState != ActionState.NONE) { I wanted to make it so that player can only draw
      // // card once, and do one action by using actionstate as a check and only making it change
      // when // action(swapping,peeking,spying,or switching) is called and change back when end
      // turn, but it would not pass gradescope // for (int i = 0; i < buttons.length -1; i++) { //
      // buttons[i].setActive(false); // } // }
    else {
      buttons[0].setActive(false);
      buttons[2].setActive(false);
      if (drawnCard.getRank() >= 7 && drawnCard.getRank() <= 12) {
        if (drawnCard.getRank() == 7 || drawnCard.getRank() == 8) {
          buttons[3].setLabel("PEEK");
        }
        if (drawnCard.getRank() == 9 || drawnCard.getRank() == 10) {
          buttons[3].setLabel("SPY");
        }
        if (drawnCard.getRank() == 11 || drawnCard.getRank() == 12) {
          buttons[3].setLabel("SWITCH");

        }

        buttons[3].setActive(true);
      }
      buttons[1].setActive(true);
      buttons[4].setActive(true);
    }
  }

  /**
   * Renders the graphical user interface; also handles some game logic for the computer players.
   */
  @Override
  public void draw() {
    background(0, 128, 0);
    textSize(16);
    fill(255);
    text("Deck:", 520, 60);
    text("Discard Pile:", 644, 60);
    deck.draw(500, 80, false);
    discard.draw(600, 80, true);
    for (int i = 0; i < 4; i++) {
      textSize(16);
      fill(255);
      text(players[i].getName(), 50, 45 + 150 * i);

    }
    for (int i = 0; i < players.length; i++) {
      players[i].getHand().draw(60 + 150 * i);

    }
    if (currentPlayer == 0) {
      for (int i = 0; i < buttons.length; i++) {
        buttons[i].draw();
      }
    }
    if (drawnCard != null) {
      drawnCard.setFaceUp(true);
      drawnCard.draw(500, 500);
    }
    int y = 200;
    for (String message : gameMessages) {
      textSize(16);
      if (message.contains("CABO")) {
        fill(255, 128, 0);
      } else if (message.contains("switched")) {
        fill(255, 204, 153);
      } else if (message.contains("spied")) {
        fill(255, 229, 204);
      } else {
        fill(255);
      }
      text(message, width - 300, y);
      y += 20;
    }
    updateButtonStates();
    if (!gameOver && players[currentPlayer] instanceof AIPlayer) {
      performAITurn();
    }
    if (gameOver) {
      displayGameOver();
    }
  }

  /**
   * Handles mouse press events during the game. It manages user interactions with buttons (that is,
   * drawing a card, declaring CABO, swapping cards, using action cards) and updates the game state
   * accordingly.
   */
  @Override
  public void mousePressed() {
    if (!gameOver && currentPlayer == 0) {
      if (buttons[0].isActive() && buttons[0].isMouseOver()) {
        drawFromDeck();
      }
      if (buttons[1].isActive() && buttons[1].isMouseOver()) {
        actionState = ActionState.SWAPPING;
        System.out.println(actionState);
        setGameStatus("Click a card in your hand to swap it with the drawn card.");
      }
      if (buttons[2].isActive() && buttons[2].isMouseOver()) {
        declareCabo();
        nextTurn();
      }
      if (buttons[3].isActive() && buttons[3].isMouseOver()) {
        String action = buttons[3].getLabel();
        buttons[3].setLabel("Use Action");
        if (action.equals("PEEK")) {
          actionState = ActionState.PEEKING;
          System.out.println(actionState);
          setGameStatus("Click a card in your hand to peek at it.");
        }
        if (action.equals("SPY")) {
          actionState = ActionState.SPYING;
          System.out.println(actionState);
          setGameStatus("Click a card in another player's hand to spy on it.");
        }
        if (action.equals("SWITCH")) {
          actionState = ActionState.SWITCHING;
          System.out.println(actionState);
          setGameStatus(
              "Click a card from your hand, then a card from another Kingdom's hand to switch.");
        }
      }
      if (buttons[4].isActive() && buttons[4].isMouseOver()) {
        nextTurn();
      }
    }
    switch (actionState) {
      case SWAPPING -> handleCardSwap();
      case PEEKING -> handlePeek();
      case SPYING -> handleSpy();
      case SWITCHING -> handleSwitch();
      default -> {
        /* No action to be taken */ }
    }
  }

  ///////////////////////////////////// BUTTON CLICK HANDLERS /////////////////////////////////////

  /**
   * Handles the action of drawing a card from the deck. If the deck is empty, the game ends.
   * Otherwise, the drawn card is displayed in the middle of the table. The game status and button
   * states are updated accordingly.
   */
  public void drawFromDeck() {
    if (deck.size() == 0) {
      gameOver = true;
    } else {
      drawnCard = deck.drawCard();
      setGameStatus("log: " + players[currentPlayer].getName() + " drew a card.");
      buttons[0].setActive(false);
    }
  }

  /**
   * Handles the action of declaring CABO. Updates the game status to show that the player has
   * declared CABO.
   */
  public void declareCabo() {
    setGameStatus("log: " + players[currentPlayer].getName() + " declares CABO!");
    caboPlayer = currentPlayer;
    nextTurn();
  }

  ///////////////////////////////////// ACTION STATE HANDLERS /////////////////////////////////////

  /**
   * This method runs when the human player has chosen to SWAP the drawn card with one from their
   * hand. Detect if the mouse is over a card from the currentPlayer's hand and, if it is, swap the
   * drawn card with that card.
   * 
   * If the mouse is not currently over a card from the currentPlayer's hand, this method does
   * nothing.
   */
  public void handleCardSwap() {
    BaseCard temp = null;
    int index = 0;
    for (int i = 0; i < players[currentPlayer].getHand().size(); i++) {
      if (players[currentPlayer].getHand().indexOfMouseOver() == i) {
        index = i;
        temp = players[currentPlayer].getHand().swap(drawnCard, i);
        discard.addCard(temp);
        setGameStatus("log: " + "Swapped the drawn card with card " + (i + 1) + " in the hand.");
        drawnCard = null;
        actionState = ActionState.NONE;
        buttons[0].setActive(false);
        buttons[1].setActive(false);
        buttons[2].setActive(false);
        buttons[3].setLabel("Use Action");
        buttons[3].setActive(false);
        buttons[4].setActive(true);
      }
    }
    AIPlayer AI;
    for (int j = 1; j < players.length; ++j) {
      AI = (AIPlayer) players[j];
      AI.setCardKnowledge(0, index, false);
    }
  }

  /**
   * Handles the action of peeking at one of your cards. The player selects a card from their own
   * hand, which is then revealed (set face-up).
   * 
   * If the mouse is not currently over a card from the currentPlayer's hand, this method does
   * nothing.
   */
  public void handlePeek() {
    for (int i = 0; i < players[currentPlayer].getHand().size(); i++) {
      if (players[currentPlayer].getHand().indexOfMouseOver() == i) {
        players[currentPlayer].getHand().setFaceUp(i, true);
        setGameStatus("log: " + "Revealed card " + (i + 1) + " in the hand.");
        discard.addCard(drawnCard);
        drawnCard = null;
        actionState = ActionState.NONE;
        buttons[0].setActive(false);
        buttons[1].setActive(false);
        buttons[2].setActive(false);
        buttons[3].setLabel("Use Action");
        buttons[3].setActive(false);
        buttons[4].setActive(true);
      }
    }
  }

  /**
   * Handles the spy action, allowing the current player to reveal one of another player's cards.
   * The current player selects a card from another player's hand, which is temporarily revealed.
   * 
   * If the mouse is not currently over a card from another player's hand, this method does nothing.
   */
  public void handleSpy() {
    for (int i = 0; i < players.length; i++) {
      if (i != currentPlayer) {
        for (int j = 0; j < players[i].getHand().size(); j++) {
          if (players[i].getHand().indexOfMouseOver() == j) {
            players[i].getHand().setFaceUp(j, true);
            setGameStatus("log: " + "Spied on " + players[j].getName() + "'s card.");
            discard.addCard(drawnCard);
            drawnCard = null;
            actionState = ActionState.NONE;
            buttons[0].setActive(false);
            buttons[1].setActive(false);
            buttons[2].setActive(false);
            buttons[3].setLabel("Use Action");
            buttons[3].setActive(false);
            buttons[4].setActive(true);

          }
        }
      }
    }
  }


  /**
   * Handles the switch action, allowing the current player to switch one of their cards with a card
   * from another player's hand.
   * 
   * This action is performed in 2 steps, in this order: (1) select a card from the current player's
   * hand (2) select a card from another player's hand
   * 
   * If the mouse is not currently over a card, this method does nothing.
   */
  public void handleSwitch() {
    for (int i = 0; i < players[currentPlayer].getHand().size(); i++) {
      if (players[currentPlayer].getHand().indexOfMouseOver() == i) {
        selectedCardFromCurrentPlayer = i;
      }
    }
    int otherIndex = 0;
    int otherPlayer = 0;
    if (selectedCardFromCurrentPlayer != -1) {
      for (int i = 0; i < players.length; i++) {
        if (i != 0) {
          for (int j = 0; j < players[i].getHand().size(); j++) {
            if (players[i].getHand().indexOfMouseOver() == j) {
              players[currentPlayer].getHand().switchCards(selectedCardFromCurrentPlayer,
                  players[i].getHand(), j);
              setGameStatus("log: " + "Switched a card with " + players[i].getName());
              otherIndex = j;
              otherPlayer = i;
              discard.addCard(drawnCard);
              drawnCard = null;
              actionState = ActionState.NONE;
              buttons[0].setActive(false);
              buttons[1].setActive(false);
              buttons[2].setActive(false);
              buttons[3].setActive(false);
              buttons[4].setActive(true);
              boolean knowledge =
                  ((AIPlayer) players[otherPlayer]).getCardKnowledge(otherPlayer, otherIndex);
              ((AIPlayer) players[otherPlayer]).setCardKnowledge(otherPlayer, otherIndex,
                  ((AIPlayer) players[otherPlayer]).getCardKnowledge(currentPlayer,
                      selectedCardFromCurrentPlayer));
              ((AIPlayer) players[otherPlayer]).setCardKnowledge(currentPlayer,
                  selectedCardFromCurrentPlayer, knowledge);
              selectedCardFromCurrentPlayer = -1;
            }
          }
        }
      }
    }
  }

  /////////////////////////////////////////////////////////////////////////////////////////////////

  /**
   * Advances the game to the next player's turn. Hides all players' cards, updates the current
   * player, checks for game-over conditions, resets action states, and updates the UI button states
   * for the new player's turn.
   */
  public void nextTurn() {
    for (int i = 0; i < 4; i++) {
      for (int j = 0; j < 4; j++) {
        players[i].getHand().setFaceUp(j, false);
      }
    }
    if (drawnCard != null) {
      discard.addCard(drawnCard);
      drawnCard = null;
    }
    currentPlayer++;
    if (currentPlayer == 4) {
      currentPlayer = 0;
    }
    if (currentPlayer == caboPlayer) {
      gameOver = true;
    }
    setGameStatus("Turn for " + players[currentPlayer].getName());
    actionState = ActionState.NONE;
  }

  /**
   * Displays the game-over screen and reveals all players' cards. The method calculates each
   * player's score, identifies the winner, and displays a message about the game's result,
   * including cases where there is no winner.
   * 
   * We've provided the code for the GUI parts, but the logic behind this method is still TODO
   */
  public void displayGameOver() {
    // Create a dimmed background overlay
    fill(0, 0, 0, 200);
    rect(0, 0, width, height);
    fill(255);
    textSize(32);
    text("Game Over!", (float) width / 2, (float) height / 2 - 150);
    for (Player player : players) {
      for (int i = 0; i < player.getHand().size(); i++) {
        player.getHand().setFaceUp(i, true);
      }
    }
    int yPosition = height / 2 - 100;
    textSize(24);
    for (Player player : players) {
      int score = player.getHand().calcHand();
      text(player.getName() + "'s score: " + score, (float) width / 2, yPosition);
      yPosition += 30;
    }

    // TODO: check if there is a tie or a specific CABO winner (lowest score wins)
    String winner = null;
    Player lowest = players[0];
    for (int i = 1; i < players.length; i++) {
      if (players[i].getHand().calcHand() < lowest.getHand().calcHand()) {
        lowest = players[i];
      }
    }
    for (Player player : players) {
      if (player != lowest && player.getHand().calcHand() == lowest.getHand().calcHand()) {
        text("No Winner. The war starts.", (float) width / 2, yPosition + 30);
        return;
      }
    }

    winner = lowest.getName();
    text("Winner: " + winner, (float) width / 2, yPosition + 30);
  }

  /**
   * PROVIDED: Sets the current game status message and updates the message log. If the message log
   * exceeds a maximum number of messages, the oldest message is removed.
   *
   * @param message the message to set as the current game status.
   */
  private void setGameStatus(String message) {
    gameMessages.add(message);
    int MAX_MESSAGES = 15;
    if (gameMessages.size() > MAX_MESSAGES) {
      gameMessages.remove(0); // Remove the oldest message
    }
  }

  /////////////////////////////////////////////////////////////////////////////////////////////////
  // The 2 methods below this line are PROVIDED in their entirety to run the AIPlayer interactions
  // with the CABO game. Uncomment them once you are ready to add AIPlayer actions to your game!
  /////////////////////////////////////////////////////////////////////////////////////////////////

  /**
   * Performs the AI player's turn by drawing a card and deciding whether to swap, discard, or use
   * an action card. If the AI player draws a card that is better than their highest card, they swap
   * it; otherwise, they discard it. If the drawn card is an action card, the AI player performs the
   * corresponding action. If the AI player's hand value is low enough, they may declare CABO.
   */

  private void performAITurn() {
    AIPlayer aiPlayer = (AIPlayer) players[currentPlayer];
    String gameStatus = aiPlayer.getName() + " is taking their turn.";
    setGameStatus(gameStatus);

    // Draw a card from the deck
    drawnCard = deck.drawCard();
    if (drawnCard == null) {
      gameOver = true;
      return;
    }

    gameStatus = aiPlayer.getName() + " drew a card.";
    setGameStatus(gameStatus);

    // Determine if AI should swap or discard
    int drawnCardValue = drawnCard.getRank();
    int highestCardIndex = aiPlayer.getHighestIndex();
    if (highestCardIndex == -1) {
      highestCardIndex = 0;
    }
    int highestCardValue = aiPlayer.getHand().getRankAtIndex(highestCardIndex);

    // Swap if the drawn card has a lower value than the highest card in hand
    if (drawnCardValue < highestCardValue) {
      BaseCard cardInHand = aiPlayer.getHand().swap(drawnCard, highestCardIndex);
      aiPlayer.setCardKnowledge(aiPlayer.getLabel(), highestCardIndex, true);
      discard.addCard(cardInHand);
      gameStatus = aiPlayer.getName() + " swapped the drawn card with card "
          + (highestCardIndex + 1) + " in their hand.";
      setGameStatus(gameStatus);
    } else if (drawnCard instanceof ActionCard) { // Use the action card
      String actionType = ((ActionCard) drawnCard).getActionType();
      gameStatus = aiPlayer.getName() + " uses an action card: " + actionType;
      setGameStatus(gameStatus);
      performAIAction(aiPlayer, actionType);
      discard.addCard(drawnCard);
    } else { // Discard the drawn card
      discard.addCard(drawnCard);
      gameStatus = aiPlayer.getName() + " discarded the drawn card: " + drawnCard;
      setGameStatus(gameStatus);
    }

    // AI may declare Cabo if hand value is low enough
    int handValue = aiPlayer.calcHandBlind();
    if (handValue <= random(13, 21) && caboPlayer == -1) {
      declareCabo();
    }

    // Prepare for the next turn
    drawnCard = null;
    nextTurn();
  }


  /**
   * Performs the specified action for the AI player based on the drawn action card. Actions include
   * peeking at their own cards, spying on another player's card, or switching cards with another
   * player.
   *
   * @param aiPlayer   the AI player performing the action.
   * @param actionType the type of action to perform ("peek", "spy", or "switch").
   */

  private void performAIAction(AIPlayer aiPlayer, String actionType) {
    Player otherPlayer = players[0]; // Assuming Player 1 is the human player
    String gameStatus = "";
    switch (actionType) {
      case "peek" -> { // AI peeks at one of its own cards
        int unknownCardIndex = aiPlayer.getUnknownCardIndex();
        if (unknownCardIndex != -1) {
          aiPlayer.setCardKnowledge(aiPlayer.getLabel(), unknownCardIndex, true);
          gameStatus = aiPlayer.getName() + " peeked at their card " + (unknownCardIndex + 1);
          setGameStatus(gameStatus);
        }
      }
      case "spy" -> { // AI spies on one of the human player's cards
        int spyIndex = aiPlayer.getSpyIndex();
        if (spyIndex != -1) {
          aiPlayer.setCardKnowledge(0, spyIndex, true);
          gameStatus = aiPlayer.getName() + " spied on Player 1's card " + (spyIndex + 1);
          setGameStatus(gameStatus);
        }
      }
      case "switch" -> { // AI switches one of its cards with oneof the human player's cards
        int aiCardIndex = aiPlayer.getHighestIndex();
        if (aiCardIndex == -1) {
          aiCardIndex = (int) random(aiPlayer.getHand().size());
        }
        int otherCardIndex = aiPlayer.getLowestIndex(otherPlayer);
        if (otherCardIndex == -1)
          otherCardIndex = (int) random(otherPlayer.getHand().size());

        // Swap the cards between AI and the human player
        aiPlayer.getHand().switchCards(aiCardIndex, otherPlayer.getHand(), otherCardIndex);
        boolean preCardKnowledge = aiPlayer.getCardKnowledge(aiPlayer.getLabel(), aiCardIndex);
        aiPlayer.setCardKnowledge(aiPlayer.getLabel(), aiCardIndex,
            aiPlayer.getCardKnowledge(0, otherCardIndex));
        aiPlayer.setCardKnowledge(0, otherCardIndex, preCardKnowledge);

        gameStatus = aiPlayer.getName() + " switched card " + (aiCardIndex + 1) + " with "
            + otherPlayer.getName() + "'s " + (otherCardIndex + 1) + ".";
        setGameStatus(gameStatus);
      }
    }
  }


}
