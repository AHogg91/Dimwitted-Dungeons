package seng201.team0.models.expeditionModels;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.PartyService;

import java.util.Random;

import static seng201.team0.models.expeditionModels.ExpeditionTarget.*;

/**
 * The ExpeditionCheck class is used to determine whether or not an ExpeditionOption has been passed,
 * can make checks for individual party members or the party as a whole.
 */
public class ExpeditionCheck {
    private final GameState gameState;
    private final int perceptionThreshold;
    private final int staminaThreshold;
    private final int goldThreshold;

    private Adventurer chosenAdventurer;
    private final PartyService partyService;
    private final ExpeditionTarget target;

    /**
     * Constructor for expedition check
     * @param gameState, passed to most classes, holds static information that needs to be accessed from many points.
     * @param target, an ExpeditionTarget, defines whom the changes should apply to
     * @param perceptionThreshold, an integer that clarifies roundabout how high the bar for the perception check should be.
     * @param staminaThreshold, an integer that clarifies roundabout how high the bar for the stamina check should be.
     * @param goldThreshold, an integer that clarifies how high the bar for the gold check should be.
     */
    public ExpeditionCheck(GameState gameState, ExpeditionTarget target, int perceptionThreshold, int staminaThreshold, int goldThreshold){
        this.gameState=gameState;
        this.perceptionThreshold=perceptionThreshold;
        this.staminaThreshold=staminaThreshold;
        this.goldThreshold=goldThreshold;

        this.target = target;
        this.partyService=new PartyService(gameState);
        assertChosenAdventurer(); //Note, added here so we can test.

    }

    /**
     * Getter for the expedition target
     * @return the expeditionTarget for whom we intend to apply changes to.
     */
    public ExpeditionTarget getTarget(){
        return this.target;
    }

    /**
     * Re-defines who the Check should apply to, updated as characters often die/retire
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
     * Need to call assertChosenAdventurer, as there are many instances where the 'best-suited'
     * character changes before we can call the method.
     * @return the chosenAdventurer, depending on target, if target is PARTY, returns null.
     */
    public Adventurer getChosenAdventurer(){
        assertChosenAdventurer();
        return chosenAdventurer;
    }

    /**
     * Gets difficulty for an expedition
     * Being a small scaling factor per expedition completed, a scaling per party member, only applies to partyChecks,
     * otherwise, individual checks become impossible - Also as events typically give entire party stamina/perception.
     * This is then multiplied by the game difficulty.
     * Note that gameState has difficulty inversed (1.5 easy, 1 normal, 0.5 hard) so addons here may seem inverted.*
     * @return double 'difficulty',
     */
    public double getDifficulty(){ //note public, for testing
        double partyScaling =1;
        double expeditionScaling = 1 - (gameState.getCompletedExpeditions()*0.05); //decreasing 5% per expedition Completed
        if (this.target==ExpeditionTarget.PARTY) {
            partyScaling = 1 - (gameState.getActiveParty().size() - 3) * 0.2;} //way less convoluted, less balancing tho makes individual checks really hard
        return gameState.getDifficulty()*expeditionScaling*partyScaling;
    }

    /**
     * Determines whether the general check has been passed.
     * @return whether the general check has been passed.
     * This is determined by ensuring all stat checks have been passed.
     * The checks here are defined by the constructor, and some difficulty defined above.
     * Note, that random variance is omitted from difficulty above, and applied after the fact here.
     * To prevent errors with pre-defined test-code (ask partner), we must DIVIDE by our difficulty, to scale correctly.
     */
    public boolean makeCheck(){
        assertChosenAdventurer();
        double difficulty = getDifficulty();
        if (this.target==ExpeditionTarget.PARTY) {
            return partyService.partyTotalStamina() >= (staminaThreshold/difficulty)
                && partyService.partyTotalPerception() >= (perceptionThreshold/difficulty)
                && gameState.getGold() >= goldThreshold;
        } else {
            return this.chosenAdventurer.getStamina() >= (staminaThreshold/difficulty)
                && this.chosenAdventurer.getPerception() >= (perceptionThreshold/difficulty)
                    && gameState.getGold() >= goldThreshold;
        }
    }

}
