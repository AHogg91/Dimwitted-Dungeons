package seng201.team0.models.expeditionModels;

public class ExpeditionOption {
    private String optionDescription;
    private String successMessage;
    private String failureMessage;
    private String completionMessage; //will append the actual changes to this message later
    private final ExpeditionCheck currentCheck;
    private final ExpeditionChange successChange;
    private final ExpeditionChange failureChange;
    private boolean passedAttempt;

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
    public String getName() {
        return
                this.optionDescription;
    }
    public String getSuccessMessage() {return
            this.successMessage;} //not used anymore, consider removing
    public String getCompletionMessage(){
        return this.completionMessage;
    }
    public boolean getPassedAttempt() {
        return this.passedAttempt;
    }

    public void iterateTargetText(){

        //String regex = "(?i)cat";
        //System.out.println(myStr.replaceAll(regex, "dog"));
        if (currentCheck.getTarget() != ExpeditionTarget.PARTY){
            this.optionDescription= optionDescription.replace("*"+currentCheck.getTarget().name()+"*",currentCheck.getChosenAdventurer().getName());
        }
        if (failureChange.getTarget() != ExpeditionTarget.PARTY){
            this.failureMessage=failureMessage.replace("*"+failureChange.getTarget().name()+"*",failureChange.getChosenAdventurer().getName());
        }
        if (successChange.getTarget() != ExpeditionTarget.PARTY){
            this.successMessage=successMessage.replace("*"+successChange.getTarget().name()+"*",successChange.getChosenAdventurer().getName());
        }
    }

}

