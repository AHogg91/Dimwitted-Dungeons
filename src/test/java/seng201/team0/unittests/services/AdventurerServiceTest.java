package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.GameState;
import seng201.team0.models.NamePool;
import seng201.team0.services.AdventurerService;

import java.util.Random;

public class AdventurerServiceTest {

    private AdventurerService adventurerServiceTester;
    private GameState gameStateTester;
    private NamePool namePoolTester;

    @BeforeEach
    public void setUpTest() {
        gameStateTester = new GameState();
        namePoolTester = new NamePool();
        adventurerServiceTester = new AdventurerService(gameStateTester, new Random(67));
    }

    @Test
    void testGenerateAdventurerStatsNormalDifficulty() {
        gameStateTester.setDifficulty(1.0);
        //will finish tests
    }

}
