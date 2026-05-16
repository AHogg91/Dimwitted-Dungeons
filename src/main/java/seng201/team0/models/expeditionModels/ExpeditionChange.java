package seng201.team0.models.expeditionModels;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.PartyService;
import seng201.team0.services.SetUpService;

import java.util.Random;

import static java.lang.Math.abs;

/**
 * An ExpeditionChange is essentially a storage for information, it indicates the changes that should be made
 * to our given party, it also stores the information that those changes entail.
 * It's main piece of functionality is to 'apply' the change, which it does to our gameState's given activeParty.
 * Below, in getChangeText and changeTextCreator, it expresses the changes made in a string format.
 * Note that the ExpeditionChange is only really meant to be used in one single instance, so there's a distinct lack
 * of cacheing or gross exorbitant efficiency maxing.
 */
public class ExpeditionChange {
    /** The gameState */
    private final GameState gameState;
    private final int perceptionChange;
    private final int staminaChange;
    private final int goldChange;
    private Adventurer chosenAdventurer;
    private final ExpeditionTarget target;
    private final PartyService partyService;

    /**
     * Constructor for expedition change
     * @param gameState, passed to most classes, holds static information that needs to be accessed from many points.
     * @param target, an ExpeditionTarget, defines whom the changes should apply to
     * @param perceptionChange, an integer that clarifies roundabout how much perception should change
     * @param staminaChange, an integer that clarifies roundabout how much stamina should change
     * @param goldChange, an integer that clarifies how much gold should change
     * communicates with {@link PartyService} to both get targets, and apply changes.
     */
    public ExpeditionChange(GameState gameState, ExpeditionTarget target, int perceptionChange, int staminaChange, int goldChange){
        this.gameState=gameState;
        this.target = target;
        this.perceptionChange=perceptionChange;
        this.staminaChange=staminaChange;
        this.goldChange=goldChange;

        this.partyService=new PartyService(gameState);
        assertChosenAdventurer(); //Note, added here so we can test.
    }
    /**
     * Gets the expedition target for whom we intend to apply changes to.
     * @return the expeditionTarget for whom we intend to apply changes to.
     */
    public ExpeditionTarget getTarget(){
        return this.target;
    }

    /**
     * Gets the chosen adventurer, depending on target, if target is PARTY, returns null.
     * @return the chosenAdventurer, depending on target, if target is PARTY, returns null.
     */
    public Adventurer getChosenAdventurer(){
        return this.chosenAdventurer;
    }

    /**
     * Gets difficulty for an expedition
     * A small scaling factor per expedition completed, a division of party size by 3 -
     * (Starting party 3 = normal check, party of size 6 twice as hard for balancing, and a wee benefit to individuals),
     * as events typically give entire party stamina/perception.
     * Note that gameState has difficulty inversed (1.5 easy, 1 normal, 0.5 hard) so addons here may seem inverted.
     * @return double 'difficulty',

     */
    //Want to add change so easy isn't overwhelmingly easy
    //Only thing making game extremely difficult is paying off adventurers
    public double getDifficulty(){
        Random rng = new Random();

        double expeditionScaling = 1 - (gameState.getCompletedExpeditions()*0.05); //decreasing 5% per expedition Completed
        double partyScaling = 1 - (gameState.getActiveParty().size()-3)*0.2; //way less convoluted, less balancing tho
        return gameState.getDifficulty()*expeditionScaling*partyScaling;
    }

    /**
     * Determines and sets the target adventurer for the expedition based on the target type.
     * I.e. based on strongest, perceptive or random.
     */
    public void assertChosenAdventurer() {
        this.chosenAdventurer = switch (this.target) {
            case STRONGEST -> partyService.getStrongestAdventurer();
            case PERCEPTIVE -> partyService.getPerceptiveAdventurer();
            case RANDOM -> partyService.getRandomAdventurer();
            default -> null;
        };
    }

    /**
     * This is the functionality that actually applies the changes to either our party, or chosenAdventurer
     * the specific chosenAdventurer is defined in the constructor
     * Note, that a gold change can happen in either case, and is kept a degree seperate to both stamina/perception
     * throughout the code, notice that when we lose gold, we don't change it by difficulty.
     * EG: Spend 1000 Gold, you shouldn't be charged 1014.
     */
    public void makeChange(){
        assertChosenAdventurer(); //asserts, as characters can die within a sequence
        double difficulty = getDifficulty();
        if (this.target == ExpeditionTarget.PARTY){
            partyService.changePartyStamina((int)(Math.round(this.staminaChange*difficulty)));
            partyService.changePartyPerception((int)(Math.round(this.perceptionChange*difficulty)));
        } else {
            chosenAdventurer.changeStamina((int)(Math.round(this.staminaChange*difficulty)));
            chosenAdventurer.changePerception((int)(Math.round(this.perceptionChange*difficulty)));
        }
        if (this.goldChange >= 0){
            gameState.addGold((int)(Math.ceil(this.goldChange*difficulty)));
        } else {
            gameState.spendGold(abs((int)(this.goldChange)));}
    }       //keeping unchanged cause some events dictate spending specific gold amounts

    /**
     * Gets the string of an expedition change
     * @return a string of text, being the culmination of all changes made,
     * {@code changeTextCreator} is called if a change IS made to any stat,
     * if no changes at all occur, returns "You walk away feeling unchanged..."
     * This is passed and taken by our ExpeditionOption this change is a child of.
     */
    public String getChangeText(){
        String text = "";
        if (perceptionChange != 0) {
            text += changeTextCreator(perceptionChange,false)+" perception";}
        if (staminaChange != 0) {
            if (!text.isEmpty()) text += "\n"; //Complete inside, so it doesn't ALWAYS make a new line
            text += changeTextCreator(staminaChange,false)+" stamina";}
        if (goldChange != 0) {
            if (!text.isEmpty()) text += "\n";
            text += changeTextCreator(goldChange, true)+" Gold";}
        if (text.isEmpty()) {
            text = "You walk away feeling unchanged...";
        }
        return text;
    }

    /**
     * Builds a string describing the stat gain or loss for an adventurer or whole party
     * @param change being the integer number we intend to change by,
     * @param goldCheck, gold should stay static when changing, if we make a deal for (1000 gold), you shouldn't be charged (1023)
     * @return The String of text, which clarifies who lost/gained a specific amount of some statistic (added in getChangeText()).
     */
    public String changeTextCreator(int change, boolean goldCheck){
        String targetTitle;
        String text = "";
        double newChange;
        if (this.target == ExpeditionTarget.PARTY || goldCheck){targetTitle = "The Party";}  //don't want to say "Character" gained gold, but rather party
        else {targetTitle = this.chosenAdventurer.getName();}
        if (!goldCheck){
            double difficulty = getDifficulty();
            newChange = (change*difficulty);
        } else {
            newChange = change;
        }
        if (newChange > 0) { text += targetTitle + " gained " +(int)Math.round(newChange); }
        else if (newChange < 0) { text += targetTitle+" lost " + abs((int)Math.round(newChange));}
        return text;
    }
}