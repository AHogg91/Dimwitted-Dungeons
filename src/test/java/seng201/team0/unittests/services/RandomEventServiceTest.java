package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.ItemBuilderImpl;
import seng201.team0.services.RandomEventService;

import static org.junit.jupiter.api.Assertions.*;

public class RandomEventServiceTest {

    private GameState gameStateTester;
    private RandomEventService randomEventServiceTester;

    @BeforeEach
    public void setUpTest() {
        gameStateTester = new GameState();
        randomEventServiceTester = new RandomEventService(gameStateTester);
        gameStateTester.addToParty(new Adventurer("a", 1, 1,1, 1));
        gameStateTester.addToParty(new Adventurer("a", 1, 1,1, 1));
    }

    @Test
    void retireAdventurerReducesParty() {
        int before = gameStateTester.getActiveParty().size();
        randomEventServiceTester.applyEvent(0.05);
        assertEquals(before - 1, gameStateTester.getActiveParty().size());
    }

    @Test
    void retireAdventurerSetsStatus() {
        randomEventServiceTester.applyEvent(0.05);
        assertTrue(randomEventServiceTester.getStatusMessage().contains("has decided to retire!"));
    }

    @Test
    void retireAdventurerNotActivatedWithOneAdventurer() {
        gameStateTester = new GameState();
        randomEventServiceTester = new RandomEventService(gameStateTester);
        Adventurer adventurer = new Adventurer("a", 1, 1,1, 1);
        gameStateTester.addToParty(adventurer);
        randomEventServiceTester.applyEvent(0.05);
        assertEquals(1, gameStateTester.getActiveParty().size());
    }

    @Test
    void giveItemAddsToStorage() {
        randomEventServiceTester.applyEvent(0.2);
        assertEquals(1, gameStateTester.getItemStorage().size());
    }

    @Test
    void giveItemSetsStatus() {
        randomEventServiceTester.applyEvent(0.2);
        assertTrue(randomEventServiceTester.getStatusMessage().contains("You found a random item!"));
    }

    @Test
    void giveItemNotActivatedWhenStorageFull() {
        for (int i = 0; i < 5; i++) {
            gameStateTester.addToItemStorage(new ItemBuilderImpl().build());
        }
        randomEventServiceTester.applyEvent(0.2);
        assertEquals(5, gameStateTester.getItemStorage().size());
    }

    // cant test for actual item name and description as its random but can check that it exists when item rolled

    @Test
    void getItemNameTest() {
        randomEventServiceTester.applyEvent(0.2);
        assertFalse(randomEventServiceTester.getItemName().isEmpty());
    }

    @Test
    void getItemDescriptionTest() {
        randomEventServiceTester.applyEvent(0.2);
        assertFalse(randomEventServiceTester.getItemDescription().isEmpty());
    }

    @Test
    void giveStatBoostGivesStatBoost() { // need to create fresh game state with one adventurer, so I know what adventurer is given stat boost since I shuffled list
        gameStateTester = new GameState();
        randomEventServiceTester = new RandomEventService(gameStateTester);
        Adventurer adventurer = new Adventurer("a", 1, 1,1, 1);
        gameStateTester.addToParty(adventurer);
        randomEventServiceTester.applyEvent(0.67);
        assertEquals(6, adventurer.getStamina());
        assertEquals(6, adventurer.getPerception());
    }

    @Test
    void giveStatBoostSetsStatus() {
        randomEventServiceTester.applyEvent(0.67);
        assertTrue(randomEventServiceTester.getStatusMessage().contains(" trained hard and study hard and gained 5 stamina and perception!"));
    }



}
