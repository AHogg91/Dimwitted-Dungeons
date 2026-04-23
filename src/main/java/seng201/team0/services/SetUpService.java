package seng201.team0.services;

import seng201.team0.models.GameState;

public class SetUpService {

    GameState gameState;

    public SetUpService(GameState gameState) {
        this.gameState = gameState;
    }

    public boolean isValidGuildName(String name) {
        return name.length() >= 5 && name.length() <= 15;
    }

    public void setDifficulty(double difficulty) {
        gameState.setDifficulty(difficulty);
    }


}
