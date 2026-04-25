package seng201.team0.unittests.services;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.NamePool;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


/**
 * Test creating NamePool
 * Very simple class, only one method don't need many tests
 */
public class NamePoolTest {

    private NamePool namePoolTester;

    @BeforeEach
    public void setUpTest() {
        namePoolTester = new NamePool();
    }

    /**
     * Test if the names have a first and last name
     */
    @Test
    void namesHaveFirstAndLastName() {
        String name = namePoolTester.nextName();
        String[] parts = name.split(" ", 2);
        assertEquals(2, parts.length);
    }

    /**
     * Test if there is duplicates
     */
    @Test
    void noDuplicatesTest() {
        String first = namePoolTester.nextName();
        String second = namePoolTester.nextName();
        assertNotEquals(first, second);
    }

    //No need to test if run out of names, 5 set up names + 15*5 (shop at max expeditions selected)
    // = 80 possible name choices, but currently have 15*15=225 name options

}
