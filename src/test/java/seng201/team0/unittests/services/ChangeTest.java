package seng201.team0.unittests.services;

import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.ExpeditionChange;
import seng201.team0.models.expeditionModels.ExpeditionCheck;
import seng201.team0.models.expeditionModels.ExpeditionTarget;
import seng201.team0.services.PartyService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ChangeTest {
    private GameState gameStateTester;
    private PartyService testPartyService;
    private ExpeditionChange testPartyChange;
    private ExpeditionChange testPartyNegativeChange;
    private ExpeditionChange testIndividualStrongestChange;
    private ExpeditionChange testIndividualPerceptiveChange;
    private ExpeditionChange testIndividualRandomChange;

    @BeforeEach
    public void setupTest() {
        this.gameStateTester = new GameState();  // VV Added blank, cause scaling is set that party of 3 implies no change VV
        List<Adventurer> adventurerList = List.of(new Adventurer("Jono",10,10,10,10), new Adventurer("Aidan",10,10,10,10), new Adventurer("Blank",0,0,0,0));
        for (Adventurer a : adventurerList){ //(10,10),(10,10),(0,0)
            gameStateTester.addToParty(a);}
        testPartyService = new PartyService(gameStateTester.getActiveParty());
        testPartyChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.PARTY,5,5,5);
        testPartyNegativeChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.PARTY,-5,-5,-5);
        testIndividualStrongestChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.STRONGEST,0,-5,10);
        testIndividualPerceptiveChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.PERCEPTIVE,-5,0,10);
        testIndividualRandomChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.RANDOM,-5,0,10);
    }
    @Test
    void perceptionPartyChangeTest(){
        testPartyChange.makeChange();
        assertEquals(35,testPartyService.partyTotalPerception());
    }
    @Test
    void staminaPartyChangeTest(){
        testPartyChange.makeChange();
        assertEquals(35,testPartyService.partyTotalStamina());
    }
    @Test
    void goldPartyChangeTest(){
        testPartyChange.makeChange();
        assertEquals(1005,gameStateTester.getGold());
    }
    @Test
    void negPerceptionPartyChangeTest(){
        testPartyNegativeChange.makeChange();
        assertEquals(5,testPartyService.partyTotalPerception());
    }
    @Test
    void negStaminaPartyChangeTest(){
        testPartyNegativeChange.makeChange();
        assertEquals(5,testPartyService.partyTotalStamina());
    }
    @Test
    void negGoldPartyChangeTest(){
        testPartyNegativeChange.makeChange();
        assertEquals(995,gameStateTester.getGold());
    }

    /**
     * Applies both changes, should counter one another.
     */
    @Test
    void counterPerceptionPartyChangeTest(){
        testPartyChange.makeChange();
        testPartyNegativeChange.makeChange();
        assertEquals(20,testPartyService.partyTotalPerception());
    }
    @Test
    void counterStaminaPartyChangeTest(){
        testPartyChange.makeChange();
        testPartyNegativeChange.makeChange();
        assertEquals(20,testPartyService.partyTotalStamina());
    }
    @Test
    void counterGoldPartyChangeTest(){
        testPartyChange.makeChange();
        testPartyNegativeChange.makeChange();
        assertEquals(1000,gameStateTester.getGold());
    }
    //[======[Correct Character Chosen Tests]======]
    @Test
    void correctStrongestPartyCharacter(){
        assertNull(testPartyChange.getChosenAdventurer());
    }
    @Test
    void correctStrongestIndividualCharacter(){
        assertEquals(testIndividualStrongestChange.getChosenAdventurer(),testPartyService.getStrongestAdventurer());
    }
    @Test
    void correctPerceptiveIndividualCharacter(){
        assertEquals(testIndividualPerceptiveChange.getChosenAdventurer(),testPartyService.getPerceptiveAdventurer());
    }
    @Test
    void correctStrongestIndividualChange(){
        testIndividualStrongestChange.makeChange();
        assertEquals(15,testPartyService.partyTotalStamina());
    }
    @Test
    void correctPerceptiveIndividualChange(){
        testIndividualPerceptiveChange.makeChange();
        assertEquals(15,testPartyService.partyTotalPerception());
    }
    @Test
    void correctRandomIndividualChange(){
        testIndividualRandomChange.makeChange();
        assertEquals(15,testPartyService.partyTotalPerception());
    }

    /**
     * Note, that change currently does not 'reselect' strongest adventurer, as it's only needed to be used once.
     */
    @Test
    void changeAppliedToStrongest(){
        testIndividualStrongestChange.makeChange();
        Adventurer strongest = testPartyService.getStrongestAdventurer();
        assertNotEquals(strongest, testIndividualStrongestChange.getChosenAdventurer());
    }
    @Test
    void changeAppliedToPerceptive(){
        testIndividualPerceptiveChange.makeChange();
        Adventurer perceptiveAdventurer = testPartyService.getPerceptiveAdventurer();
        assertNotEquals(perceptiveAdventurer, testIndividualPerceptiveChange.getChosenAdventurer());
    }
    /*@Test
    void changeAppliedToRandom(){
        testIndividualRandomChange.makeChange();
        assertNotEquals(perceptiveAdventurer, testIndividualPerceptiveChange.getChosenAdventurer());
    }*/

    //if (this.goldChange >= 0){
    //            gameState.addGold((int)(Math.ceil(this.goldChange*difficulty)));
    //        } else {
    //            gameState.spendGold(abs((int)(this.goldChange)));}
    @Test
    void goldChangeExceedsCurrentGold(){
        gameStateTester.spendGold(999);
        IllegalStateException thrown = assertThrows(IllegalStateException.class , () -> {
            testPartyNegativeChange.makeChange();
        });
        assertEquals("Not enough gold",thrown.getMessage());
    }
    @Test
    void individualChecksChangeGold(){
        testIndividualPerceptiveChange.makeChange();
        testIndividualStrongestChange.makeChange();
        testIndividualRandomChange.makeChange();
        assertEquals(1030,gameStateTester.getGold());
    }
    //[=============[Graphical Tests]==========]
    @Test
    void testCorrectGoldLoss(){
        String result = testIndividualStrongestChange.changeTextCreator(-50,true);
        assertEquals("The Party lost 50", result);
    }
    @Test
    void testCorrectGoldGain(){
        String result = testIndividualStrongestChange.changeTextCreator(50,true);
        assertEquals("The Party gained 50", result);
    }
    @Test
    void testCorrectStatGain(){
        String result = testIndividualStrongestChange.changeTextCreator(50,false);
        assertEquals("Jono gained 50", result);
    }
    @Test
    void testCorrectStatLoss(){
        String result = testIndividualStrongestChange.changeTextCreator(-50,false);
        assertEquals("Jono lost 50", result);
    }
    @Test
    void absolutelyNoStatChangeText(){
        ExpeditionChange noChange = new ExpeditionChange(gameStateTester,ExpeditionTarget.RANDOM,0,0,0);
        noChange.makeChange();
        assertEquals("You walk away feeling unchanged...",noChange.getChangeText());
    }
}
