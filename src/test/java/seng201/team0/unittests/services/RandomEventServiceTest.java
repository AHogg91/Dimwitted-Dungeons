package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.RandomEventService;

public class RandomEventServiceTest {

    private GameState gameStateTester;
    private RandomEventService randomEventServiceTester;

    @BeforeEach
    public void setUpTest() {
        gameStateTester = new GameState();
        randomEventServiceTester = new RandomEventService(gameStateTester);
    }

    @Test
    void retireAdventurer() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToParty(adventurer);
    }
}


// uhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh idk what to do to test this class