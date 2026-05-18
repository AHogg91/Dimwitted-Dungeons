package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.SetUpService;

import static org.junit.jupiter.api.Assertions.*;

public class SetUpServiceTest {

    private GameState gameStateTester;
    private SetUpService setUpServiceTester;

    @BeforeEach
    public void setUpTest() {
        gameStateTester = new GameState();
        setUpServiceTester = new SetUpService(gameStateTester);
    }

    @Test
    void testValidGuildName() {
        assertTrue(setUpServiceTester.isValidGuildName("1234567"));
    }

    @Test
    void testValidGuildNameBelow5() {
        assertFalse(setUpServiceTester.isValidGuildName("a"));
    }

    @Test
    void testValidGuildNameAbove15() {
        assertFalse(setUpServiceTester.isValidGuildName("abcdefghijklmnop"));
    }

    @Test
    void testSetDifficulty() {
        setUpServiceTester.setDifficulty(1.0);
        assertEquals(1.0, gameStateTester.getDifficulty());
    }

    @Test
    void testGenerateAdventurersGives5Adventurers() {
        assertEquals(5, setUpServiceTester.getAvailableAdventurers().size());
    }

    @Test
    void testIsBuySuccessEnoughGold() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 300, 1); //300 is max hireCost from generateAdventurer, good number to test
        assertTrue(setUpServiceTester.isBuySuccess(adventurer, 0));
    }

    @Test
    void testIsBuySuccessReducesGold() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 300, 1);
        setUpServiceTester.isBuySuccess(adventurer, 0);
        assertEquals(1000 - adventurer.getHireCost(), gameStateTester.getGold());
    }

    @Test
    void testIsBuySuccessAddToParty() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 300, 1);
        setUpServiceTester.isBuySuccess(adventurer, 0);
        assertEquals(1, gameStateTester.getActiveParty().size());
    }

    @Test
    void testIsBuySuccessNotEnoughGold() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1001, 1); //starting gold is 1000
        assertFalse(setUpServiceTester.isBuySuccess(adventurer, 0));
    }

    @Test
    void testIsBuyNotSuccessNotReducesGold() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1001, 1);
        setUpServiceTester.isBuySuccess(adventurer, 0);
        assertEquals(1000, gameStateTester.getGold());
    }

    @Test
    void testIsBuyNotSuccessNotAddToParty() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1001, 1);
        setUpServiceTester.isBuySuccess(adventurer, 0);
        assertEquals(0, gameStateTester.getActiveParty().size());
    }

    @Test
    void testIsBuyNotSuccessWhenFull() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 300, 1);
        assertFalse(setUpServiceTester.isBuySuccess(adventurer, 3));
    }

    @Test
    void testIsInitialPartyFull3() {
        assertTrue(setUpServiceTester.isInitialPartyFull(3));
    }

    @Test
    void testIsInitialPartyFullLessThan3() {
        assertFalse(setUpServiceTester.isInitialPartyFull(1));
    }

    @Test
    void testIsInitialPartyFullGreaterThan3() {
        assertFalse(setUpServiceTester.isInitialPartyFull(4));
    }











}
