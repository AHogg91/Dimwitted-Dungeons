package seng201.team0.models.expeditionModels;

/**
 * ExpeditionTarget is what we use to define who an ExpeditionChange, or ExpeditionCheck, applies to.
 */
public enum ExpeditionTarget {
    PARTY, /**Applies to all adventurers in active party*/
    STRONGEST, /**Chooses the character with the highest Stamina*/
    PERCEPTIVE, /**Chooses the character with the highest Perception*/
    RANDOM; /**Chooses a random adventurer in active party*/
}
