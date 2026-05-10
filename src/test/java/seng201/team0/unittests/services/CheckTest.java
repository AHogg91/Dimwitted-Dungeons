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
     * Adding a new adventurer (3 => 4) introduces a 50% increase in difficulty, with our additional scaling,
     * this works out to be 44%
     */
    //Math.pow((double) ((6-gameState.getActiveParty().size())/3),0.9)
    @Test
    void passPartyCheckViaNewAdventurer(){
        Adventurer theSaviour = new Adventurer("Deus Ex Machina",30,30,0,0);
        gameStateTester.addToParty(theSaviour);
        assertTrue(testPartyExpeditionCheck.makeCheck());
    }
    @Test
    void highExpeditionDifficultyContributionFail(){
        testPartyService.changePartyStamina(30);
        testPartyService.changePartyPerception(30);
        for (int i = 0; i<10; i++){
            gameStateTester.completeExpedition();
        }
        assertFalse(testPartyExpeditionCheck.makeCheck());
    }
}
