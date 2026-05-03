package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.models.items.ItemCreator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GuildHallService {

    GameState gameState;
    private final ArrayList<Adventurer> availableAdventurers = new ArrayList<>();
    private final ArrayList<Item> availableItems = new ArrayList<>();
    private final ItemCreator itemCreator = new ItemCreator();
    private List<Item> currentItems = new ArrayList<>();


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
            return BuyResult.SUCCESS_PARTY;
        }
        if (gameState.getReserveParty().size() < 5) {
            gameState.spendGold(adventurer.getHireCost());
            gameState.addToReserves(adventurer);
            return BuyResult.SUCCESS_RESERVE;
        }
        return BuyResult.FULL;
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
