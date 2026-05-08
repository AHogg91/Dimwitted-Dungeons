package seng201.team0.services;

import seng201.team0.models.Adventurer;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PartyService {
    public List<Adventurer> activeParty;
    public PartyService(List<Adventurer> activeParty){
        this.activeParty=activeParty;
    }

    public int partyTotalStamina(){
        int totalStamina = 0;
        for (Adventurer adventurer: this.activeParty){
            totalStamina+=adventurer.getStamina();
        } return totalStamina; }

    public int partyTotalPerception(){
        int totalPerception = 0;
        for (Adventurer adventurer: this.activeParty){
            totalPerception+=adventurer.getPerception();
        } return totalPerception;}

    public int partyTotalPay(){
        int totalPay = 0;
        for (Adventurer adventurer: this.activeParty){
            totalPay+=adventurer.getPay();
        } return totalPay;}

    public void changePartyStamina(int stamina){
        for (Adventurer adventurer: this.activeParty){
            adventurer.changeStamina(stamina);}}

    public void changePartyPerception(int perception){
        for (Adventurer adventurer: this.activeParty){
            adventurer.changePerception(perception);}}

    public void changePartyPay(int pay){
        for (Adventurer adventurer: this.activeParty){
            adventurer.changePay(pay);}}

    public Adventurer getStrongestAdventurer(){
        Adventurer strongest = this.activeParty.get(0);
        for (Adventurer adventurer : this.activeParty) {
            if (adventurer.getStamina() > strongest.getStamina()) {
                strongest = adventurer;}}
        return strongest;
    }

    public Adventurer getPerceptiveAdventurer(){
        Adventurer most_perceptive = this.activeParty.get(0);
        for (Adventurer adventurer : this.activeParty) {
            if (adventurer.getStamina() > most_perceptive.getStamina()) {
                most_perceptive = adventurer;}}
        return most_perceptive;
    }

    public Adventurer getRandomAdventurer(){
        Random rng = new Random();
        int index = rng.nextInt(this.activeParty.size());
        return this.activeParty.get(index);
    }

    public void printParty(){
        for (Adventurer adventurer: this.activeParty){
            System.out.println(adventurer);}}

    /*public boolean hasDeadMember(){
        for (Adventurer adventurer: this.activeParty){
            if (adventurer.getStamina()<=0){
                return true;
            }
        } return false;
    }*/

    public ArrayList<Adventurer> getDeadMembers(){
        ArrayList<Adventurer> deadMembers = new ArrayList<>();
        for (Adventurer adventurer: this.activeParty){
            if (adventurer.getStamina()<=0){
                deadMembers.add(adventurer);
            }
        } return deadMembers;
    }

    // I imagine if we're going the 'certain items allow different expeditionOptions' then we need to check if anyone has items

}
