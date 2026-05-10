package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.ExpeditionCheck;
import seng201.team0.models.expeditionModels.ExpeditionTarget;
import seng201.team0.services.PartyService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CheckTest {
    private GameState gameStateTester;
    private PartyService testPartyService;
    private ExpeditionCheck testPartyExpeditionCheck;

    @BeforeEach
    public void setupTest() {
        gameStateTester = new GameState();
        List<Adventurer> adventurerList = List.of(new Adventurer("Jono",10,10,10,10),
                new Adventurer("Aidan",10,10,10,10),
                new Adventurer("Blank",0,0,0,0)); //Added blank, cause scaling is set that party of 3 implies no change
        for (Adventurer a : adventurerList){
            gameStateTester.addToParty(a);}
        testPartyService = new PartyService(gameStateTester.getActiveParty());
        testPartyExpeditionCheck = new ExpeditionCheck(gameStateTester, ExpeditionTarget.PARTY,
                50,50,1000);
    }

    @Test
    void failPartyCheck(){
        assertFalse(testPartyExpeditionCheck.makeCheck());
    }
    @Test
    void passPartyEqualCheck(){ //checks when checks/stats are equal
        testPartyService.changePartyStamina(10); //(10,10,0) => (20,20,10)
        testPartyService.changePartyPerception(10); //(10,10,0) => (20,20,10)
        //note gameState base constructor gives 1000 gold initially
        assertTrue(testPartyExpeditionCheck.makeCheck());
    }
    @Test
    void passOverwhelmingPartyCheck(){
        testPartyService.changePartyStamina(1000);
        testPartyService.changePartyPerception(1000);
        assertTrue(testPartyExpeditionCheck.makeCheck());
    }

    /**
     * Adding a new adventurer (3 => 4) increases difficulty by 1/(4/5) or 25%
     * so our new character with 30 stamina shouldn't cut it
     */
    //Math.pow((double) ((6-gameState.getActiveParty().size())/3),0.9) #OLD WAS SO BAD, really tried to scale, didn't work allat well
    //double partyScaling = 1 - (gameState.getActiveParty().size()-3)*0.2; #new is linear, still not a fan though
    @Test
    void failPartyCheckViaNewAdventurer(){
        Adventurer theSaviour = new Adventurer("Deus Ex Machina",30,30,20,20);
        gameStateTester.addToParty(theSaviour);
        assertFalse(testPartyExpeditionCheck.makeCheck());
    }

    @Test
    void passPartyCheckViaNewAdventurer(){ //50*1.25 = 62.5, so 43 should work
        Adventurer theSaviour = new Adventurer("Deus Ex Machina",43,43,20,20);
        gameStateTester.addToParty(theSaviour);
        assertTrue(testPartyExpeditionCheck.makeCheck());
    }

    @Test
    void highExpeditionDifficultyContributionFail(){
        testPartyService.changePartyStamina(10);
        testPartyService.changePartyPerception(10);
        for (int i = 0; i<15; i++){ //max it can be
            gameStateTester.completeExpedition();
        }
        assertFalse(testPartyExpeditionCheck.makeCheck());
    }

    @Test
    void difficultyScalesWithExpeditions(){
        double tempId = testPartyExpeditionCheck.getDifficulty();
        for (int i = 0; i<15; i++){ //max it can be
            gameStateTester.completeExpedition();
        }
        assertTrue(testPartyExpeditionCheck.getDifficulty()<tempId); //recall difficulty scales down >:(
    }
    @Test
    void difficultyScalesWithAdventurers(){
        double tempId = testPartyExpeditionCheck.getDifficulty();
        for (int i = 0; i<2; i++){ //max it can be
            gameStateTester.addToParty(new Adventurer("Clone "+i,20,20,20,20));
        }
        assertTrue(testPartyExpeditionCheck.getDifficulty()<tempId); //recall difficulty scales down >:(
    }
    @Test
    void difficultyScalesWithGameState(){
        double tempId = testPartyExpeditionCheck.getDifficulty();
        gameStateTester.setDifficulty(0.000001); //RECALL DIFFICULTY SCALES DOWN >:((((((((((((((((((((
        assertTrue(testPartyExpeditionCheck.getDifficulty()<tempId); //recall difficulty scales down >:(
    }
    //Idk how to implement tests with variance

    //================================[Individual Tests]================================//
    @Test
    void testPassStrongestCheck(){
        ExpeditionCheck testIndividualExpeditionCheck = new ExpeditionCheck(gameStateTester, ExpeditionTarget.STRONGEST,25,25,1000);
        testPartyService.changePartyStamina(15);
        assertTrue(testIndividualExpeditionCheck.makeCheck());
    }
    @Test
    void testPassNotAllStrongestCheck(){
        ExpeditionCheck testIndividualExpeditionCheck = new ExpeditionCheck(gameStateTester, ExpeditionTarget.STRONGEST,25,25,1000);
        testPartyService.changePartyStamina(15);
        gameStateTester.getActiveParty().get(0).changeStamina(-20);
        assertTrue(testIndividualExpeditionCheck.makeCheck()); //should still pass with no2
    }

}
