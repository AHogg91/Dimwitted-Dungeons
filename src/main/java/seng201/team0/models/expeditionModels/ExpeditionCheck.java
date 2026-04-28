package seng201.team0.models.expeditionModels;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.PartyService;

import java.util.Random;

public class ExpeditionCheck {
    private final GameState gameState;
    private final int perceptionThreshold;
    private int staminaThreshold;
    private int goldThreshold;
    private final boolean isParty;
    private Adventurer chosenAdventurer;
    private PartyService partyService;

    //Check all members
    public ExpeditionCheck(GameState gameState, int perceptionThreshold, int staminaThreshold, int goldThreshold){
        this.gameState=gameState;
        double difficulty = gameState.getDifficulty();
        this.perceptionThreshold=perceptionThreshold;
        this.staminaThreshold=staminaThreshold;
        this.goldThreshold=goldThreshold; //gold should be done as a party check as characters don't have their own wallets
        this.isParty = true;              // HOWEVER, counter-argument is if we have a character 'bartering', we spend money
                                            // and depending if we pass or fail, may get a discount...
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
        Random rng = new Random();
        double variance = 0.95 + (rng.nextDouble() * 0.10); //0.95 to 1.05, so +- 5% variance
        double difficulty = gameState.getDifficulty();
        if (this.isParty) {
            return partyService.partyTotalStamina() >= (staminaThreshold/difficulty)*variance //multiplying afterwards since division isn't a strict +-5%
                && partyService.partyTotalPerception() >= (perceptionThreshold/difficulty)*variance
                && gameState.getGold() >= goldThreshold; //could even make GoldCheck another type of check
        } else {                                         //Also won't mess with difficulty here, as you will GET
            return this.chosenAdventurer.getStamina() >= (staminaThreshold/difficulty)*variance//more/less gold on different difficulties
                && this.chosenAdventurer.getPerception() >= (perceptionThreshold/difficulty)*variance;
        }
    }

}
