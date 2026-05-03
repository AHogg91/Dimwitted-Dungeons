package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.models.items.ItemCreator;

import java.util.*;

public class GuildHallService {

    GameState gameState;
    private final ArrayList<Adventurer> availableAdventurers = new ArrayList<>();
    private final ItemCreator itemCreator = new ItemCreator();
    private List<Item> currentItems = new ArrayList<>();
    private final Set<Integer> purchasedAdventurers = new HashSet<>();
    private final Set<Integer> purchasedItems = new HashSet<>();

    public GuildHallService(GameState gameState) {
        this.gameState = gameState;
        generateAdventurers();
        refresh();
    }

    private void generateAdventurers() {
        for (int i = 0; i < 5; i++) {
            availableAdventurers.add(gameState.getAdventurerService().generateAdventurer());
        }
    }

    private void generateItems() {
        List<Item> allItems = new ArrayList<>(itemCreator.getAllItems());
        Collections.shuffle(allItems);
        for (int i = 0; i < 5; i++) {
            currentItems.add(allItems.get(i));
        }
    }

    public void refresh() {
        currentItems.clear();
        generateItems();
    }

    public BuyResult isBuySuccess(Adventurer adventurer) {
        if (adventurer.getHireCost() > gameState.getGold()) {
            return BuyResult.NO_GOLD;
        }
        if (gameState.getActiveParty().size() < 5) {
            gameState.spendGold(adventurer.getHireCost());
            gameState.addToParty(adventurer);
            purchasedAdventurers.add(availableAdventurers.indexOf(adventurer));
            return BuyResult.SUCCESS_PARTY;
        }
        if (gameState.getReserveParty().size() < 5) {
            gameState.spendGold(adventurer.getHireCost());
            gameState.addToReserves(adventurer);
            purchasedAdventurers.add(availableAdventurers.indexOf(adventurer));
            return BuyResult.SUCCESS_RESERVE;
        }
        return BuyResult.FULL;
    }

    public BuyResult isItemBuySuccess(Item item) {
        if (item.getCost() > gameState.getGold()) {
            return BuyResult.NO_GOLD;
        }
        if (item.getApplyToAdventurer() && gameState.getItemStorage().size() < 5) {
            gameState.spendGold(item.getCost());
            gameState.addToItemStorage(item);
            purchasedItems.add(currentItems.indexOf(item));
            return BuyResult.SUCCESS_ITEM_STORAGE;
        }
        if (item.getApplyWholeParty()) {
            PartyService partyService = new PartyService(gameState.getActiveParty());
            gameState.spendGold(item.getCost());
            partyService.changePartyStamina(item.getStamina());
            partyService.changePartyPerception(item.getPerception());
            partyService.changePartyPay(item.getPay());
            purchasedItems.add(currentItems.indexOf(item));
            return BuyResult.SUCCESS_ITEM_APPLIED;
        }
        return BuyResult.FULL;
    }

    public boolean isAdventurerPurchases(int index) {
        return purchasedAdventurers.contains(index);
    }

    public boolean isItemPurchases(int index) {
        return purchasedItems.contains(index);
    }

    /**
     * @return availableAdventurers
     */
    public ArrayList<Adventurer> getAvailableAdventurers() {
        return availableAdventurers;
    }

    public List<Item> getCurrentItems() {
        return currentItems;
    }


}
