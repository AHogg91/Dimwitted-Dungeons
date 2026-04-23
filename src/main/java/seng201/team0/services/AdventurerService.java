package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.NamePool;

import java.util.Random;

public class AdventurerService {

    private final GameState gameState;
    private final NamePool namePool;
    Random rng = new Random();

    public AdventurerService(GameState gameState) {
        this.gameState = gameState;
        this.namePool = new NamePool();
    }

    public Adventurer generateAdventurer() {
        double difficulty = gameState.getDifficulty();

        String name = namePool.nextName();
        int stamina = (int) ((rng.nextInt(40) + 10) * difficulty);
        int perception = (int) ((rng.nextInt(40) + 10) * difficulty);
        int hireCost = (int) ((rng.nextInt(150) + 100) / difficulty);
        int pay = (int) ((rng.nextInt(40) + 10) / difficulty);

        return new Adventurer(name, stamina, perception, hireCost, pay);
    }
}
