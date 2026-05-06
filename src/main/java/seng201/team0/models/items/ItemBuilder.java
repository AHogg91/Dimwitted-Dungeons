package seng201.team0.models.items;

/**
 * Interface for building an item model.
 */
public interface ItemBuilder {

    /** If item should have a name */
    ItemBuilder withName(String name);
    /** If item should have a description */
    ItemBuilder withDescription(String description);
    /** If item should have a cost */
    ItemBuilder withCost(int cost);
    /** If item should alter adventurer stamina */
    ItemBuilder withStamina(int stamina);
    /** If item should alter adventurer perception */
    ItemBuilder withPerception(int perception);
    /** If item should alter adventurer pay */
    ItemBuilder withPay(int pay);
    /** If item should apply to whole party */
    ItemBuilder withApplyWholeParty(Boolean applyWholeParty);
    /** if item should apply to a individual adventurer */
    ItemBuilder withApplyToAdventurer(Boolean applyToAdventurer);
    /** build an item */
    Item build();
}
