package seng201.team0.models.items;

/**
 * Implementation of item build interface to build an item.
 */
public class ItemBuilderImpl implements ItemBuilder{

    /** Fields for item stats. */
    private String name;
    private String description;
    private int cost;
    private int stamina;
    private int perception;
    private int pay;
    private boolean applyWholeParty;
    private boolean applyToAdventurer;

    /** Constructs item with a name */
    @Override
    public ItemBuilder withName(String name) {
        this.name = name;
        return this;
    }

    /** Constructs item with a description */
    @Override
    public ItemBuilder withDescription(String description) {
        this.description = description;
        return this;
    }

    /** Constructs item that changes adventurer cost */
    @Override
    public ItemBuilder withCost(int cost) {
        this.cost = cost;
        return this;
    }

    /** Constructs item that changes adventurer stamina */
    @Override
    public ItemBuilder withStamina(int stamina) {
        this.stamina = stamina;
        return this;
    }

    /** Constructs item that changes adventurer perception */
    @Override
    public ItemBuilder withPerception(int perception) {
        this.perception = perception;
        return this;
    }

    /** Constructs item that changes adventurer pay */
    @Override
    public ItemBuilder withPay(int pay) {
        this.pay = pay;
        return this;
    }

    /** Constructs item that applied to whole party */
    @Override
    public ItemBuilder withApplyWholeParty(Boolean applyWholeParty) {
        this.applyWholeParty = applyWholeParty;
        return this;
    }

    /** Constructs item that is applied to an individual adventurer */
    @Override
    public ItemBuilder withApplyToAdventurer(Boolean applyToAdventurer) {
        this.applyToAdventurer = applyToAdventurer;
        return this;
    }

    /** Builds the item by returning a new item */
    @Override
    public Item build() {
        return new Item(name, description, cost, stamina, perception, pay, applyWholeParty, applyToAdventurer);
    }
}
