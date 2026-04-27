package seng201.team0.services;

import seng201.team0.models.Adventurer;

import java.util.List;

public class PartyService {
    public List<Adventurer> activeParty;
    public PartyService(List<Adventurer> activeParty){
        this.activeParty=activeParty;
    }
    public int partyTotalStamina(){
        int totalStamina = 0;
        for (Adventurer adventurer: this.activeParty){
            totalStamina+=adventurer.getStamina();
        }
        return totalStamina;
    }
    public int partyTotalPerception(){
        int totalPerception = 0;
        for (Adventurer adventurer: this.activeParty){
            totalPerception+=adventurer.getPerception();
        }
        return totalPerception;
    }
    public int partyTotalPay(){
        int totalPay = 0;
        for (Adventurer adventurer: this.activeParty){
            totalPay+=adventurer.getPay();
        }
        return totalPay;
    }
    public void changePartyStamina(int stamina){
        for (Adventurer adventurer: this.activeParty){
            adventurer.changeStamina(stamina);
        }
    }
    public void changePartyPerception(int perception){
        for (Adventurer adventurer: this.activeParty){
            adventurer.changePerception(perception);
        }
    }
    public void printParty(){
        for (Adventurer adventurer: this.activeParty){
            System.out.println(adventurer);
        }
    }
    // I imagine if we're going the 'certain items allow different expeditionOptions' then we need to check if anyone has items

}
