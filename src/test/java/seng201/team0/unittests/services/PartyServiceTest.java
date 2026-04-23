package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.CounterService;
import seng201.team0.services.PartyService;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PartyServiceTest {
    private PartyService partyServiceTester;
    private GameState gameStateTester;
    @BeforeEach
    public void setupTest() {
        // Use CounterService directly
        gameStateTester = new GameState();
        gameStateTester.addToParty(new Adventurer("Jono",20,21,22,23));
        gameStateTester.addToParty(new Adventurer("Aidan",20,20,20,20));
        partyServiceTester = new PartyService(gameStateTester.getActiveParty());
    }
    @Test
    void testTotalStamina() {
        assertEquals(40, partyServiceTester.partyTotalStamina());
    }

    @Test
    void testTotalPerception() {
        assertEquals(41, partyServiceTester.partyTotalPerception());
    }

    @Test
    void testTotalPay() {
        assertEquals(43, partyServiceTester.partyTotalPay());
    }

}
