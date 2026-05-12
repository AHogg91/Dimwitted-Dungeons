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

    /** Constants to be used for random adventurers, made them constants for readability and easier testing */
    public static final int MAXHIRECOST = 300;
    public static final int STATINITIALMIN = 10;
    public static final int STATRANGE = 40;
    public static final int STATMINCAP = 1;
    public static final int STATMAXCAP = 50;
    public static final int HIREBASEWEIGHT = 8;
    public static final int PAYBASEWEIGHT = 1;

    /**
     * Constructor for AdventurerService
     * @param gameState gameState to be used for difficulty
     * @param rng rng to be used for randomness in adventurers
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
     *  Use Math clamp to ensure stamina and pay are between 1-50 for balance
     *  Quality used so hireCost and pay are scaled based on stamina and perception amount
     *  Max hire cost used so it is impossible to get soft-locked at setup
     * @return a new adventurer instance
     */
    public Adventurer generateAdventurer() {
        double difficulty = gameState.getDifficulty();

        String name = namePool.nextName();
        int stamina = Math.clamp((int) ((rng.nextInt(STATRANGE) + STATINITIALMIN) * difficulty), STATMINCAP, STATMAXCAP);
        int perception = Math.clamp((int) ((rng.nextInt(STATRANGE) + STATINITIALMIN) * difficulty), STATMINCAP, STATMAXCAP);

        double quality = (stamina + perception) / 2.0;

        int hireCost = (int) Math.min(MAXHIRECOST, quality * (rng.nextDouble() + HIREBASEWEIGHT) / difficulty);
        hireCost = Math.max(1, hireCost); //ensure no 0 values

        int pay = (int) (quality * (rng.nextDouble() + PAYBASEWEIGHT) / difficulty);
        pay = Math.max(1, pay); //ensure no 0 values

        return new Adventurer(name, stamina, perception, hireCost, pay);
    }
}
