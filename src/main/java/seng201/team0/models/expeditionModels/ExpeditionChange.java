package seng201.team0.models.expeditionModels;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.PartyService;

import static java.lang.Math.abs;

public class ExpeditionChange {
    private GameState gameState;
    private int perceptionChange;
    private int staminaChange;
    private int goldChange;
    private boolean isParty;
    private Adventurer chosenAdventurer;
    private PartyService partyService;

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

    public void makeChange(){
        if (this.isParty){
            partyService.changePartyStamina(this.staminaChange);
            partyService.changePartyPerception(this.perceptionChange);
            if (this.goldChange >= 0){
                gameState.addGold(this.goldChange);
            } else {
                gameState.spendGold(abs(this.goldChange)); //there is no 'changeGold' method, spendGold takes pos number
            }
        } else {
            this.chosenAdventurer.changeStamina(this.staminaChange);
            this.chosenAdventurer.changePerception(this.perceptionChange);
        }
    }
    public String getChangeText(){
        return ""; //will add later
    }
}
