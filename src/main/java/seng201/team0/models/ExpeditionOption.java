package seng201.team0.models;

import seng201.team0.services.PartyService;

public class ExpeditionOption {
    private boolean allPartyCheck;
    private String stat;
    private String successMessage;
    private String failureMessage;
    private int statChange; //keeping int here, although probably better in the future to change
    private PartyService partyService;
    private String optionDescription;

    public ExpeditionOption(String optionDescription, GameState gameState, boolean allPartyCheck,String stat,String successMessage,String failureMessage, int statChange){
        this.optionDescription = optionDescription;
        this.allPartyCheck=allPartyCheck;
        this.stat=stat;
        this.successMessage = successMessage;
        this.failureMessage=failureMessage;
        this.statChange=statChange; //bit long of a constructor,
        this.partyService = new PartyService(gameState.getActiveParty());
    }
    public void attemptOption(GameState gameState){
        gameState.addGold(50); //Just a test for now, difficult to work on attemptOption as well as get FXML to work
        System.out.println(gameState.getGold());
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

}

