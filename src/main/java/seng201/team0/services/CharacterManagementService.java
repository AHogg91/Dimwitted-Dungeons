package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;

import java.util.List;

/**
 * Service class for handling logic for character management.
 * Logic for retiring adventures, swapping adventurers, selling items, equipping items.
 * Also handles checking if you can retire adventurer and if active party is empty.
 */
public class CharacterManagementService {
    /** Carry over gameState from controller */
    GameState gameState;

    /**
     * Constructor for adventurer service
     * @param gameState set gameState from controller
     */
    public CharacterManagementService(GameState gameState) {
        this.gameState = gameState;
    }

    /**
     * Retires an adventurer by removing it from active or reserve adventurer list.
     * @param adventurerIndex integer of current selected adventurer index
     * @param isMainPartySelected true if user selected an adventurer from active party
     */
    public void retireAdventurer(int adventurerIndex, boolean isMainPartySelected) {
        if (isMainPartySelected) {
            gameState.removeFromParty(gameState.getActiveParty().get(adventurerIndex));
        } else {
            gameState.removeFromReserves(gameState.getReserveParty().get(adventurerIndex));
        }
    }

    /**
     * Swaps an adventurer between active and reserve party (or simply remove and add if selected no adventurer).
     * Checks if main party selected and sets source list to active party and target list to reserve party.
     * Else, reverse of it.
     * Checks if user selected an adventurer to swap with and then swaps them.
     * Else, simply remove adventurer from source and add it to target.
     * @param adventurerIndex integer of current selected adventurer index
     * @param isMainPartySelected true if user selected an adventurer from active party
     * @param targetIndex integer index of what the user wants adventurer to swap with
     */
    public void swapAdventurer(int adventurerIndex, boolean isMainPartySelected, int targetIndex) {
        List<Adventurer> sourceList;
        List<Adventurer> targetList;
        if (isMainPartySelected) { //if user selected an active party member
            sourceList = gameState.getActiveParty();
            targetList = gameState.getReserveParty();
        } else { //if user selected a reserve party member
            sourceList = gameState.getReserveParty();
            targetList = gameState.getActiveParty();
        }
        Adventurer source = sourceList.get(adventurerIndex);
        if (targetIndex < targetList.size()) { //user clicked on an adventurer so swap source with target
            Adventurer target = targetList.get(targetIndex);
            sourceList.remove(source);
            targetList.remove(target);
            sourceList.add(target);
            targetList.add(source);
        } else { //user clicked on blank adventurer, simply add to target list
            sourceList.remove(source);
            targetList.add(source);
        }
    }

    /**
     * Sells item
     * Adds gold by item cost
     * Then remove item from storage
     * @param item Item type, item selected
     */
    public void sellItem(Item item) {
        gameState.addGold(item.getCost());
        gameState.removeFromItemStorage(item);
    }

    /**
     * Equips an item to an adventurer
     * Determines if adventurer is active or reserve party
     * Then change adventurer stats by item stats
     * Removes item from storage
     * @param adventurerIndex Integer of current selected adventurer index
     * @param itemIndex Integer of current selected item index
     * @param isMainPartySelected true if user selected an adventurer from active party
     */
    public void equipItem(int adventurerIndex, int itemIndex, boolean isMainPartySelected) {
        Item item = gameState.getItemStorage().get(itemIndex);
        Adventurer adventurer;
        if (isMainPartySelected) {
            adventurer = gameState.getActiveParty().get(adventurerIndex);
        } else {
            adventurer = gameState.getReserveParty().get(adventurerIndex);
        }
        adventurer.changeStamina(item.getStamina());
        adventurer.changePerception(item.getPerception());
        adventurer.changePay(item.getPay());
        gameState.removeFromItemStorage(item);
    }

    /**
     * Checks if you can retire an adventurer
     * If from main party, check that active party is not less than equal to 1
     * Else, check active party is not empty or reserve party is not less than equal to 1
     * @param isMainPartySelected true if user selected an adventurer from active party
     * @return true if you can retire adventurer
     */
    public boolean ifRetire(boolean isMainPartySelected) {
        if (isMainPartySelected) {
            return !(gameState.getActiveParty().size() <= 1);
        }
        return !isActivePartyEmpty() || !(gameState.getReserveParty().size() <= 1);
    }

    /**
     * Checks if active party is empty
     * @return true if active party empty
     */
    public boolean isActivePartyEmpty() {
        return gameState.getActiveParty().isEmpty();
    }
}
