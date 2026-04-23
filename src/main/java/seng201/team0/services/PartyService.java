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
}
