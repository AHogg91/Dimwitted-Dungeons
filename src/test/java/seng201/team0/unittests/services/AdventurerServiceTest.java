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
        rng = new Random(67);
        adventurerServiceTester = new AdventurerService(gameStateTester, new Random(67));
    }

    @Test
    void testStaminaNormalDifficulty() {
        gameStateTester.setDifficulty(1.0);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        int expectedStamina = Math.clamp((int) ((rng.nextInt(STAT_RANGE) + STAT_INITIAL_MIN) * gameStateTester.getDifficulty()), STAT_MIN_CAP, STAT_MAX_CAP);
        assertEquals(expectedStamina, adventurer.getStamina());
    }

    @Test
    void testPerceptionNormalDifficulty() {
        gameStateTester.setDifficulty(1.0);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        int expectedPerception = Math.clamp((int) ((rng.nextInt(STAT_RANGE) + STAT_INITIAL_MIN) * gameStateTester.getDifficulty()), STAT_MIN_CAP, STAT_MAX_CAP);
        assertEquals(expectedPerception, adventurer.getPerception());
    }

    @Test
    void testHireCostNormalDifficulty() {
        gameStateTester.setDifficulty(1.0);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        double quality = (adventurer.getStamina() + adventurer.getPerception()) / 2.0;
        int expectedHireCost = (int) Math.min(MAX_HIRE_COST, quality * (rng.nextDouble() + HIRE_BASE_WEIGHT) / gameStateTester.getDifficulty());
        assertEquals(expectedHireCost, adventurer.getHireCost());
    }

    @Test
    void testPayNormalDifficulty() {
        gameStateTester.setDifficulty(1.0);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        double quality = (adventurer.getStamina() + adventurer.getPerception()) / 2.0;
        int expectedPay = (int) (quality * (rng.nextDouble() + PAY_BASE_WEIGHT) / gameStateTester.getDifficulty());
        assertEquals(expectedPay, adventurer.getPay());
    }

    @Test
    void testStaminaNotExceedCap() {
        gameStateTester.setDifficulty(696969.0); //high funny number which will obviously go above cap
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getStamina() <= STAT_MAX_CAP);
    }

    @Test
    void testStaminaNotExceedMinCap() {
        gameStateTester.setDifficulty(0.000001);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getStamina() >= STAT_MIN_CAP);
    }

    @Test
    void testPerceptionNotExceedCap() {
        gameStateTester.setDifficulty(696969.0); //high funny number which will obviously go above cap
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getPerception() <= STAT_MAX_CAP);
    }

    @Test
    void testPerceptionNotExceedMinCap() {
        gameStateTester.setDifficulty(0.000001);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getPerception() >= STAT_MIN_CAP);
    }

    @Test
    void testHireCostNotExceedCap() {
        gameStateTester.setDifficulty(696969.0);
        Adventurer adventurer = adventurerServiceTester.generateAdventurer();
        assertTrue(adventurer.getHireCost() <= AdventurerService.MAX_HIRE_COST);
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
