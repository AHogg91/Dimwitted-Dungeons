package seng201.team0.models.expeditionModels;

import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.PartyService;

import java.util.Random;

/**
 * The ExpeditionCheck class is used to determine whether or not an ExpeditionOption has been passed,
 * for this, we need some requirements to bound. This class dictates and works in
 */
public class ExpeditionCheck {
    private final GameState gameState;
    private final int perceptionThreshold;
    private final int staminaThreshold;
    private final int goldThreshold;

    private final Adventurer chosenAdventurer;
    private final PartyService partyService;
    private final ExpeditionTarget target;

    /**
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
        this.partyService=new PartyService(gameState.getActiveParty());
        this.chosenAdventurer = switch (this.target) {
            case STRONGEST -> partyService.getStrongestAdventurer();
            case PERCEPTIVE -> partyService.getPerceptiveAdventurer();
            case RANDOM -> partyService.getRandomAdventurer();
            default -> null;
        };
    }

    /**
     * @return the expeditionTarget for whom we intend to apply changes to.
     */
    public ExpeditionTarget getTarget(){
        return this.target;
    }

    /**
     * @return the chosenAdventurer, depending on target, if target is PARTY, returns null.
     */
    public Adventurer getChosenAdventurer(){
        return this.chosenAdventurer;
    }

    /**
     * @return double 'difficulty',
     * Being a small scaling factor per expedition completed, a division of party size by 3 -
     * (Starting party 3 = normal check, party of size 6 twice as hard for balancing, and a wee benefit to individuals),
     * as events typically give entire party stamina/perception,
     * This is then multiplied by the game difficulty.
     * Note that gameState has difficulty inversed (1.5 easy, 1 normal, 0.5 hard) so addons here may seem inverted.
     */
    public double getDifficulty(){
        Random rng = new Random();
        double expeditionScaling = 1 + (gameState.getCompletedExpeditions()*0.01); //decreasing 1% per expedition Completed
        double partyScaling = Math.pow((double) ((6-gameState.getActiveParty().size())/3),0.9); //balances the weight per party, gives a SLIGHT disadvantadge to smaller parties
        return gameState.getDifficulty()*expeditionScaling*partyScaling;
    }

    /**
     * @returns whether the general check has been passed.
     * This is determined by ensuring all stat checks have been passed.
     * The checks here are defined by the constructor, and some difficulty defined above.
     * Note, that random variance is omitted from difficulty above, and applied after the fact here.
     * To prevent errors with pre-defined test-code (ask partner), we must DIVIDE by our difficulty, to scale correctly.
     */
    public boolean makeCheck(){
        double difficulty = getDifficulty();
        Random rng = new Random();
        double variance = 0.95 + (rng.nextDouble() * 0.10); //0.95 to 1.05, so +- 5% variance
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
