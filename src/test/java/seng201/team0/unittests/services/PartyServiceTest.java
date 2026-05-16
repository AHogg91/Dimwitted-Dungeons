package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.PartyService;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class PartyServiceTest {
    private PartyService partyServiceTester;
    private GameState gameStateTester;
    private ArrayList<Adventurer> adventurerList = new ArrayList<>();
    @BeforeEach
    public void setupTest() {
        gameStateTester = new GameState();
        Adventurer JonoAdventurer = new Adventurer("Jono",20,21,22,23);
        Adventurer AidanAdventurer = new Adventurer("Aidan",20,20,20,20);
        gameStateTester.addToParty(JonoAdventurer);
        gameStateTester.addToParty(AidanAdventurer);
        adventurerList.add(JonoAdventurer);
        adventurerList.add(AidanAdventurer);
        partyServiceTester = new PartyService(gameStateTester);
    }
    @Test
    void testTotalStamina() { //I don't know if iterating through this list defeats the point or what
        int totalStamina=0;
        for (Adventurer a : adventurerList){
            totalStamina+=a.getStamina();
        }
        assertEquals(totalStamina, partyServiceTester.partyTotalStamina());}

    @Test
    void testTotalPerception() {
        int totalPerception=0;
        for (Adventurer a : adventurerList){
            totalPerception+=a.getPerception();
        }
        assertEquals(totalPerception, partyServiceTester.partyTotalPerception());}

    @Test
    void testTotalPay() {
        int totalPay = 0;
        for (Adventurer a : adventurerList){
            totalPay+=a.getPay();
        }
        assertEquals(totalPay, partyServiceTester.partyTotalPay());}

    @Test
    void testChangeTotalStamina(){
        partyServiceTester.changePartyStamina(-5);
        assertEquals(30,partyServiceTester.partyTotalStamina());
    }
    @Test
    void testChangeTotalPerception(){
        partyServiceTester.changePartyPerception(-5);
        assertEquals(31,partyServiceTester.partyTotalPerception());
    }
    @Test
    void testChangeTotalPay(){
        assertEquals(43,partyServiceTester.partyTotalPay());
        partyServiceTester.changePartyPay(5); //-5 from each
        assertEquals(33,partyServiceTester.partyTotalPay());
    }

    @Test //If multiple characters have equal highest stat, use first instance
    void testHighestTotalStamina(){
        Adventurer JonoAdventurer = new Adventurer("Jono",20,21,22,23);
        assertTrue(JonoAdventurer.isEqual(partyServiceTester.getStrongestAdventurer()));}
    @Test
    void testHighestTotalPerception(){
        Adventurer JonoAdventurer = new Adventurer("Jono",20,21,22,23);
        assertTrue(JonoAdventurer.isEqual(partyServiceTester.getPerceptiveAdventurer()));}
    @Test
    void getRandomAdventurer(){
        assertTrue(partyServiceTester.getActiveParty().contains(partyServiceTester.getRandomAdventurer()));}

    @Test
    void getNoDeadMembers(){
        assertEquals(new ArrayList<Adventurer>(),partyServiceTester.getDeadMembers());}

    @Test
    void getAtLeastOneDeadMember(){
        partyServiceTester.getActiveParty().getFirst().changeStamina(-1000);
        assertNotEquals(new ArrayList<Adventurer>(),partyServiceTester.getDeadMembers());}

    @Test
    void getAllDeadMembers(){
        partyServiceTester.changePartyStamina(-5000);
        assertEquals(partyServiceTester.getActiveParty(),partyServiceTester.getDeadMembers());
    }

    @Test
    void removeDeadAdventurersRemovesAdventurers() {
        partyServiceTester.changePartyStamina(-5000);
        partyServiceTester.removeDeadAdventurers();
        assertTrue(partyServiceTester.getActiveParty().isEmpty());
    }

    @Test
    void removeDeadAdventurersPartyAliveNoChange() {
        partyServiceTester.removeDeadAdventurers();
        assertEquals(adventurerList, gameStateTester.getActiveParty());
    }

    @Test
    void removeDeadAdventurersRemoveOne() {
        Adventurer adventurer = partyServiceTester.getActiveParty().getFirst();
        adventurer.changeStamina(-5000);
        partyServiceTester.removeDeadAdventurers();
        assertFalse(partyServiceTester.getActiveParty().contains(adventurer));
    }

}
