package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.expeditionModels.ExpeditionSequence;
import seng201.team0.models.expeditionModels.ExpeditionType;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExpeditionSequenceTest {

    private ExpeditionSequence expeditionSequenceTester;

    @BeforeEach
    public void setupTest() {
        List<Expedition> expeditions = new ArrayList<>();  // don't need to deal with a big constructor, so keep expeditions empty (builder would have been real good)
        expeditionSequenceTester = new ExpeditionSequence(ExpeditionType.FOREST, expeditions);
    }

    @Test
    void getExpeditionTypeTest() {
        assertEquals(ExpeditionType.FOREST, expeditionSequenceTester.getExpeditionType());
    }

    @Test
    void getExpeditionsTest() {
        assertEquals(List.of(), expeditionSequenceTester.getExpeditions());
    }


}
