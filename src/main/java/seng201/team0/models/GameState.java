package seng201.team0.models;

import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.expeditionModels.ExpeditionType;
import seng201.team0.models.items.Item;
import seng201.team0.services.AdventurerService;
import seng201.team0.services.GuildHallService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static java.util.Arrays.asList;

/**
 * Game state class which contains useful statistics which is used by multiple classes using same shared instance
 * Uses dependency injection between controllers and service classes and is created when app started.
 * This is so its consistence across all classes that use it (which is nearly every class)
 * Some statistics include gold, expeditions, active and reserve parties, item storage, difficulty
 */
public class GameState {

    /** String which is guild name */
    private String guildName;
    /** Integer which is gold amount */
    private int gold;
    /** Double which is difficulty */
    private double difficulty;

    /** Adventurer service to generate adventurers for setup and shop */
    private final AdventurerService adventurerService;
    /** List which contains active adventurers */
    private final List<Adventurer> activeParty;
    /** List which contains reserve adventurers  */
    private final List<Adventurer> reserveParty;

    /** List which contains items in storage */
    private final List<Item> itemStorage;

    /** Guild hall service to store shop data between screens */
    private GuildHallService guildHallService;

    /** Integer for completed expeditions */
    private int completedExpeditions;
    /** Integer for expedition amount */
    private int expeditionsAmount;

    /** List for current expedition types */
    private List<ExpeditionType> expeditionTypes;
    /** List for all expedition types */
    private final List<ExpeditionType> typeEnums = asList(ExpeditionType.class.getEnumConstants());

    /**
     * Constructor for game state.
     * Creates default values for statistics to be stored through game cycle
     */
    public GameState() {
        this.guildName = "";
        this.gold = 1000;
        this.difficulty = 1; // 1: Normal
        this.adventurerService = new AdventurerService(this, new Random()); // put random in constructor so can set rng for easier testing
        this.activeParty = new ArrayList<>();
        this.reserveParty = new ArrayList<>();
        this.itemStorage = new ArrayList<>();
        this.completedExpeditions = 0;
        this.expeditionsAmount = 5; //minimum amount
        generateExpeditionTypes();
    }

    //guild name methods

    /**
     * Getter for guild name
     * @return String which is guild name
     */
    public String getGuildName() {
        return guildName;
    }

    /**
     * Setter for guild name
     * @param name String of name to be set
     */
    public void setGuildName(String name) {
        guildName = name;
    }

    //gold methods

    /**
     * Getter for gold
     * @return integer which is amount of gold
     */
    public int getGold() {
        return gold;
    }

    /**
     * Adds amount to gold
     * @param amount integer of amount to be added
     */
    public void addGold(int amount) {
        this.gold += amount; //may need exception if amount negative
    }

    /**
     * Spend gold method which reduces gold by amount
     * Throws error if not enough gold
     * @param amount integer of amount of gold to spend
     */
    public void spendGold(int amount) {
        if (amount > gold) throw new IllegalStateException("Not enough gold");
        this.gold -= amount;
    }

    //difficulty methods

    /**
     * Getter for difficulty
     * @return double for difficulty
     */
    public double getDifficulty() {
        return this.difficulty;
    }

    /**
     * Setter for difficulty
     * @param difficulty double of difficulty selected
     */
    public void setDifficulty(double difficulty) {
        this.difficulty = difficulty;
    }



    //basic party methods

    /**
     * Getter for adventurer service which generates adventurers
     * @return adventurer service
     */
    public AdventurerService getAdventurerService() {
        return adventurerService;
    }
    /**
     * Getter for active party
     * @return List of adventurers in active party
     */
    public List<Adventurer> getActiveParty() {
        return this.activeParty;
    }

    /**
     * Adds adventurer to active party
     * Throws error if size >= 5
     * @param adventurer adventurer to be added to party
     */
    public void addToParty(Adventurer adventurer) {
        if (activeParty.size() >= 5) throw new IllegalStateException("Party full");
        activeParty.add(adventurer);
    }

    /**
     * Removes adventurer from active party
     * @param adventurer adventurer to be removed
     */
    public void removeFromParty(Adventurer adventurer) {
        activeParty.remove(adventurer);
    }

    /**
     * Getter for reserve party
     * @return List containing reserve party
     */
    public List<Adventurer> getReserveParty() {
        return this.reserveParty;
    }

    /**
     * Adds adventurer to reserve party list
     * throws error is size >= 5
     * @param adventurer adventurer to be added
     */
    public void addToReserves(Adventurer adventurer) {
        if (reserveParty.size() >= 5) throw new IllegalStateException("Reserve Party Full");
        reserveParty.add(adventurer);
    }

    /**
     * Removes adventure from reserve party list
     * @param adventurer adventurer to be removed
     */
    public void removeFromReserves(Adventurer adventurer) {
        reserveParty.remove(adventurer);
    }

    // Item methods
    /**
     * Getter for item storage
     * @return List of items in storage
     */
    public List<Item> getItemStorage() {
        return this.itemStorage;
    }

    /**
     * Adds item to item storage
     * If size >= 5 throw error
     * @param item item to be added to storage
     */
    public void addToItemStorage(Item item) {
        if (itemStorage.size() >= 5) throw new IllegalStateException("Item Storage full");
        itemStorage.add(item);
    }

    /**
     * Removes an item from item storage list
     * @param item item to be removed
     */
    public void removeFromItemStorage(Item item) {
        itemStorage.remove(item);
    }

    /**
     * Getter for guild hall service
     * Checks if there is no current guild hall service and creates a new one
     * Uses lazy initialisation, i.e. only generates a new one when needed (open shop for first time)
     * @return current guild hall service
     */

    // shop methods
    public GuildHallService getGuildHallService() {
        if (guildHallService == null) {
            guildHallService = new GuildHallService(this);
        }
        return guildHallService;
    }


    /**
     * Resets current guild hall to generate a new shop
     */
    public void resetGuildHall() {
        guildHallService = new GuildHallService(this);
    }


    // expedition methods

    /**
     * Re-sets expeditionTypes to a new randomized set of three
     * Called when we complete an Expedition
     */
    public void generateExpeditionTypes(){
        expeditionTypes = new ArrayList<>();
        Collections.shuffle(typeEnums);
        for (int i = 0; i<3; i++){
            ExpeditionType randomType = typeEnums.get(i);
            expeditionTypes.add(randomType);
        }}

    /**
     * Getter for triple of current ExpeditionTypes
     * @return List of current ExpeditionTypes
     */
    public List<ExpeditionType> getExpeditionTypes(){
        return this.expeditionTypes;
    }
    /**
     * Getter for completed expeditions
     * @return integer of completed expeditions
     */
    public int getCompletedExpeditions() {
        return completedExpeditions;
    }

    /**
     * Completes an expeditions by increasing counter by 1
     */
    public void completeExpedition() {
        this.completedExpeditions ++;
    }

    /**
     * getter for amount of expeditions
     * @return integer for expedition amounts
     */
    public int getExpeditionsAmount() {
        return expeditionsAmount;
    }

    /**
     * setter for expedition amount
     * @param amount integer for selected expedition amount
     */
    public void setExpeditionsAmount(int amount) {
        this.expeditionsAmount = amount;
    }
}
