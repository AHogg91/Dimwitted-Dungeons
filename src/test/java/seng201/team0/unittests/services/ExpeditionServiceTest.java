package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.*;
import seng201.team0.services.expeditionServices.ExpeditionService;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExpeditionServiceTest {
    ExpeditionService expeditionServiceTest;
    GameState gameStateTester;
    ArrayList<ExpeditionSequence> allExpeditions;

    @BeforeEach
    void setup() {
        gameStateTester = new GameState();
        gameStateTester.addToParty(new Adventurer("Blank",0,0,0,0));
        expeditionServiceTest = new ExpeditionService(gameStateTester);
        allExpeditions = expeditionServiceTest.getAllExpeditions();
    }

    @Test
    void allExpeditionsContainsRandomTest() {
        ExpeditionSequence whoKnows = expeditionServiceTest.getRandomSequence();
        assertTrue(allExpeditions.contains(whoKnows));
    }

    @Test
    void allExpeditionsContainsTypeTest() {
        ExpeditionSequence whoKnows = expeditionServiceTest.getSequenceFromType(ExpeditionType.FOREST);
        assertTrue(allExpeditions.contains(whoKnows));
    }

    @Test
    void noDuplicatesOfGivenTypeTest() {
        ExpeditionSequence whoKnows = expeditionServiceTest.getSequenceFromType(ExpeditionType.FOREST);
        assertFalse(expeditionServiceTest.getFiltered().contains(whoKnows));
    }

    @Test
    void runOutOfTypeChoicesTest() {
        IllegalStateException thrown = assertThrows(IllegalStateException.class, () -> {
            while (true) {
                ExpeditionSequence whoKnows = expeditionServiceTest.getSequenceFromType(ExpeditionType.FOREST);
            }
        });
        assertEquals("No sequences for type: FOREST", thrown.getMessage());
    }
}