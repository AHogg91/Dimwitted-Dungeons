package seng201.team0.models.expeditionModels;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.PartyService;

public class ExpeditionOption {
    private boolean allPartyCheck;
    private String stat; //may change to enum if we get more stats but rn it's just two
    private String successMessage;
    private String failureMessage;
    private int statChange; //keeping int here, although probably better in the future to change
    private PartyService partyService;
    private String optionDescription;
    private String completionMessage;

    public ExpeditionOption(String optionDescription, GameState gameState, boolean allPartyCheck, String stat, String successMessage, String failureMessage, int statChange){
        this.optionDescription = optionDescription;
        this.allPartyCheck=allPartyCheck;
        this.stat=stat;
        this.successMessage = successMessage;
        this.failureMessage=failureMessage;
        this.statChange=statChange; //bit long of a constructor,
        this.partyService = new PartyService(gameState.getActiveParty());
    }
    public void attemptOption(GameState gameState){
        int threshold = ((int) (100 /gameState.getDifficulty()+statChange/gameState.getDifficulty()));
        boolean success;
        if (allPartyCheck) {
            success = this.partyService.partyTotalStamina() >= threshold;
        } else {
            // I'm thinking we either just choose a random character, or override attemptOption with a character
            // This would remove the need for 'partyCheck'
            int partySize = gameState.getActiveParty().size();
            int index = (int)(Math.random() * partySize); //is a double for some reason?
            Adventurer chosen = gameState.getActiveParty().get(index);
            success = chosen.getStamina() >= (threshold/partySize);
        }

        if (success) {
            partyService.changePartyStamina((int)(statChange*gameState.getDifficulty()));
            this.completionMessage = this.successMessage;
        } else {
            partyService.changePartyStamina((int)(-statChange/gameState.getDifficulty()));
            this.completionMessage = this.failureMessage;
        }

        /*gameState.addGold(50); //Just a test for now, difficult to work on attemptOption as well as get FXML to work
        System.out.println(gameState.getGold());*/
    }
        /*if (allPartyCheck){
            if (this.partyService.partyTotalStamina() > statChange*gameState.getDifficulty()) {
                gameState.addGold(statChange);
                System.out.println("does work, twat");
                partyService.changePartyStamina((int) (((double) statChange) / partyService.activeParty.toArray().length)); //THIS is why we should change stats to double
            }
            else{
                System.out.println("didn't work, twat");
                }
            }
        else{
            //get random character and checkStamina against some threshold
            }
        }*/

    public String getName() {
        return this.optionDescription;
    }
    public String getSuccessMessage() {return this.successMessage;}
    public String getCompletionMessage(){
        return this.completionMessage;
    }
}

