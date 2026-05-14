package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.models.items.ItemCreator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Service class for Random Event Controller
 * Determines what random event to pull from and updates stats to game state accordingly
 * Also sets what Strings the labels should display for the controller
 */
public class RandomEventService {

    /** Game state to be used for service class */
    GameState gameState;
    /** String which is the status message of the random event */
    private String statusMessage;
    /** String which is the item name, set to blank initially */
    private String itemName = "";
    /** String which is the item description, set to blank initially */
    private String itemDescription = "";
    /** random to be used for determining random event */
    private Random rng = new Random();
    /** Item list to be used to grab a random item */
    private final ItemCreator itemCreator = new ItemCreator();

    /**
     * Constructor for random event service
     * @param gameState is the (one instance) current game state we get info required from every page
     */
    public RandomEventService(GameState gameState) {
        this.gameState = gameState;
    }

    /**
     * Randomly rolls a double between 0 and 1 and calls applyEvent
     */
    public void rollEvent() {
        applyEvent(rng.nextDouble());
    }

    /**
     * Determines what event to apply depending on roll amount.
     * 10% chance to retire an adventurer
     * 40% to get a random item
     * 60% to get a stat boost
     * @param roll double which is result of random next double.
     */
    public void applyEvent(double roll) { // followed tutors advice on splitting into different function to test without randomness
        if (roll <= 0.1 && gameState.getActiveParty().size() > 1) {
            retireAdventurer();
        } else if (roll <= 0.4 && gameState.getItemStorage().size() < 5) {
            giveItem();
        } else {
            giveStatBoost();
        }
    }

    /**
     * Gives a random adventurer in party a flat 5 stat boost to stamina and pay
     * Updates status message
     */
    private void giveStatBoost() {
        List<Adventurer> adventurers = gameState.getActiveParty();
        Adventurer adventurer = adventurers.get(rng.nextInt(adventurers.size()));
        adventurer.changeStamina(5);
        adventurer.changePerception(5);
        statusMessage = adventurer.getName() + " trained hard and study hard and gained 5 stamina and perception!";
    }

    /**
     * Gives a player an item that only applies to a single adventurer (for user choice)
     * Updates status message, item name and item description.
     */
    private void giveItem() {
        List<Item> items = new ArrayList<>(itemCreator.getAllItems().stream().filter(Item::getApplyToAdventurer).toList());
        Collections.shuffle(items);
        Item item = items.getFirst();
        statusMessage = "You found a random item!";
        itemName = item.getName();
        itemDescription = item.getDescription();
        gameState.addToItemStorage(item);
    }

    /**
     * Retires an adventurer and update status message
     */
    private void retireAdventurer() {
        List<Adventurer> adventurers = gameState.getActiveParty();
        Adventurer adventurer = adventurers.get(rng.nextInt(adventurers.size()));
        statusMessage = adventurer.getName() + " has decided to retire!";
        gameState.removeFromParty(adventurer);
    }

    /**
     * Getter for the status message
     * @return the status message
     */
    public String getStatusMessage() {
        return statusMessage;
    }

    /**
     * Getter for item name
     * @return item name that is chosen
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Getter for item description
     * @return item description that is chosen
     */
    public String getItemDescription() {
        return itemDescription;
    }
}
