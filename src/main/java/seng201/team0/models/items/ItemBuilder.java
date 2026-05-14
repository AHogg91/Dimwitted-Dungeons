package seng201.team0.models.items;

/**
 * Interface for building an item model.
 */
public interface ItemBuilder {

    /** If item should have a name
     * @param name String of item name
     * @return this builder with name set
     */
    ItemBuilder withName(String name);
    /** If item should have a description
     * @param description String of item description
     * @return this builder with description set
     */
    ItemBuilder withDescription(String description);
    /** If item should have a cost
     * @param cost integer which is the cost of the item
     * @return this builder with cost set
     */
    ItemBuilder withCost(int cost);
    /** If item should alter adventurer stamina
     * @param stamina integer which is the item stamina that applies to adventurers
     * @return this builder with stamina set
     */
    ItemBuilder withStamina(int stamina);
    /** If item should alter adventurer perception
     * @param perception integer which is the item perception that applies to adventurers
     * @return this builder with perception set
     */
    ItemBuilder withPerception(int perception);
    /** If item should alter adventurer pay
     * @param pay integer which is the item pay that reduces adventurers pay
     * @return this builder with pay set
     */
    ItemBuilder withPay(int pay);
    /** If item should apply to whole party
     * @param applyWholeParty boolean which is true if item applies to the whole party.
     * @return this builder with applyWholeParty set
     */
    ItemBuilder withApplyWholeParty(boolean applyWholeParty);
    /** if item should apply to an individual adventurer
     * @param applyToAdventurer boolean which is true if the item applies to a single adventurer
     * @return this builder with applyToAdventurer set
     */
    ItemBuilder withApplyToAdventurer(boolean applyToAdventurer);
    /** Builds an item
     * @return The built item instance
     */
    Item build();
}
