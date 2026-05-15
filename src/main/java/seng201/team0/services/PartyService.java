package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Fundamentally simple service that just adjusts the entire gameState's activeParty, as well as getting specific members
 */
public class PartyService {
    /** List of the active party we are currently working with */
    private List<Adventurer> activeParty;
    /** Current gameState, used to remove dead members */
    private final GameState gameState;
    /**
     * Basic constructor, has access to GameState as apposed to just the party, so it can remove adventurers
     * @param gameState, just accesses the activeParty for continued use.
     */
    public PartyService(GameState gameState){
        this.activeParty=gameState.getActiveParty();
        this.gameState=gameState;
    }

    /**
     * Basic getter for the active party
     * @return List of the activeParty
     */
    public List<Adventurer> getActiveParty(){
        return this.activeParty;}

    /**
     * Iterates through the entire party
     * @return the integer that corresponds to the sum of the party's stamina
     */
    public int partyTotalStamina(){
        int totalStamina = 0;
        for (Adventurer adventurer: this.activeParty){
            totalStamina+=adventurer.getStamina();
        } return totalStamina; }

    /**
     * Iterates through the entire party
     * @return the integer that corresponds to the sum of the party's perception
     */
    public int partyTotalPerception(){
        int totalPerception = 0;
        for (Adventurer adventurer: this.activeParty){
            totalPerception+=adventurer.getPerception();
        } return totalPerception;}

    /**
     * Iterates through the entire party
     * @return the integer that corresponds to the sum of the party's pay
     */
    public int partyTotalPay(){
        int totalPay = 0;
        for (Adventurer adventurer: this.activeParty){
            totalPay+=adventurer.getPay();
        } return totalPay;}

    /**
     * Iterates through the entire party
     * For every adventurer in our party, changes stamina by an amount (can be both +-)
     * @param stamina integer of stamina amount to change by
     */
    public void changePartyStamina(int stamina){
        for (Adventurer adventurer: this.activeParty){
            adventurer.changeStamina(stamina);}}

    /**
     * Iterates through the entire party
     * For every adventurer in our party, changes perception by an amount (can be both +-)
     * @param perception integer of perception amount to change by
     */
    public void changePartyPerception(int perception){
        for (Adventurer adventurer: this.activeParty){
            adventurer.changePerception(perception);}}

    /**
     * Iterates through the entire party
     * For every adventurer in our party, changes pay by an amount (can be both +-)
     * NOTE, changes will not exceed 0. Takes positive integers for negative change, see {@link Adventurer}
     * @param pay integer of pay amount to change by
     */
    public void changePartyPay(int pay){
        for (Adventurer adventurer: this.activeParty){
            adventurer.changePay(pay);}}

    /**
     * Iterates through the entire party
     * For every adventurer in our party, dictates whether they have the highest stamina
     * @return Adventurer with the highest stamina, if multiple have equal highest, returns first instance*/
    public Adventurer getStrongestAdventurer(){
        Adventurer strongest = this.activeParty.getFirst();
        for (Adventurer adventurer : this.activeParty) {
            if (adventurer.getStamina() > strongest.getStamina()) {
                strongest = adventurer;}}
        return strongest;
    }

    /**
     * Iterates through the entire party
     * For every adventurer in our party, dictates whether they have the highest perception
     * @return Adventurer with the highest perception, if multiple have equal highest, returns first instance*/
    public Adventurer getPerceptiveAdventurer(){
        Adventurer most_perceptive = this.activeParty.getFirst();
        for (Adventurer adventurer : this.activeParty) {
            if (adventurer.getPerception() > most_perceptive.getPerception()) {
                most_perceptive = adventurer;}}
        return most_perceptive;
    }

    /**
     * Gets a random adventurer from active party
     * @return a random adventurer
     * Can only be a member within our activeParty
     */
    public Adventurer getRandomAdventurer(){
        Random rng = new Random();
        int index = rng.nextInt(this.activeParty.size());
        return this.activeParty.get(index);
    }

    /**
     * Prints all adventurers in activeParty, used for testing.
     */
    public void printParty(){
        for (Adventurer adventurer: this.activeParty){
            System.out.println(adventurer);}}

    /**
     * Iterates through entire party
     * @return those characters whose stamina is less than or equal to zero.
     */
    public List<Adventurer> getDeadMembers(){
        List<Adventurer> deadMembers = new ArrayList<>();
        for (Adventurer adventurer: this.activeParty){
            if (adventurer.getStamina()<=0){
                deadMembers.add(adventurer);
            }
        } return deadMembers;
    }
    /**
     * Iterates through all dead (stamina <= 0) members in active party,
     * and removes them.
     */
    public void removeDeadAdventurers() {
        for (Adventurer adventurer : getDeadMembers()) {
            gameState.removeFromParty(adventurer);
        }
    }

}
