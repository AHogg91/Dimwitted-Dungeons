package seng201.team0.unittests.services;

import org.junit.jupiter.api.Test;
import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExpeditionTest {
        //test expeditions have correct amount of options 3<opt<5
    GameState gameStateTester;
    /**
     * YEP, really wish they taught us BuilderPatterns BEFORE I already implemented this
     */
    @Test
    void expeditionWithinRangeLow(){
        gameStateTester=new GameState();
        IllegalStateException thrown = assertThrows(IllegalStateException.class , () -> {
            Expedition lowExpedition = new Expedition("Blank", List.of(new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                                                                                       new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0))));});
        assertEquals("Only allow expeditionOptions 3<=opt<=5, currently 2",thrown.getMessage());}

    @Test
    void expeditionWithinRangeHigh(){
        gameStateTester=new GameState();
        IllegalStateException thrown = assertThrows(IllegalStateException.class , () -> {
            Expedition lowExpedition = new Expedition("Blank", List.of(new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                    new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                    new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                    new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                    new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                    new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0))));});
        assertEquals("Only allow expeditionOptions 3<=opt<=5, currently 6",thrown.getMessage());}

        @Test
        void expeditionSizeTest(){
            gameStateTester=new GameState();
            Expedition baseExpedition = new Expedition("Blank", List.of(new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                    new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                    new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0))));
            assertEquals(3,baseExpedition.getExpeditionOptions().size());
        }

        /**
         * I won't test any more getters, unnescessary, accounts for a lot of 'coverage' though.
         */
        @Test
            void expeditionNameTest(){
                gameStateTester=new GameState();
                Expedition baseExpedition = new Expedition("Blank", List.of(new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                        new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0)),
                        new ExpeditionOption("Die", "Work", "Fail", new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0), new ExpeditionChange(gameStateTester, ExpeditionTarget.PARTY, 0, 0, 0))));
                assertEquals("Blank",baseExpedition.getExpeditionMessage());
        }





}
