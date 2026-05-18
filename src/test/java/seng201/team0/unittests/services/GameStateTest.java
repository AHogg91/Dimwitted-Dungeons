package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.models.items.ItemBuilderImpl;
import seng201.team0.services.GuildHallService;

import static org.junit.jupiter.api.Assertions.*;

public class GameStateTest {

    GameState gameStateTester;

    @BeforeEach
    public void setUpTest() {
        gameStateTester = new GameState();
    }

    @Test
    void setAndGetGuildNameCorrect() {
        String name = "Very epic name";
        gameStateTester.setGuildName(name);
        assertEquals(name, gameStateTester.getGuildName());
    }

    @Test
    void addGoldAddsGold() {
        int amount = 10;
        gameStateTester.addGold(amount);
        assertEquals(1010, gameStateTester.getGold());
    }

    @Test
    void spendGoldSpendsGold() {
        int amount = 10;
        gameStateTester.spendGold(amount);
        assertEquals(990, gameStateTester.getGold());
    }

    @Test
    void SpendGoldThrowsAboveGoldAmount() {
        int amount = 1100;
        assertThrows(IllegalStateException.class, () -> gameStateTester.spendGold(amount));
        // https://docs.junit.org/6.0.3/writing-tests/assertions.html
    }

    @Test
    void setAndGetDifficulty() {
        double difficulty = 1.5;
        gameStateTester.setDifficulty(difficulty);
        assertEquals(difficulty, gameStateTester.getDifficulty());
    }

    @Test
    void addToPartyAddsAdventurer() {
        Adventurer adventurer = new Adventurer("a", 1, 1,1,1);
        gameStateTester.addToParty(adventurer);
        assertTrue(gameStateTester.getActiveParty().contains(adventurer));
    }

    @Test
    void addToPartyThrowsWhenSizeGreaterThanEqualToFive() {
        for (int i = 0; i < 5; i ++) {
            Adventurer adventurer = new Adventurer("a", 1, 1,1,1);
            gameStateTester.addToParty(adventurer);
        }
        Adventurer adventurer = new Adventurer("a", 1, 1,1,1);
        assertThrows(IllegalStateException.class, () -> gameStateTester.addToParty(adventurer));
    }

    @Test
    void removeFromPartyRemovesAdventurer() {
        Adventurer adventurer = new Adventurer("a", 1, 1,1,1);
        gameStateTester.addToParty(adventurer);
        gameStateTester.removeFromParty(adventurer);
        assertFalse(gameStateTester.getActiveParty().contains(adventurer));
    }

    @Test
    void addToReserveAddsAdventurer() {
        Adventurer adventurer = new Adventurer("a", 1, 1,1,1);
        gameStateTester.addToReserves(adventurer);
        assertTrue(gameStateTester.getReserveParty().contains(adventurer));
    }

    @Test
    void addToReservesThrowsWhenSizeGreaterThanEqualToFive() {
        for (int i = 0; i < 5; i ++) {
            Adventurer adventurer = new Adventurer("a", 1, 1,1,1);
            gameStateTester.addToReserves(adventurer);
        }
        Adventurer adventurer = new Adventurer("a", 1, 1,1,1);
        assertThrows(IllegalStateException.class, () -> gameStateTester.addToReserves(adventurer));
    }

    @Test
    void removeFromReservesRemovesAdventurer() {
        Adventurer adventurer = new Adventurer("a", 1, 1,1,1);
        gameStateTester.addToReserves(adventurer);
        gameStateTester.removeFromReserves(adventurer);
        assertFalse(gameStateTester.getReserveParty().contains(adventurer));
    }

    @Test
    void addToItemStorageAddsItem() {
        Item item = new ItemBuilderImpl().build();
        gameStateTester.addToItemStorage(item);
        assertTrue(gameStateTester.getItemStorage().contains(item));
    }

    @Test
    void addToItemStorageThrowsWhenSizeGreaterThanEqualToFive() {
        for (int i = 0; i < 5; i ++) {
            Item item = new ItemBuilderImpl().build();
            gameStateTester.addToItemStorage(item);
        }
        Item item = new ItemBuilderImpl().build();
        assertThrows(IllegalStateException.class, () -> gameStateTester.addToItemStorage(item));
    }

    @Test
    void removeItemFromStorageRemovesItem() {
        Item item = new ItemBuilderImpl().build();
        gameStateTester.addToItemStorage(item);
        gameStateTester.removeFromItemStorage(item);
        assertFalse(gameStateTester.getItemStorage().contains(item));
    }

    @Test
    void getGuildHallServiceGeneratesNewGuildHall() {
        GuildHallService guildHallService = gameStateTester.getGuildHallService();
        assertNotNull(guildHallService);
    }

    @Test
    void getGuildHallServiceGivesSameGuildHall() {
        GuildHallService guildHallService1 = gameStateTester.getGuildHallService();
        GuildHallService guildHallService2 = gameStateTester.getGuildHallService();
        assertSame(guildHallService1, guildHallService2);
    }

    @Test
    void resetGuildHallGivesNewGuildHall() {
        GuildHallService guildHallService1 = gameStateTester.getGuildHallService();
        gameStateTester.resetGuildHall();
        GuildHallService guildHallService2 = gameStateTester.getGuildHallService();
        assertNotSame(guildHallService1, guildHallService2);
    }

    @Test
    void completeExpeditionIncreasesCounter() {
        gameStateTester.completeExpedition();
        assertEquals(1, gameStateTester.getCompletedExpeditions());
    }

    @Test
    void setAndGetExpeditionAmountCorrect() {
        gameStateTester.setExpeditionsAmount(2);
        assertEquals(2, gameStateTester.getExpeditionsAmount());
    }

    @Test
    void getExpeditionTypesTest() {
        assertEquals(3, gameStateTester.getExpeditionTypes().size());
    }
}
