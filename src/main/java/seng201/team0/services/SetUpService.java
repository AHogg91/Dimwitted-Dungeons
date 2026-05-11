package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;

import java.util.ArrayList;

/**
 * Handles logic used for SetUpController.
 * Includes checking if guild name valid, setting difficulty, generating adventurers and buying adventurers.
 */
public class SetUpService {

    /** Carry over same gameState from controller */
    GameState gameState;

    /** list of availableAdventurers to be used to buy initial adventurers */
    private final ArrayList<Adventurer> availableAdventurers = new ArrayList<>();

    /** Constructor for SetUpService
     * @param gameState set gameState from controller
     * Generates 5 Adventurers to be used for isBuySuccess
     */
    public SetUpService(GameState gameState) {
        this.gameState = gameState;
        generateAdventurers();
    }

    /**
     * Checks if the user inputted guildName is
     * valid if between 5 and 15 characters
     * @param name String of user inputted name
     */
    public boolean isValidGuildName(String name) {
        return name.length() >= 5 && name.length() <= 15;
    }

    /**
     * Set difficulty to gameState
     * @param difficulty Double which is difficulty percentage multiplier
     */
    public void setDifficulty(double difficulty) {
        gameState.setDifficulty(difficulty);
    }

    /**
     * Generates 5 adventurers to display for SetUpController
     */
    private void generateAdventurers() {
        for (int i = 0; i < 5; i++) {
            availableAdventurers.add(gameState.getAdventurerService().generateAdventurer());
        }
    }

    /**
     * If user has enough gold, buys adventurer
     * @param adventurer Adventurer type, adventure user wants to buy
     * @return true if success, false if not
     */
    public boolean isBuySuccess(Adventurer adventurer, int selected) {
        if (adventurer.getHireCost() <= gameState.getGold() && selected < 3) {
            gameState.spendGold(adventurer.getHireCost());
            gameState.addToParty(adventurer); //no need to check if party full as can only have max of 3 in setup
            return true;
        }
        return false;
    }

    /**
     * @param selected Integer which is amount of adventurers bought so far
     * @return returns true if selected is 3
     */
    public boolean isInitialPartyFull(int selected) {
        return selected == 3;
    }

    /**
     * @return availableAdventurers
     */
    public ArrayList<Adventurer> getAvailableAdventurers() {
        return availableAdventurers;
    }
}
