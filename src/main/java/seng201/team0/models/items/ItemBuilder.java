package seng201.team0.models.items;

public interface ItemBuilder {

    ItemBuilder withName(String name);
    ItemBuilder withDescription(String description);
    ItemBuilder withCost(int cost);
    ItemBuilder withStamina(int stamina);
    ItemBuilder withPerception(int perception);
    ItemBuilder withPay(int pay);
    ItemBuilder withApplyWholeParty(Boolean applyWholeParty);
    ItemBuilder withApplyToAdventurer(Boolean applyToAdventurer);
    Item build();
}
