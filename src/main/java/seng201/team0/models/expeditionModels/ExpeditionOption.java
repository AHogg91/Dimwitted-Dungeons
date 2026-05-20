package seng201.team0.models.expeditionModels;

/**
 * The ExpeditionOption is fundamental to having the game work, as each expedition is completely modular.
 * It takes and delegates work to have functionality for every case, Checks and Changes respectively have their own
 * target and set of parameters that allow this ExpeditionOption to have a whole lot of outcomes.
 * It itself has functionality to show whether or not this option's check has been passed.
 */
public class ExpeditionOption {
    /** The label displayed, the "CHOICE" being made */
    private String optionDescription;
    /** String of what to display if the check is Passed */
    private String successMessage;
    /** String of what to display if the check is Failed */
    private String failureMessage;
    /** The text that appears after check */
    private String completionMessage;
    /** The un-edited string of the option*/
    private final String originalOptionDescription;
    /** The un-edited message for the success change */
    private final String originalSuccessMessage;
    /** The un-edited message for the failure change */
    private final String originalFailureMessage;

    /** The current expedition check */
    private final ExpeditionCheck currentCheck;
    /** the ExpeditionCheck, which has its own set of parameters to determine bar of check */
    private final ExpeditionChange successChange;
    /** the ExpeditionChange, with parameters defined to change if the check is failed */
    private final ExpeditionChange failureChange;
    /** boolean which is if the attempt was passed */
    private boolean passedAttempt;
    /**
     * Expedition option constructor, sets 'original messages' that can be re-accessed to put in character names.
     * @param optionDescription, what's displayed on the optionButtons in the controller
     * @param successMessage, what to display if the check is Passed
     * @param failureMessage, what to display if the check is Failed
     * @param currentCheck, the ExpeditionCheck, which has its own set of parameters to determine bar of check
     * @param successChange, the ExpeditionChange, with parameters defined to change if the check is passed
     * @param failureChange, the ExpeditionChange, with parameters defined to change if the check is failed
     */
    public ExpeditionOption(String optionDescription, String successMessage, String failureMessage,
                            ExpeditionCheck currentCheck, ExpeditionChange successChange, ExpeditionChange failureChange){
        this.optionDescription = optionDescription;
        this.successMessage = successMessage;
        this.failureMessage=failureMessage;
        //
        this.originalOptionDescription=this.optionDescription; //Required so we can 'reselect' chosen adventurers,
        this.originalSuccessMessage=this.successMessage; // in the middle of expeditions.
        this.originalFailureMessage=this.failureMessage;
        //
        this.currentCheck = currentCheck;
        this.successChange = successChange;
        this.failureChange = failureChange;
        iterateTargetText();
    }

    /**
     * Checks whether or not the party passes the ExpeditionCheck,
     * In the case of success, applies the successChange,
     * sets the completitionMessage, which is a combination of the success message and the changes applied to party
     * and sets the boolean passedAttempt to true.
     * In case of failure: applies failureChange, sets completionMessage, sets passedAttempt to false.
     * NOTE, most understanding of methods is better seen in their respective classes.
     */
    public void attemptOption() {
        if (currentCheck.makeCheck()){
            successChange.makeChange();
            this.completionMessage = successMessage+"\n"+successChange.getChangeText();
            this.passedAttempt=true;
        } else {
            failureChange.makeChange();
            this.completionMessage = failureMessage+"\n"+failureChange.getChangeText();
            this.passedAttempt=false;
        }
    }

    /**
     * Getter for success message
     * @return String which is the success message
     */
    public String getSuccessMessage(){
        return successMessage;}

    /**
     * Getter for failure message
     * @return String which is the failure message
     */
    public String getFailureMessage(){
        return failureMessage;}

    /**
     * Getter for option description
     * @return String which is the option description
     */
    public String getName() {
        return this.optionDescription;}

    /**
     * Getter for completion message
     * @return String which is the completion message
     */
    public String getCompletionMessage(){
        return this.completionMessage;}

    /**
     * Getter for if the expedition option was successful
     * @return the boolean of whether or not this expeditionOption was successful, dictated by the ExpeditionCheck.
     */
    public boolean getPassedAttempt() {
        return this.passedAttempt;}

    /**
     * Sets the chosenCharacter for each check/change,
     * defined here, as otherwise each run at seperate times, for differing reasons.
     */
    private void assertAllCharacters(){
        successChange.assertChosenAdventurer();
        failureChange.assertChosenAdventurer();
        currentCheck.assertChosenAdventurer();
    }

    /**
     * Asserts all characters, so no dead/retired characters will be posthumously stringed.
     * In our JSON, we store names via a designated type, here, we iterate through and replace them with the correct instance
     * EG: *STRONGEST* will be replaced with the Adventurer with highestStamina.
     * NOTE, currentCheck is the check we use, and while it may be an individual check, the changes applied may affect the entire party.
     * So in this case we need to apply the correct text, even if failureChange/successChange aren't of that target type.
     */
    public void iterateTargetText(){
        assertAllCharacters();
        if (currentCheck.getChosenAdventurer()!= null) {
            this.optionDescription=originalOptionDescription.replace("*"+currentCheck.getTarget().name()+"*",currentCheck.getChosenAdventurer().getName());
            this.failureMessage=originalFailureMessage.replace("*"+currentCheck.getTarget().name()+"*",currentCheck.getChosenAdventurer().getName());
            this.successMessage=originalSuccessMessage.replace("*"+currentCheck.getTarget().name()+"*",currentCheck.getChosenAdventurer().getName());
        }
        if (failureChange.getChosenAdventurer()!= null){
            this.failureMessage=originalFailureMessage.replace("*"+failureChange.getTarget().name()+"*",failureChange.getChosenAdventurer().getName());
        }
        if (successChange.getChosenAdventurer()!= null){
            this.successMessage=originalSuccessMessage.replace("*"+successChange.getTarget().name()+"*",successChange.getChosenAdventurer().getName());
        }
    }

}

