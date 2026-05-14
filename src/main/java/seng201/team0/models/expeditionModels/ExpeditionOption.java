package seng201.team0.models.expeditionModels;

/**
 * The ExpeditionOption is fundamental to having the game work, as each expedition is completely modular.
 * It takes and delegates work to have functionality for every case, Checks and Changes respectively have their own
 * target and set of parameters that allow this ExpeditionOption to have a whole lot of outcomes.
 * It itself has functionality to show whether or not this option's check has been passed.
 */
public class ExpeditionOption {
    private String optionDescription; /** The label displayed, the "CHOICE" being made */
    private String successMessage;
    private String failureMessage;
    private String completionMessage; /** The text that appears after check */
    private final ExpeditionCheck currentCheck;
    private final ExpeditionChange successChange;
    private final ExpeditionChange failureChange;
    private boolean passedAttempt;
    /**
     * @param optionDescription, what's displayed on the optionButtons in the controller
     * @param successMessage, what to display if the check is Passed
     * @param failureMessage, what to display if the check is Failed
     * @param currentCheck, the ExpeditionCheck, which has it's own set of parameters to determine bar of check
     * @param successChange, the ExpeditionChange, with parameters defined to change if the check is passed
     * @param failureChange, the ExpeditionChange, with parameters defined to change if the check is failed
     *                       when first run, iterates through text to correct and input party member names.
     */
    public ExpeditionOption(String optionDescription, String successMessage, String failureMessage,
                            ExpeditionCheck currentCheck, ExpeditionChange successChange, ExpeditionChange failureChange){
        this.optionDescription = optionDescription;
        this.successMessage = successMessage;
        this.failureMessage=failureMessage;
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
     * @return successMessage
     * the string displayed when option is passed
     */
    public String getSuccessMessage(){
        return successMessage;}

    /**
     * @return failureMessage
     * the string displayed when option is failed
     */
    public String getFailureMessage(){
        return failureMessage;}

    /**
     * @return optionDescription
     * the narrative text that gives insight into how hard check may be
     * a literal description of the choice
     */
    public String getName() {
        return this.optionDescription;}

    /**
     * @return the string that is to be displayed, a culmination of success/failureMessage, and
     * the string of changes applied to party/individual.
     */
    public String getCompletionMessage(){
        return this.completionMessage;}

    /**
     * @return the boolean of whether or not this expeditionOption was successful, dictated by the ExpeditionCheck.
     */
    public boolean getPassedAttempt() {
        return this.passedAttempt;}

    /**
     *This is just another graphical method, in our expeditionsJson, when referring to a character we must use:
     * *EXPEDITION_TARGET*, as JSON lacks the capability to store functions/methods.
     * This method is just about iterating through and replacing any instance with the correct Adventurer (if at all).
     * EG: *STRONGEST* will be replaced with the Adventurer with highestStamina.
     * NOTE, currentCheck is the check we use, and while it may be an individual check, the changes applied may affect the entire party.
     * So in this case we need to apply the correct text, even if failureChange/successChange aren't of that target type.
     */
    public void iterateTargetText(){
        if (currentCheck.getChosenAdventurer()!= null) {
            this.optionDescription=optionDescription.replace("*"+currentCheck.getTarget().name()+"*",currentCheck.getChosenAdventurer().getName());
            this.failureMessage=failureMessage.replace("*"+currentCheck.getTarget().name()+"*",currentCheck.getChosenAdventurer().getName());
            this.successMessage=successMessage.replace("*"+currentCheck.getTarget().name()+"*",currentCheck.getChosenAdventurer().getName());
        }
        if (failureChange.getChosenAdventurer()!= null){
            this.failureMessage=failureMessage.replace("*"+failureChange.getTarget().name()+"*",failureChange.getChosenAdventurer().getName());
        }
        if (successChange.getChosenAdventurer()!= null){
            this.successMessage=successMessage.replace("*"+successChange.getTarget().name()+"*",successChange.getChosenAdventurer().getName());
        }
    }

}

