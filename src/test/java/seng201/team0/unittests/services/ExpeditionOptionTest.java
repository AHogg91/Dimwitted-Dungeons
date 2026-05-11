package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.ExpeditionChange;
import seng201.team0.models.expeditionModels.ExpeditionCheck;
import seng201.team0.models.expeditionModels.ExpeditionOption;
import seng201.team0.models.expeditionModels.ExpeditionTarget;
import seng201.team0.services.PartyService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ExpeditionOptionTest {
    private ExpeditionOption expeditionOptionTest;
    private GameState gameStateTester;
    private ExpeditionCheck testCheck;
    private ExpeditionChange successChange;
    private ExpeditionChange failureChange;
    private PartyService testPartyService;
    @BeforeEach
    public void setup(){
        gameStateTester = new GameState();
        List<Adventurer> adventurerList = List.of(new Adventurer("Jono",10,10,10,10), new Adventurer("Aidan",10,10,10,10), new Adventurer("Blank",0,0,0,0));
        for (Adventurer a : adventurerList){ //(10,10),(10,10),(0,0)
            gameStateTester.addToParty(a);}
        testPartyService = new PartyService(gameStateTester.getActiveParty());

        testCheck = new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY,5,5,1000);
        successChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.PARTY,5,5,0);
        failureChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.PERCEPTIVE,-5,0,0);
        expeditionOptionTest = new ExpeditionOption("Try test your way out!",
                "The party tests their way out", "The tests drive *PERCEPTIVE* insane!",
                testCheck, successChange, failureChange);}

    @Test
    void testExpeditionOptionPassed(){
        expeditionOptionTest.attemptOption();
        assertTrue(expeditionOptionTest.getPassedAttempt());
    }
    @Test
    void testExpeditionOptionPassOnBoundary(){
        testPartyService.changePartyStamina(-5);
        testPartyService.changePartyPerception(-5);
        expeditionOptionTest.attemptOption();
        assertTrue(expeditionOptionTest.getPassedAttempt());
    }
    @Test
    void testExpeditionOptionFail(){
        testPartyService.changePartyStamina(-6);
        testPartyService.changePartyPerception(-6);
        expeditionOptionTest.attemptOption();
        assertFalse(expeditionOptionTest.getPassedAttempt());
    }
    @Test
    void testExpeditionCorrectPassText(){
        expeditionOptionTest.attemptOption();
        assertEquals("The party tests their way out\nThe Party gained 5 perception\nThe Party gained 5 stamina",
                expeditionOptionTest.getCompletionMessage());
    }
    @Test
    void testExpeditionCorrectFailText(){
        testPartyService.changePartyPerception(-10);
        expeditionOptionTest.attemptOption();
        assertEquals("The tests drive Jono insane!\nJono lost 5 perception",
                expeditionOptionTest.getCompletionMessage());
    }
    @Test
    void iterateTextTest(){
        assertEquals("The tests drive Jono insane!",expeditionOptionTest.getFailureMessage());
    }
    /**When we instantiate but don't set our boolean, it defaults to false */
    @Test
    void passAttemptNotPredetermined(){
        //assertNull(expeditionOptionTest.getPassedAttempt());
        assertFalse(expeditionOptionTest.getPassedAttempt());
    }
    @Test
    void absolutelyNoStatChangeText(){
        ExpeditionChange noChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.RANDOM,0,0,0);
        expeditionOptionTest = new ExpeditionOption("Try test your way out!",
                "The party tests their way out", "The tests drive *PERCEPTIVE* insane!",
                testCheck, noChange, failureChange);
        expeditionOptionTest.attemptOption();
        assertEquals("The party tests their way out\nYou walk away feeling unchanged...",expeditionOptionTest.getCompletionMessage());
    }
    @Test
    void successChangeApplied(){
        expeditionOptionTest.attemptOption();
        assertEquals(35,testPartyService.partyTotalPerception());
        assertEquals(35,testPartyService.partyTotalStamina());
        assertEquals(1000,gameStateTester.getGold());
    }
    @Test
    void failureChangeApplied(){
        testPartyService.changePartyPerception(-10); //(0,0,-10)
        expeditionOptionTest.attemptOption();
        assertEquals(-15,testPartyService.partyTotalPerception()); //removes 10 perception from highest perception (-5,0,-10)
        assertEquals(20,testPartyService.partyTotalStamina()); //static
        assertEquals(1000,gameStateTester.getGold());
        assertEquals(0,testPartyService.getPerceptiveAdventurer().getPerception());
    }
    @Test
    void notPartyTextTest() {
        ExpeditionCheck notPartyCheck = new ExpeditionCheck(gameStateTester, ExpeditionTarget.PERCEPTIVE, 10, 10, 10);
        expeditionOptionTest = new ExpeditionOption("Have *PERCEPTIVE* try figure a way out!",
                "The party tests their way out", "The tests drive *PERCEPTIVE* insane!",
                notPartyCheck, successChange, failureChange);
        assertEquals("Have Jono try figure a way out!",expeditionOptionTest.getName());
    }
    /*@Test //Doesn't work to formatting, forcing random characters to be same defeats purpose anyway.
    void allRandomsSame(){
        ExpeditionCheck randomCheck = new ExpeditionCheck(gameStateTester, ExpeditionTarget.RANDOM, 0, 0, 0);
        ExpeditionChange randomChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.RANDOM,0,0,0);
        expeditionOptionTest = new ExpeditionOption("Have *RANDOM* try figure a way out!",
                "The party tests their way out", "The tests drive *RANDOM* insane!",
                randomCheck, randomChange, failureChange);
        assertEquals(randomCheck.getChosenAdventurer(),randomChange.getChosenAdventurer());
    }*/



}
