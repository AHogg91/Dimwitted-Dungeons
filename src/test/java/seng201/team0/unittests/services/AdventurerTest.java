package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;

import static org.junit.jupiter.api.Assertions.*;

public class AdventurerTest {

    private Adventurer adventurer1;
    private Adventurer adventurer2;
    private Adventurer adventurer3;
    // Note: this class is just getters and setters which are already tested with other test classes made.
    // Only need to properly test to string and is equal

    @BeforeEach
    public void setupTest() {
        adventurer1 = new Adventurer("a", 1, 1, 1, 1);
        adventurer2 = new Adventurer("a", 1, 1, 1, 1);
        adventurer3 = new Adventurer("b", 2, 2, 2, 2);
    }

    @Test
    void adventurerToString() {
        assertEquals("(a, 1)", adventurer1.toString());
    }

    @Test
    void isEqualSameAdventurer() {
        assertTrue(adventurer1.isEqual(adventurer1));
    }

    @Test
    void isEqualDifferentAdventurerInstance() {
        assertTrue(adventurer1.isEqual(adventurer2));
    }

    @Test
    void isEqualFalse() {
        assertFalse(adventurer1.isEqual(adventurer3));
    }

    // pretty silly to test these individually for coverage
    @Test
    void isEqualStaminaDiffers() {
        assertFalse(adventurer1.isEqual(new Adventurer("a", 2, 1, 1, 1)));
    }

    @Test
    void isEqualPayDiffers() {
        assertFalse(adventurer1.isEqual(new Adventurer("a", 1, 2, 1, 1)));
    }

    @Test
    void isEqualPerceptionDiffers() {
        assertFalse(adventurer1.isEqual(new Adventurer("a", 1, 1, 2, 1)));
    }

    @Test
    void isEqualHireCostDiffers() {
        assertFalse(adventurer1.isEqual(new Adventurer("a", 1, 1, 1, 2)));
    }

}
