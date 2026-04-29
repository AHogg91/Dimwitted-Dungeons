package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;

import java.util.ArrayList;

public class GuildHallService {

    GameState gameState;
    private final ArrayList<Adventurer> availableAdventurers = new ArrayList<>();


    public GuildHallService(GameState gameState) {
        this.gameState = gameState;
        generateAdventurers();
    }

    private void generateAdventurers() {
        for (int i = 0; i < 5; i++) {
            availableAdventurers.add(gameState.getAdventurerService().generateAdventurer());
        }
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
}
