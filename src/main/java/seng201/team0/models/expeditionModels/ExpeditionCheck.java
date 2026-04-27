package seng201.team0.models.expeditionModels;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.PartyService;

public class ExpeditionCheck {
    private GameState gameState;
    private int perceptionThreshold;
    private int staminaThreshold;
    private int goldThreshold;
    private boolean isParty;
    private Adventurer chosenAdventurer;
    private PartyService partyService;

    //Check all members
    public ExpeditionCheck(GameState gameState, int perceptionThreshold, int staminaThreshold, int goldThreshold){
        this.perceptionThreshold=perceptionThreshold;
        this.staminaThreshold=staminaThreshold;
        this.goldThreshold=goldThreshold; //gold should be done as a party check as characters don't have their own wallets
        this.isParty = true;              // HOWEVER, counter-argument is if we have a character 'bartering', we spend money
        this.gameState=gameState;         // and depending if we pass or fail, may get a discount...
        this.partyService=new PartyService(gameState.getActiveParty());

    }
    //Check one member
    public ExpeditionCheck(GameState gameState, int perceptionThreshold, int staminaThreshold, Adventurer chosenAdventurer){
        this.perceptionThreshold=perceptionThreshold;
        this.staminaThreshold=staminaThreshold;
        this.isParty = false;
        this.chosenAdventurer=chosenAdventurer;
        this.gameState=gameState;
    }
    public boolean makeCheck(){
        if (this.isParty) {
            return partyService.partyTotalStamina() >= staminaThreshold
                && partyService.partyTotalPerception() >= perceptionThreshold
                && gameState.getGold() >= goldThreshold; //could even make GoldCheck another type of check
        } else {
            return this.chosenAdventurer.getStamina() >= staminaThreshold
                && this.chosenAdventurer.getPerception() >= perceptionThreshold;
        }
    }

}
