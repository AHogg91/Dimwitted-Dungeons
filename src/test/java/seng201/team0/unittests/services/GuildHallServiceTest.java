package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.models.items.ItemBuilderImpl;
import seng201.team0.services.BuyResult;
import seng201.team0.services.GuildHallService;

import java.util.List;

import static org.junit.Assert.assertNotSame;
import static org.junit.jupiter.api.Assertions.*;

public class GuildHallServiceTest {

    private GameState gameStateTester;
    private GuildHallService guildHallServiceTester;

    @BeforeEach
    public void setUpTest() {
        gameStateTester = new GameState();
        guildHallServiceTester = new GuildHallService(gameStateTester);
    }

    @Test
    void constructorGenerates5Adventurers() {
        assertEquals(5, guildHallServiceTester.getAvailableAdventurers().size());
    }

    @Test
    void constructorGenerates5Items() {
        assertEquals(5, guildHallServiceTester.getCurrentItems().size());
    }

    @Test
    void refreshGenerates5items() {
        assertEquals(5, guildHallServiceTester.getCurrentItems().size());
    }

    @Test
    void refreshReplacesItems() {
        List<Item> current = List.copyOf(guildHallServiceTester.getCurrentItems()); //need copy of as otherwise pointers change, not actual value
        guildHallServiceTester.refresh();
        assertNotSame(current, guildHallServiceTester.getCurrentItems());
    }

    @Test
    void isBuySuccessNOGOLD() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 2000,  1); //gameState gives initial 1000 gold so need to be more than that
        assertEquals(BuyResult.NO_GOLD, guildHallServiceTester.isBuySuccess(adventurer));
    }

    @Test
    void isBuySuccessSUCCESSPARTY() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 100,  1);
        assertEquals(BuyResult.SUCCESS_PARTY, guildHallServiceTester.isBuySuccess(adventurer));
    }

    @Test
    void isBuySuccessSUCCESSPARTYSpendGold() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 100,  1);
        guildHallServiceTester.isBuySuccess(adventurer);
        assertEquals(900, gameStateTester.getGold());
    }

    @Test
    void isBuySuccessSUCCESSPARTYAddToParty() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 100,  1);
        guildHallServiceTester.isBuySuccess(adventurer);
        assertTrue(gameStateTester.getActiveParty().contains(adventurer));
    }

    @Test
    void isBuySuccessSUCCESSPARTYExactGold() {
        Adventurer adventurer = new Adventurer("a", 1, 1, 1000,  1);
        assertEquals(BuyResult.SUCCESS_PARTY, guildHallServiceTester.isBuySuccess(adventurer));
    }

    @Test
    void isBuySuccessSUCCESSRESERVE() {
        fillActiveParty();
        Adventurer adventurer = new Adventurer("a", 1, 1, 100,  1);
        assertEquals(BuyResult.SUCCESS_RESERVE, guildHallServiceTester.isBuySuccess(adventurer));
    }

    @Test
    void isBuySuccessSUCCESSRESERVESpendGold() {
        fillActiveParty();
        Adventurer adventurer = new Adventurer("a", 1, 1, 100,  1);
        guildHallServiceTester.isBuySuccess(adventurer);
        assertEquals(900, gameStateTester.getGold());
    }

    @Test
    void isBuySuccessSUCCESSRESERVEAddToReserveParty() {
        fillActiveParty();
        Adventurer adventurer = new Adventurer("a", 1, 1, 100,  1);
        guildHallServiceTester.isBuySuccess(adventurer);
        assertTrue(gameStateTester.getReserveParty().contains(adventurer));
    }

    @Test
    void isBuySuccessFULL() {
        fillActiveParty();
        for (int i = 0; i < 5; i++) {
            gameStateTester.addToReserves(new Adventurer("testy", 1, 1, 1, 1));
        }
        Adventurer adventurer = new Adventurer("a", 1, 1, 100,  1);
        assertEquals(BuyResult.FULL, guildHallServiceTester.isBuySuccess(adventurer));
    }

    @Test
    void isBuySuccessNOGOLDAndFULL() {
        fillActiveParty();
        for (int i = 0; i < 5; i++) {
            gameStateTester.addToReserves(new Adventurer("testy", 1, 1, 1, 1));
        }
        Adventurer adventurer = new Adventurer("a", 1, 1, 2000,  1);
        // Want no gold over being full as the player can always go to manage party and retire an adventurer.
        // But the only way to get gold is doing expeditions.
        assertEquals(BuyResult.NO_GOLD, guildHallServiceTester.isBuySuccess(adventurer));
    }

    @Test
    void isItemBuySuccessNOGOLD() {
        Item item = new ItemBuilderImpl().withCost(2000).build();
        assertEquals(BuyResult.NO_GOLD, guildHallServiceTester.isItemBuySuccess(item));
    }

    @ Test
    void isItemBuySuccessSUCCESSITEMSTORAGE() {
        Item item = new ItemBuilderImpl().withCost(100).withApplyToAdventurer(true).build();
        assertEquals(BuyResult.SUCCESS_ITEM_STORAGE, guildHallServiceTester.isItemBuySuccess(item));
    }

    @Test
    void isItemBuySuccessSUCCESSITEMSTORAGESpendGold() {
        Item item = new ItemBuilderImpl().withCost(100).withApplyToAdventurer(true).build();
        guildHallServiceTester.isItemBuySuccess(item);
        assertEquals(900, gameStateTester.getGold());
    }

    @Test
    void isItemBuySuccessSUCCESSITEMSTORAGEExactGold() {
        Item item = new ItemBuilderImpl().withCost(1000).withApplyToAdventurer(true).build();
        assertEquals(BuyResult.SUCCESS_ITEM_STORAGE, guildHallServiceTester.isItemBuySuccess(item));
    }

    @Test
    void isItemBuySuccessSUCCESSITEMSTORAGEAddToStorage() {
        Item item = new ItemBuilderImpl().withCost(100).withApplyToAdventurer(true).build();
        guildHallServiceTester.isItemBuySuccess(item);
        assertTrue(gameStateTester.getItemStorage().contains(item));
    }

    @Test
    void isItemBuySuccessSUCCESSITEMAPPLIED() {
        Item item = new ItemBuilderImpl().withCost(100).withApplyWholeParty(true).build();
        assertEquals(BuyResult.SUCCESS_ITEM_APPLIED, guildHallServiceTester.isItemBuySuccess(item));
    }

    @Test
    void isItemBuySuccessSUCCESSITEMAPPLIEDSpendGold() {
        Item item = new ItemBuilderImpl().withCost(100).withApplyWholeParty(true).build();
        guildHallServiceTester.isItemBuySuccess(item);
        assertEquals(900, gameStateTester.getGold());
    }

    @Test
    void isItemBuySuccessFULL() {
        for (int i = 0; i < 5; i++) {
            gameStateTester.addToItemStorage(new ItemBuilderImpl().build());
        }
        Item item = new ItemBuilderImpl().withCost(100).withApplyToAdventurer(true).build();
        assertEquals(BuyResult.FULL, guildHallServiceTester.isItemBuySuccess(item));
    }

    @Test
    void isItemBuySuccessSUCCESSITEMAPPLIEDStorageFull() {
        for (int i = 0; i < 5; i++) {
            gameStateTester.addToItemStorage(new ItemBuilderImpl().build());
        }
        Item item = new ItemBuilderImpl().withCost(100).withApplyWholeParty(true).build();
        assertEquals(BuyResult.SUCCESS_ITEM_APPLIED, guildHallServiceTester.isItemBuySuccess(item));
    }

    @Test
    void isItemBuySuccessIncreasePartyStamina() {
        Adventurer adventurer = new Adventurer("testy", 10, 1, 1, 1);
        gameStateTester.addToParty(adventurer);
        int initialStam = adventurer.getStamina();
        Item item = new ItemBuilderImpl().withStamina(10).withCost(100).withApplyWholeParty(true).build();
        guildHallServiceTester.isItemBuySuccess(item);
        assertEquals(initialStam + 10, adventurer.getStamina());
    }

    @Test
    void isItemBuySuccessIncreasePartyPerception() {
        Adventurer adventurer = new Adventurer("testy", 1, 10, 1, 1);
        gameStateTester.addToParty(adventurer);
        int initialPerception = adventurer.getPerception();
        Item item = new ItemBuilderImpl().withPerception(10).withCost(100).withApplyWholeParty(true).build();
        guildHallServiceTester.isItemBuySuccess(item);
        assertEquals(initialPerception + 10, adventurer.getPerception());
    }

    @Test
    void isItemBuySuccessDecreasePartyPay() {
        Adventurer adventurer = new Adventurer("testy", 1, 1, 1, 20);
        gameStateTester.addToParty(adventurer);
        int initialPay = adventurer.getPay();
        Item item = new ItemBuilderImpl().withPay(10).withCost(100).withApplyWholeParty(true).build();
        guildHallServiceTester.isItemBuySuccess(item);
        assertEquals(initialPay - 10, adventurer.getPay());
    }

    @Test
    void isItemBuySuccessDecreasePartyPayNotZero() {
        Adventurer adventurer = new Adventurer("testy", 1, 1, 1, 20);
        gameStateTester.addToParty(adventurer);
        Item item = new ItemBuilderImpl().withPay(20).withCost(100).withApplyWholeParty(true).build();
        guildHallServiceTester.isItemBuySuccess(item);
        assertEquals(1, adventurer.getPay());
    }

    @Test
    void isAdventurerPurchasesCorrect() {
        Adventurer adventurer = guildHallServiceTester.getAvailableAdventurers().getFirst();
        assertFalse(guildHallServiceTester.isAdventurerPurchases(0)); //before
        guildHallServiceTester.isBuySuccess(adventurer);
        assertTrue(guildHallServiceTester.isAdventurerPurchases(0)); //after

    }

    @Test
    void isItemPurchasesCorrect() {
        Item item = guildHallServiceTester.getCurrentItems().getFirst();
        assertFalse(guildHallServiceTester.isItemPurchases(0)); //before
        guildHallServiceTester.isItemBuySuccess(item);
        assertTrue(guildHallServiceTester.isItemPurchases(0)); //after
    }

    @Test
    void refreshResetItemPurchases() {
        Item item = guildHallServiceTester.getCurrentItems().getFirst();
        guildHallServiceTester.isItemBuySuccess(item);
        assertTrue(guildHallServiceTester.isItemPurchases(0)); //before
        guildHallServiceTester.refresh();
        assertFalse(guildHallServiceTester.isItemPurchases(0));
    }


    /**
     * Fills up active party slots in gameState to help test reserve party which requires active to be full.
     */
    private void fillActiveParty() {
        for (int i = 0; i < 5; i++) {
            gameStateTester.addToParty(new Adventurer("testy", 1, 1, 1, 1));
        }
    }


}
