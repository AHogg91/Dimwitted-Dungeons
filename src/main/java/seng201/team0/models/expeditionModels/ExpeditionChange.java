package seng201.team0.models.expeditionModels;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.PartyService;

import java.util.Random;

import static java.lang.Math.abs;

public class ExpeditionChange {
    private final GameState gameState;
    private int perceptionChange;
    private int staminaChange;
    private int goldChange;
    private Adventurer chosenAdventurer;
    private final ExpeditionTarget target;
    private final PartyService partyService;

    //Previously had two constructors, one for party, one for individual, JSON doesn't really work like that, so making changes
    public ExpeditionChange(GameState gameState, ExpeditionTarget target, int perceptionChange, int staminaChange, int goldChange){
        this.gameState=gameState;
        this.target = target;
        this.perceptionChange=perceptionChange;
        this.staminaChange=staminaChange;
        this.goldChange=goldChange;

        this.partyService=new PartyService(gameState.getActiveParty());
        if (this.target!=ExpeditionTarget.PARTY){
            this.chosenAdventurer = switch (this.target) {
                case STRONGEST -> partyService.getStrongestAdventurer();
                case PERCEPTIVE -> partyService.getPerceptiveAdventurer();
                case RANDOM -> partyService.getRandomAdventurer();
                default -> null;
            };
        }

    }

    public void makeChange(){
        //Random rng = new Random();
        //double variance = 0.95 + (rng.nextDouble() * 0.10); //0.95 to 1.05, so +- 5% variance
        double difficulty = gameState.getDifficulty();//*variance;
        if (this.target == ExpeditionTarget.PARTY){
            partyService.changePartyStamina((int)(this.staminaChange*difficulty));
            partyService.changePartyPerception((int)(this.perceptionChange*difficulty));
            if (this.goldChange >= 0){
                gameState.addGold((int)(this.goldChange*difficulty));
            } else {
                gameState.spendGold(abs((int)(this.goldChange*difficulty))); //there is no 'changeGold' method, spendGold takes pos number
            }
        } else {

            chosenAdventurer.changeStamina((int)(this.staminaChange*difficulty));
            chosenAdventurer.changePerception((int)(this.perceptionChange*difficulty));
        }
    }
    public ExpeditionTarget getTarget(){
        return this.target;
    }
    public Adventurer getChosenAdventurer(){
        return this.chosenAdventurer;
    }
    public String getChangeText(){
        String text = ""; //Bound to be some way to shorten this I reckon
        if (this.target == ExpeditionTarget.PARTY){
            if (perceptionChange > 0) {
                text += "The Party gained " + perceptionChange + " perception";
            } else if (perceptionChange < 0) {
                text += "The Party lost " + abs(perceptionChange) + " perception";
            }
            if (staminaChange > 0) {
                if (!text.isEmpty()) text += "\n"; //if I do this outside it creates a newline ALWAYS
                text += "The Party gained " + staminaChange + " stamina";
            } else if (staminaChange < 0) {
                if (!text.isEmpty()) text += "\n";
                text += "The Party lost " + abs(staminaChange) + " stamina";
            }
        } else {
            if (perceptionChange > 0) {
                text += this.chosenAdventurer.getName() + " gained " + perceptionChange + " perception";
            } else if (perceptionChange < 0) {
                text += this.chosenAdventurer.getName() +" lost " + abs(perceptionChange) + " perception";
            }

            if (staminaChange > 0) {
                if (!text.isEmpty()) text += "\n";
                text += this.chosenAdventurer.getName() +" gained " + staminaChange + " stamina";
            } else if (staminaChange < 0) {
                if (!text.isEmpty()) text += "\n";
                text += this.chosenAdventurer.getName() +" lost " + abs(staminaChange) + " stamina";
            }
        }
        if (!text.isEmpty()) text += "\n";
        if (goldChange > 0) {
            text += "The Party gained " + goldChange + " gold";
        } else if (goldChange < 0) {
            text += "The Party lost " + abs(goldChange) + " gold";
        }
        if (text.isEmpty()) {
            text = "You walk away feeling unchanged...";
        }
        return text;
    }
}

/*
    //Check all members
    public ExpeditionChange(GameState gameState, int perceptionChange, int staminaChange, int goldChange){
        this.perceptionChange=perceptionChange;
        this.staminaChange=staminaChange;
        this.goldChange=goldChange; //gold should be done as a party check as characters don't have their own wallets
        this.isParty = true;
        this.gameState=gameState;
        this.partyService=new PartyService(gameState.getActiveParty());

    }
    //Check one member
    public ExpeditionChange(GameState gameState, int perceptionChange, int staminaChange, Adventurer chosenAdventurer){
        this.perceptionChange=perceptionChange;
        this.staminaChange=staminaChange;
        this.isParty = false;
        this.chosenAdventurer=chosenAdventurer;
        this.gameState=gameState;
    }
    */