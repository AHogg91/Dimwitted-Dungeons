package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;

import java.util.List;

public class CharacterManagementService {
    GameState gameState;

    public CharacterManagementService(GameState gameState) {
        this.gameState = gameState;
    }

    public void retireAdventurer(int index, boolean isMainPartySelected) {
        if (isMainPartySelected) {
            gameState.removeFromParty(gameState.getActiveParty().get(index));
        } else {
            gameState.removeFromReserves(gameState.getReserveParty().get(index));
        }
    }

    public void swapAdventurer(int adventurerIndex, boolean isMainPartySelected, int targetIndex) {

        if (isMainPartySelected) {
            Adventurer source = gameState.getActiveParty().get(adventurerIndex);

            if (targetIndex < gameState.getReserveParty().size()) {
                Adventurer target = gameState.getReserveParty().get(targetIndex);
                gameState.removeFromParty(source);
                gameState.removeFromReserves(target);
                gameState.addToReserves(source);
                gameState.addToParty(target);
            } else {
                gameState.removeFromParty(source);
                gameState.addToReserves(source);
            }
        } else {
            Adventurer source = gameState.getReserveParty().get(adventurerIndex);

            if (targetIndex < gameState.getActiveParty().size()) {
                Adventurer target = gameState.getActiveParty().get(targetIndex);
                gameState.removeFromParty(target);
                gameState.removeFromReserves(source);
                gameState.addToReserves(target);
                gameState.addToParty(source);
            } else {
                gameState.removeFromReserves(source);
                gameState.addToParty(source);
            }
        }
    }
}
