package seng201.team0.models.items;

public class ItemBuilderImpl implements ItemBuilder{

    private String name;
    private String description;
    private int cost;
    private int stamina;
    private int perception;
    private int pay;
    private boolean applyWholeParty;
    private boolean applyToAdventurer;

    @Override
    public ItemBuilder withName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public ItemBuilder withDescription(String description) {
        this.description = description;
        return this;
    }

    @Override
    public ItemBuilder withCost(int cost) {
        this.cost = cost;
        return this;
    }

    @Override
    public ItemBuilder withStamina(int stamina) {
        this.stamina = stamina;
        return this;
    }

    @Override
    public ItemBuilder withPerception(int perception) {
        this.perception = perception;
        return this;
    }

    @Override
    public ItemBuilder withPay(int pay) {
        this.pay = pay;
        return this;
    }

    @Override
    public ItemBuilder withApplyWholeParty(Boolean applyWholeParty) {
        this.applyWholeParty = applyWholeParty;
        return this;
    }

    @Override
    public ItemBuilder withApplyToAdventurer(Boolean applyToAdventurer) {
        this.applyToAdventurer = applyToAdventurer;
        return this;
    }

    @Override
    public Item build() {
        return new Item(name, description, cost, stamina, perception, pay, applyWholeParty, applyToAdventurer);
    }
}
