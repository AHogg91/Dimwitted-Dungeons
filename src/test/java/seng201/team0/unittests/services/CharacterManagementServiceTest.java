package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.models.items.ItemBuilderImpl;
import seng201.team0.services.CharacterManagementService;

import static org.junit.jupiter.api.Assertions.*;

public class CharacterManagementServiceTest {

    private GameState gameStateTester;
    private CharacterManagementService characterManagementServiceTester;

    @BeforeEach
    public void setUpTest() {
        gameStateTester = new GameState();
        characterManagementServiceTester = new CharacterManagementService(gameStateTester);
    }

    @Test
    void retireAdventurerMainParty() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToParty(adventurer);
        characterManagementServiceTester.retireAdventurer(0, true); //put in index 0 as first adventurer
        assertFalse(gameStateTester.getActiveParty().contains(adventurer));
    }

    @Test
    void retireAdventurerReserveParty() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToReserves(adventurer);
        characterManagementServiceTester.retireAdventurer(0, false);
        assertFalse(gameStateTester.getReserveParty().contains(adventurer));
    }

    @Test
    void sellItemAddsGold() {
        Item item = new ItemBuilderImpl().withCost(100).withApplyToAdventurer(true).build();
        gameStateTester.addToItemStorage(item);
        int goldBefore = gameStateTester.getGold();
        characterManagementServiceTester.sellItem(item);
        assertEquals(goldBefore + 100, gameStateTester.getGold());
    }

    @Test
    void sellItemRemovesItem() {
        Item item = new ItemBuilderImpl().withCost(100).withApplyToAdventurer(true).build();
        gameStateTester.addToItemStorage(item);
        characterManagementServiceTester.sellItem(item);
        assertFalse(gameStateTester.getItemStorage().contains(item));
    }

    @Test
    void equipItemMainPartyChangeStamina() {
        Item item = new ItemBuilderImpl().withStamina(10).withApplyToAdventurer(true).build();
        gameStateTester.addToItemStorage(item);
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        int initialStamina = adventurer.getStamina();
        gameStateTester.addToParty(adventurer);
        characterManagementServiceTester.equipItem(0, 0, true); //both are at index 0 since they are first item/adventurer added
        assertEquals(initialStamina + 10, adventurer.getStamina());
    }

    @Test
    void equipItemMainPartyChangePerception() {
        Item item = new ItemBuilderImpl().withPerception(10).withApplyToAdventurer(true).build();
        gameStateTester.addToItemStorage(item);
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        int initialPerception = adventurer.getPerception();
        gameStateTester.addToParty(adventurer);
        characterManagementServiceTester.equipItem(0, 0, true);
        assertEquals(initialPerception + 10, adventurer.getPerception());
    }

    @Test
    void equipItemMainPartyChangePay() {
        Item item = new ItemBuilderImpl().withPay(10).withApplyToAdventurer(true).build();
        gameStateTester.addToItemStorage(item);
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 20);
        int initialPay = adventurer.getPay();
        gameStateTester.addToParty(adventurer);
        characterManagementServiceTester.equipItem(0, 0, true);
        assertEquals(initialPay - 10, adventurer.getPay());
    }

    @Test
    void equipItemReservePartyChangeStamina() {
        Item item = new ItemBuilderImpl().withStamina(10).withApplyToAdventurer(true).build();
        gameStateTester.addToItemStorage(item);
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        int initialStamina = adventurer.getStamina();
        gameStateTester.addToReserves(adventurer);
        characterManagementServiceTester.equipItem(0, 0, false);
        assertEquals(initialStamina + 10, adventurer.getStamina());
    }

    @Test
    void equipItemReservePartyChangePerception() {
        Item item = new ItemBuilderImpl().withPerception(10).withApplyToAdventurer(true).build();
        gameStateTester.addToItemStorage(item);
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        int initialPerception = adventurer.getPerception();
        gameStateTester.addToReserves(adventurer);
        characterManagementServiceTester.equipItem(0, 0, false);
        assertEquals(initialPerception + 10, adventurer.getPerception());
    }

    @Test
    void equipItemReservePartyChangePay() {
        Item item = new ItemBuilderImpl().withPay(10).withApplyToAdventurer(true).build();
        gameStateTester.addToItemStorage(item);
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 20);
        int initialPay = adventurer.getPay();
        gameStateTester.addToReserves(adventurer);
        characterManagementServiceTester.equipItem(0, 0, false);
        assertEquals(initialPay - 10, adventurer.getPay());
    }

    @Test
    void equipItemRemovesItemFromStorage() {
        Item item = new ItemBuilderImpl().build();
        gameStateTester.addToItemStorage(item);
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToParty(adventurer);
        characterManagementServiceTester.equipItem(0, 0, true);
        assertFalse(gameStateTester.getItemStorage().contains(item));
    }

    @Test
    void ifRetireMainPartyTrueAndPartyEmpty() {
        assertFalse(characterManagementServiceTester.ifRetire(true));
    }

    @Test
    void ifRetireMainPartyTrueAndPartyIsOne() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToParty(adventurer);
        assertFalse(characterManagementServiceTester.ifRetire(true));
    }

    @Test
    void ifRetireMainPartyTrueAndPartyGreaterThanOne() {
        Adventurer adventurer1 = new Adventurer("a", 1, 1, 1, 1);
        Adventurer adventurer2 = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToParty(adventurer1);
        gameStateTester.addToParty(adventurer2);
        assertTrue(characterManagementServiceTester.ifRetire(true));
    }

    @Test
    void ifRetireMainPartyFalseAndPartyEmpty() {
        assertFalse(characterManagementServiceTester.ifRetire(false));
    }

    @Test
    void ifRetireMainPartyFalseAndReserveIsOne() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToReserves(adventurer);
        assertFalse(characterManagementServiceTester.ifRetire(false));
    }

    @Test
    void ifRetireMainPartyFalseAndReserveIsGreaterThanOneAndActiveEmpty() {
        Adventurer adventurer1 = new Adventurer("a", 1, 1, 1, 1);
        Adventurer adventurer2 = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToReserves(adventurer1);
        gameStateTester.addToReserves(adventurer2);
        assertTrue(characterManagementServiceTester.ifRetire(false));
    }

    @Test
    void ifRetireMainPartyFalseAndActiveNotEmpty() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToParty(adventurer);
        assertTrue(characterManagementServiceTester.ifRetire(false));
    }

    @Test
    void ifRetireMainPartyFalseAndReserveIsGreaterThanOneAndActiveNotEmpty() {
        Adventurer adventurer1 = new Adventurer("a", 1, 1, 1, 1);
        Adventurer adventurer2 = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToReserves(adventurer1);
        gameStateTester.addToReserves(adventurer2);
        Adventurer adventurer3 = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToParty(adventurer3);
        assertTrue(characterManagementServiceTester.ifRetire(false));
    }

    // I used multiple assertions per test otherwise test file would be huge with relatively pointless tests.

    @Test
    void swapAdventurerActiveToReserve() {
        Adventurer active = new Adventurer("a", 1, 1, 1, 1);
        Adventurer reserve = new Adventurer("b", 1, 1, 1, 1);
        gameStateTester.addToParty(active);
        gameStateTester.addToReserves(reserve);

        characterManagementServiceTester.swapAdventurer(0, true, 0);

        assertTrue(gameStateTester.getActiveParty().contains(reserve));
        assertTrue(gameStateTester.getReserveParty().contains(active));
        assertFalse(gameStateTester.getActiveParty().contains(active));
        assertFalse(gameStateTester.getReserveParty().contains(reserve));
    }

    @Test
    void swapAdventurerReserveToActive() {
        Adventurer active = new Adventurer("a", 1, 1, 1, 1);
        Adventurer reserve = new Adventurer("b", 1, 1, 1, 1);
        gameStateTester.addToParty(active);
        gameStateTester.addToReserves(reserve);

        characterManagementServiceTester.swapAdventurer(0, false, 0);

        assertTrue(gameStateTester.getActiveParty().contains(reserve));
        assertTrue(gameStateTester.getReserveParty().contains(active));
        assertFalse(gameStateTester.getActiveParty().contains(active));
        assertFalse(gameStateTester.getReserveParty().contains(reserve));
    }

    @Test
    void swapAdventurerActiveNoTarget() {
        Adventurer active = new Adventurer("a", 1, 1, 1, 1);
        Adventurer reserve = new Adventurer("b", 1, 1, 1, 1);
        gameStateTester.addToParty(active);
        gameStateTester.addToReserves(reserve);

        characterManagementServiceTester.swapAdventurer(0, true, 2); // no selected adventurer to swap

        assertTrue(gameStateTester.getReserveParty().contains(active));
        assertFalse(gameStateTester.getActiveParty().contains(active));
    }

    @Test
    void swapAdventurerReserveNoTarget() {
        Adventurer active = new Adventurer("a", 1, 1, 1, 1);
        Adventurer reserve = new Adventurer("b", 1, 1, 1, 1);
        gameStateTester.addToReserves(reserve);
        gameStateTester.addToParty(active);

        characterManagementServiceTester.swapAdventurer(0, false, 2); // same here

        assertTrue(gameStateTester.getActiveParty().contains(reserve));
        assertFalse(gameStateTester.getReserveParty().contains(reserve));
    }

    @Test
    void isActivePartyEmptyTrue() {
        assertTrue(characterManagementServiceTester.isActivePartyEmpty());
    }

    @Test
    void isActivePartyEmptyFalse() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1, 1);
        gameStateTester.addToParty(adventurer);
        assertFalse(characterManagementServiceTester.isActivePartyEmpty());
    }

}
