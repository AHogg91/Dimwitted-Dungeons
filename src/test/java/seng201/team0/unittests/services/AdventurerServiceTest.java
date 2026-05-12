package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.NamePool;
import seng201.team0.services.AdventurerService;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static seng201.team0.services.AdventurerService.*; //import all constants, so if change a constant, tests should still work

public class AdventurerServiceTest {

    private AdventurerService adventurerServiceTester;
    private GameState gameStateTester;
    private NamePool namePoolTester;
    private Random rng;

    @BeforeEach
    public void setUpTest() {
        gameStateTester = new GameState();
        namePoolTester = new NamePool();
        rng = new Random(67);   // Use same seed for create new adventurer and to create expected stat results.
        // Thus they will always generate same numbers i.e. can test easily.
        // Just need to follow order as in the adventurer service class so nextDouble is not out of order.
        // i.e. to test perception I will need to roll next int first because it rolls for stamina before it.
        adventurerServiceTester = new AdventurerService(gameStateTester, new Random(67));
    }

    @Test
    void testStaminaNormalDifficulty() {
        gameStateTester.setDifficulty(1.0);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        int expectedStamina = Math.clamp((int) ((rng.nextInt(STATRANGE) + STATINITIALMIN) * gameStateTester.getDifficulty()), STATMINCAP, STATMAXCAP);
        assertEquals(expectedStamina, adventurer.getStamina());
    }

    @Test
    void testPerceptionNormalDifficulty() {
        gameStateTester.setDifficulty(1.0);
        rng.nextInt(STATRANGE);
        int expectedPerception = Math.clamp((int) ((rng.nextInt(STATRANGE) + STATINITIALMIN) * gameStateTester.getDifficulty()), STATMINCAP, STATMAXCAP);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertEquals(expectedPerception, adventurer.getPerception());
    }

    @Test
    void testHireCostNormalDifficulty() {
        gameStateTester.setDifficulty(1.0);
        int stamina = Math.clamp((int) ((rng.nextInt(STATRANGE) + STATINITIALMIN) * 1.0), STATMINCAP, STATMAXCAP);
        int perception = Math.clamp((int) ((rng.nextInt(STATRANGE) + STATINITIALMIN) * 1.0), STATMINCAP, STATMAXCAP);
        double quality = (stamina + perception) / 2.0;
        int expectedHireCost = (int) Math.min(MAXHIRECOST, quality * (rng.nextDouble() + HIREBASEWEIGHT));
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertEquals(expectedHireCost, adventurer.getHireCost());
    }

    @Test
    void testPayNormalDifficulty() {
        gameStateTester.setDifficulty(1.0);
        int stamina = Math.clamp((int) ((rng.nextInt(STATRANGE) + STATINITIALMIN) * 1.0), STATMINCAP, STATMAXCAP);
        int perception = Math.clamp((int) ((rng.nextInt(STATRANGE) + STATINITIALMIN) * 1.0), STATMINCAP, STATMAXCAP);
        double quality = (stamina + perception) / 2.0;
        rng.nextDouble();
        int expectedPay = (int) (quality * (rng.nextDouble() + PAYBASEWEIGHT) / gameStateTester.getDifficulty());
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertEquals(expectedPay, adventurer.getPay());
    }

    @Test
    void testStaminaNotExceedCap() {
        gameStateTester.setDifficulty(696969.0); //high funny number which will obviously go above cap
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getStamina() <= STATMAXCAP);
    }

    @Test
    void testStaminaNotExceedMinCap() {
        gameStateTester.setDifficulty(0.000001);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getStamina() >= STATMINCAP);
    }

    @Test
    void testPerceptionNotExceedCap() {
        gameStateTester.setDifficulty(696969.0); //high funny number which will obviously go above cap
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getPerception() <= STATMAXCAP);
    }

    @Test
    void testPerceptionNotExceedMinCap() {
        gameStateTester.setDifficulty(0.000001);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getPerception() >= STATMINCAP);
    }

    @Test
    void testHireCostNotExceedCap() {
        gameStateTester.setDifficulty(696969.0);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getHireCost() <= AdventurerService.MAXHIRECOST);
    }

    @Test
    void testHireCostNotNegative() {
        gameStateTester.setDifficulty(0.000001);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getHireCost() >= 1);
    }

    @Test
    void testPayNotNegative() {
        gameStateTester.setDifficulty(0.000001);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getPay() >= 1);
    }

    @Test
    void testGenerateAdventurerNotNull() {
        assertNotNull(adventurerServiceTester.generateAdventurer());
    }
}
