package seng201.team0.models;

import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.items.Item;
import seng201.team0.services.AdventurerService;
import seng201.team0.services.GuildHallService;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Basic gameState class
 * Need item class to finish
 * decide on difficulty amount
 * may need to change throwing exceptions but ok for now
 */
public class GameState {

    private String guildName;
    private int gold;
    private double difficulty;

    private final AdventurerService adventurerService;
    private final List<Adventurer> activeParty;
    private final List<Adventurer> reserveParty;

    private final List<Item> itemStorage;

    private GuildHallService guildHallService;

    private int completedExpeditions;
    private int expeditionsAmount;

    private ArrayList<Expedition> allExpeditions;

    public GameState() {
        this.guildName = "";
        this.gold = 1000; //can change starting amount later
        this.difficulty = 1; // 1: Normal, we need to decide value for hard/easy
        this.adventurerService = new AdventurerService(this, new Random());
        this.activeParty = new ArrayList<>();
        this.reserveParty = new ArrayList<>();
        this.itemStorage = new ArrayList<>();
        this.completedExpeditions = 0;
        this.expeditionsAmount = 5; //minimum amount
    }

    //guild name methods
    public String getGuildName() {
        return guildName;
    }
    public void setGuildName(String name) {
        guildName = name;
    }

    //gold methods
    public int getGold() {
        return gold;
    }
    public void addGold(int amount) {
        this.gold += amount; //may need exception if amount negative
    }
    public void spendGold(int amount) {
        if (amount > gold) throw new IllegalStateException("Not enough gold");
        this.gold -= amount;
    }

    //difficulty methods
    public double getDifficulty() {
        return this.difficulty;
    }
    public void setDifficulty(double difficulty) {
        this.difficulty = difficulty;
    }

    public AdventurerService getAdventurerService() {
        return adventurerService;
    }

    //basic party methods
    public List<Adventurer> getActiveParty() {
        return this.activeParty;
    }
    public void addToParty(Adventurer adventurer) {
        if (activeParty.size() >= 5) throw new IllegalStateException("Party full");
        activeParty.add(adventurer);
    }
    public void removeFromParty(Adventurer adventurer) {
        activeParty.remove(adventurer);
    }

    public List<Adventurer> getReserveParty() {
        return this.reserveParty;
    }
    public void addToReserves(Adventurer adventurer) {
        if (reserveParty.size() >= 5) throw new IllegalStateException("Reserve Party Full");
        reserveParty.add(adventurer);
    }
    public void removeFromReserves(Adventurer adventurer) {
        reserveParty.remove(adventurer);
    }

    public List<Item> getItemStorage() {
        return this.itemStorage;
    }
    public void addToItemStorage(Item item) {
        if (itemStorage.size() >= 5) throw new IllegalStateException("Item Storage full");
        itemStorage.add(item);
    }
    public void removeFromItemStorage(Item item) {
        itemStorage.remove(item);
    }

    public GuildHallService getGuildHallService() {
        if (guildHallService == null) {
            guildHallService = new GuildHallService(this);
        }
        return guildHallService;
    }

    public void resetGuildHall() {
        guildHallService = new GuildHallService(this);
    }


    //expedition methods
    public int getCompletedExpeditions() {
        return completedExpeditions;
    }
    public void completeExpedition() {
        this.completedExpeditions ++;
    }
    public int getExpeditionsAmount() {
        return expeditionsAmount;
    }
    public void setExpeditionsAmount(int amount) {
        this.expeditionsAmount = amount;
    }







}
