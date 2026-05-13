package seng201.team0.models.expeditionModels;

/**
 * ExpeditionTarget is what we use to define who an ExpeditionChange, or ExpeditionCheck, applies to.
 */
public enum ExpeditionTarget {
    /**Applies to all adventurers in active party*/
    PARTY,
    /**Chooses the character with the highest Stamina*/
    STRONGEST,
    /**Chooses the character with the highest Perception*/
    PERCEPTIVE,
    /**Chooses a random adventurer in active party*/
    RANDOM;
}
