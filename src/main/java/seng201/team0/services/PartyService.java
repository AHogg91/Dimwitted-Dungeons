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
    /** Current gameState, used to get all members and remove dead members */
    private final GameState gameState;
    /**
     * Basic constructor, has access to GameState, for accessing and managing adventurers.
     * @param gameState, just accesses the activeParty for continued use.
     */
    public PartyService(GameState gameState){
        this.gameState=gameState;
    }

    /**
     * Gets activeParty from gameState, privately used to re-define working party
     * @return List of the active party we are currently working with
     */
    public List<Adventurer> getActiveParty(){
        assert this.gameState != null;
        return this.gameState.getActiveParty();}

    /**
     * Iterates through the entire party
     * @return the integer that corresponds to the sum of the party's stamina
     */
    public int partyTotalStamina(){
        int totalStamina = 0;
        for (Adventurer adventurer: this.getActiveParty()){
            totalStamina+=adventurer.getStamina();
        } return totalStamina; }

    /**
     * Iterates through the entire party
     * @return the integer that corresponds to the sum of the party's perception
     */
    public int partyTotalPerception(){
        int totalPerception = 0;
        for (Adventurer adventurer: this.getActiveParty()){
            totalPerception+=adventurer.getPerception();
        } return totalPerception;}

    /**
     * Iterates through the entire party
     * @return the integer that corresponds to the sum of the party's pay
     */
    public int partyTotalPay(){
        int totalPay = 0;
        for (Adventurer adventurer: this.getActiveParty()){
            totalPay+=adventurer.getPay();
        } return totalPay;}

    /**
     * Iterates through the entire party
     * For every adventurer in our party, changes stamina by an amount (can be both +-)
     * @param stamina integer of stamina amount to change by
     */
    public void changePartyStamina(int stamina){
        for (Adventurer adventurer: this.getActiveParty()){
            adventurer.changeStamina(stamina);}}

    /**
     * Iterates through the entire party
     * For every adventurer in our party, changes perception by an amount (can be both +-)
     * @param perception integer of perception amount to change by
     */
    public void changePartyPerception(int perception){
        for (Adventurer adventurer: this.getActiveParty()){
            adventurer.changePerception(perception);}}

    /**
     * Iterates through the entire party
     * For every adventurer in our party, changes pay by an amount (can be both +-)
     * NOTE, changes will not exceed 0. Takes positive integers for negative change, see {@link Adventurer}
     * @param pay integer of pay amount to change by
     */
    public void changePartyPay(int pay){
        for (Adventurer adventurer: this.getActiveParty()){
            adventurer.changePay(pay);}}

    /**
     * Iterates through the entire party
     * For every adventurer in our party, dictates whether they have the highest stamina
     * @return Adventurer with the highest stamina, if multiple have equal highest, returns first instance*/
    public Adventurer getStrongestAdventurer(){
        Adventurer strongest = this.getActiveParty().getFirst();
        for (Adventurer adventurer : this.getActiveParty()) {
            if (adventurer.getStamina() > strongest.getStamina()) {
                strongest = adventurer;}}
        return strongest;
    }

    /**
     * Iterates through the entire party
     * For every adventurer in our party, dictates whether they have the highest perception
     * @return Adventurer with the highest perception, if multiple have equal highest, returns first instance*/
    public Adventurer getPerceptiveAdventurer(){
        Adventurer most_perceptive = this.getActiveParty().getFirst();
        for (Adventurer adventurer : this.getActiveParty()) {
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
        int index = rng.nextInt(this.getActiveParty().size());
        return this.getActiveParty().get(index);
    }

    /**
     * Iterates through entire party
     * @return those characters whose stamina is less than or equal to zero.
     */
    public List<Adventurer> getDeadMembers(){
        List<Adventurer> deadMembers = new ArrayList<>();
        for (Adventurer adventurer: this.getActiveParty()){
            if (adventurer.getStamina()<=0){
                deadMembers.add(adventurer);
            }
        } return deadMembers;
    }
    /**
     * Iterates through all dead (stamina less than equal to 0) members in active party,
     * and removes them.
     */
    public void removeDeadAdventurers() {
        for (Adventurer adventurer : getDeadMembers()) {
            gameState.removeFromParty(adventurer);
        }
    }

}
