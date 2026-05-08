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
    //private final boolean isParty;
    private Adventurer chosenAdventurer;
    private PartyService partyService;
    private ExpeditionTarget target;

    //Check all members
    public ExpeditionCheck(GameState gameState, ExpeditionTarget target, int perceptionThreshold, int staminaThreshold, int goldThreshold){
        this.gameState=gameState;
        double difficulty = gameState.getDifficulty();
        this.perceptionThreshold=perceptionThreshold;
        this.staminaThreshold=staminaThreshold;
        this.goldThreshold=goldThreshold;

        this.target = target;
        this.partyService=new PartyService(gameState.getActiveParty());
        this.chosenAdventurer = switch (this.target) {
            case STRONGEST -> partyService.getStrongestAdventurer();
            case PERCEPTIVE -> partyService.getPerceptiveAdventurer();
            case RANDOM -> partyService.getRandomAdventurer();
            default -> null;
        };
    }
    public ExpeditionTarget getTarget(){
        return this.target;
    }
    public Adventurer getChosenAdventurer(){
        return this.chosenAdventurer;
    }
    /*
    //Check one member
    public ExpeditionCheck(GameState gameState, int perceptionThreshold, int staminaThreshold, Adventurer chosenAdventurer){
        this.perceptionThreshold=perceptionThreshold;
        this.staminaThreshold=staminaThreshold;
        this.isParty = false; //gold should be done as a party check as characters don't have their own wallets
        this.isParty = true;              // HOWEVER, counter-argument is if we have a character 'bartering', we spend money
                                            // and depending if we pass or fail, may get a discount...
        this.chosenAdventurer=chosenAdventurer;
        this.gameState=gameState;
    }*/

    public boolean makeCheck(){
        Random rng = new Random();
        double variance = 0.95 + (rng.nextDouble() * 0.10); //0.95 to 1.05, so +- 5% variance
        double expeditionScaling = 1 + (gameState.getCompletedExpeditions()*0.05); //increasing 5% per expedition Completed
        double difficulty = gameState.getDifficulty()*variance*expeditionScaling;
        if (this.target==ExpeditionTarget.PARTY) {
            return partyService.partyTotalStamina() >= (staminaThreshold/difficulty)*variance //multiplying afterwards since division isn't a strict +-5%
                && partyService.partyTotalPerception() >= (perceptionThreshold/difficulty)*variance
                && gameState.getGold() >= goldThreshold;
        } else {
            return this.chosenAdventurer.getStamina() >= (staminaThreshold/difficulty)*variance
                && this.chosenAdventurer.getPerception() >= (perceptionThreshold/difficulty)*variance
                    && gameState.getGold() >= goldThreshold;
        }
    }

}
