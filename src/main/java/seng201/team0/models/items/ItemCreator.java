package seng201.team0.models.items;

import java.util.List;

/**
 * Creates items using item builder that are stored in a item list to be used for guild hall / shop
 */
public class ItemCreator {

    /**
     * Method that creates a list of items with item builder.
     * Can easily add new items to list.
     * @return List containing items made with item builder
     */
    public List<Item> getAllItems() {
        return List.of(
                new ItemBuilderImpl().withName("Mocha").withDescription("Gives 5 stamina to an adventurer").withCost(25).withStamina(5).withApplyToAdventurer(true).build(),
                new ItemBuilderImpl().withName("Lucky Ring").withDescription("Gives 5 perception to an adventurer").withCost(25).withPerception(5).withApplyToAdventurer(true).build(),
                new ItemBuilderImpl().withName("Jug of water").withDescription("Gives current party 5 stamina. Refreshing!").withCost(100).withStamina(5).withApplyWholeParty(true).build(),
                new ItemBuilderImpl().withName("A bag of golden apples").withDescription("Gives current party 5 perception. Tasty!").withCost(100).withPerception(5).withApplyWholeParty(true).build(),
                new ItemBuilderImpl().withName("Discount Card").withDescription("Reduces pay by 10 to an adventurer. Doesn't go below 0").withCost(25).withPay(10).withApplyToAdventurer(true).build(),
                new ItemBuilderImpl().withName("Bison Steak").withDescription("Gives 10 stamina to an adventurer").withCost(50).withStamina(10).withApplyToAdventurer(true).build(),
                new ItemBuilderImpl().withName("5 Leaf Clover").withDescription("Gives 10 perception to an adventurer").withCost(50).withPerception(10).withApplyToAdventurer(true).build(),
                new ItemBuilderImpl().withName("Rejuvenation Potion").withDescription("Gives current party 10 stamina").withCost(150).withStamina(10).withApplyWholeParty(true).build(),
                new ItemBuilderImpl().withName("Pink Pearl").withDescription("Gives current party 10 perception").withCost(150).withPerception(10).withApplyWholeParty(true).build(),
                new ItemBuilderImpl().withName("New Contracts").withDescription("Reduces pay by 10 to whole party. Doesn't go below 0").withCost(200).withPay(10).withApplyWholeParty(true).build()
        );
    }
}
