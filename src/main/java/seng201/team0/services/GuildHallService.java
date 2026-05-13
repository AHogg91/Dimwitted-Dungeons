package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.models.items.ItemCreator;

import java.util.*;

/**
 * Service for handling GuildHall logic.
 * Logic for generating adventurers and items, refreshing item stock, buying adventurers and items and checking if adventurer and item been bought.
 * Unlike other service classes, it is stored in gameState so we can save shop screen between hall management screen and refresh it when expedition started.
 */
public class GuildHallService {

    /** Current gameState */
    GameState gameState;
    /** Array list which contains available adventurers */
    private final ArrayList<Adventurer> availableAdventurers = new ArrayList<>();
    /** Create new itemCreator to get all items */
    private final ItemCreator itemCreator = new ItemCreator();
    /** Array list which contains available items */
    private List<Item> currentItems = new ArrayList<>();
    /** HashSet that contains adventurers purchased. Used HashSet for contains method as O(1) lookup */
    private final Set<Integer> purchasedAdventurers = new HashSet<>();  // hash set can not contain primitives, so need Integer instead of int
    /** HashSet that contains items purchased. Used HashSet for contains method as O(1) lookup */
    private final Set<Integer> purchasedItems = new HashSet<>();

    /**
     * Constructor for GuildHallService.
     * Constructs available adventurers and items.
     * @param gameState set current gameState
     */
    public GuildHallService(GameState gameState) {
        this.gameState = gameState;
        refresh();
    }

    /**
     * generates adventurers by selecting the first 5 in adventurerService in gameState.
     */
    private void generateAdventurers() {
        for (int i = 0; i < 5; i++) {
            availableAdventurers.add(gameState.getAdventurerService().generateAdventurer());
        }
    }

    /**
     * Generates items by getting all items, shuffling them and selecting the first 5.
     */
    private void generateItems() {
        List<Item> allItems = new ArrayList<>(itemCreator.getAllItems());
        Collections.shuffle(allItems);
        for (int i = 0; i < 5; i++) {
            currentItems.add(allItems.get(i));
        }
    }

    /**
     * refresh item/adventurer stock by clearing current items/adventurers and generating more
     */
    public void refresh() {
        currentItems.clear();
        purchasedItems.clear();
        availableAdventurers.clear();
        purchasedAdventurers.clear();
        generateItems();
        generateAdventurers();
    }

    /**
     * Determines if an adventurer can be bought by checking gold amount, active and reserve party size.
     * Buys item if successful.
     * @param adventurer Adventurer type, current adventurer to be bought.
     * @return enum depending on outcome of buying adventurer.
     */
    public BuyResult isBuySuccess(Adventurer adventurer) {
        if (adventurer.getHireCost() > gameState.getGold()) { //not enough gold
            return BuyResult.NOGOLD;
        }
        if (gameState.getActiveParty().size() < 5) { //bought and added to main party
            gameState.spendGold(adventurer.getHireCost());
            gameState.addToParty(adventurer);
            purchasedAdventurers.add(availableAdventurers.indexOf(adventurer));
            return BuyResult.SUCCESSPARTY;
        }
        if (gameState.getReserveParty().size() < 5) { //bought and added to reserve party
            gameState.spendGold(adventurer.getHireCost());
            gameState.addToReserves(adventurer);
            purchasedAdventurers.add(availableAdventurers.indexOf(adventurer));
            return BuyResult.SUCCESSRESERVE;
        }
        return BuyResult.FULL; //active and reserve party full
    }

    /**
     * Determines if an item can be bought by checking if you have enough gold or item storage full.
     * Uses item if it is applied to whole party.
     * @param item type Item, current item to be bought.
     * @return an enum depending on outcome of buying an item.
     */
    public BuyResult isItemBuySuccess(Item item) {
        if (item.getCost() > gameState.getGold()) { //not enough gold
            return BuyResult.NOGOLD;
        }
        if (item.getApplyToAdventurer() && gameState.getItemStorage().size() < 5) {//successfully buy item and add to storage
            gameState.spendGold(item.getCost());
            gameState.addToItemStorage(item);
            purchasedItems.add(currentItems.indexOf(item));
            return BuyResult.SUCCESSITEMSTORAGE;
        }
        if (item.getApplyWholeParty()) { //successfully buy item and applied
            PartyService partyService = new PartyService(gameState.getActiveParty());
            gameState.spendGold(item.getCost());
            partyService.changePartyStamina(item.getStamina());
            partyService.changePartyPerception(item.getPerception());
            partyService.changePartyPay(item.getPay());
            purchasedItems.add(currentItems.indexOf(item));
            return BuyResult.SUCCESSITEMAPPLIED;
        }
        return BuyResult.FULL; //item storage full
    }

    /**
     * Checks if an adventurer has been bought by seeing if purchasedAdventurer contains it
     * @param index Current adventurer index
     * @return boolean determining if an adventurer has been purchased.
     */
    public boolean isAdventurerPurchases(int index) {
        return purchasedAdventurers.contains(index);
    }

    /**
     * Checks if an item has been bought by seeing if purchasedItems contains it
     * @param index Current Item index
     * @return boolean determining if an item has been purchased.
     */
    public boolean isItemPurchases(int index) {
        return purchasedItems.contains(index);
    }

    /**
     * Getter for the list of available adventurers
     * @return availableAdventurers list.
     */
    public ArrayList<Adventurer> getAvailableAdventurers() {
        return availableAdventurers;
    }

    /**
     * Getter for the current item list
     * @return currentItems list.
     */
    public List<Item> getCurrentItems() {
        return currentItems;
    }


}
