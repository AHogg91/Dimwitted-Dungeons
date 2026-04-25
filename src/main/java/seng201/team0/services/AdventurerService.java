package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.NamePool;

import java.util.Random;

/**
 * An adventurer service class to generate adventurers
 * Used for setup and shop services
 * Initialized within {@link GameState} to be used through controllers
 */
public class AdventurerService {

    /** GameState to be used for getting difficulty to scale adventurers based on it */
    private final GameState gameState;

    /** NamePool to get next adventurer names */
    private final NamePool namePool;

    /** Create rng to be used to randomize adventurer stats */
    private final Random rng;

    /**
     * Constructor for AdventurerService
     * @param gameState gameState to be used for difficulty
     * Creates new NamePool to be used for adventurer names
     */
    public AdventurerService(GameState gameState, Random rng) {
        this.gameState = gameState;
        this.namePool = new NamePool();
        this.rng = rng;
    }

    /**
     *  Generates a new adventurer
     *  Based off difficulty and some randomness
     *  Quality used so hireCost and pay are scaled based on stamina and perception amount
     * @return a new adventurer instance
     */
    public Adventurer generateAdventurer() {
        double difficulty = gameState.getDifficulty();

        String name = namePool.nextName();
        int stamina = (int) ((rng.nextInt(40) + 10) * difficulty);
        int perception = (int) ((rng.nextInt(40) + 10) * difficulty);

        double quality = (stamina + perception) / 2.0;

        int hireCost = (int) Math.min(300, quality * (rng.nextDouble() + 8) / difficulty); //may change max value based on testing
        int pay = (int) (quality * (rng.nextDouble() * 0.1 + 1) / difficulty);

        return new Adventurer(name, stamina, perception, hireCost, pay);
    }
}
