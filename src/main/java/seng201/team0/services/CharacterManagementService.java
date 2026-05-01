package seng201.team0.services;

import seng201.team0.models.GameState;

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
}
