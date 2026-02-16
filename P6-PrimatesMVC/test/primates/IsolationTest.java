package primates;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IsolationTest {
    private Isolation isolation;
    private Monkey monkey1;
    private Monkey monkey2;

    @BeforeEach
    void setUp() {
        isolation = new Isolation();
        monkey1 = new Monkey("Max", Species.HOWLER, Sex.MALE, 11.2, 32.0, 7, FavoriteFood.LEAVES,true);
        monkey2 = new Monkey("Momo", Species.HOWLER, Sex.MALE, 11.2, 32.0, 7, FavoriteFood.LEAVES,true);
    }

    @Test
    void testAddMonkey() {
        //a monkey can be added to isolation successfully
        assertTrue(isolation.isEmpty());
        isolation.addMonkey(monkey1);
        assertFalse(isolation.isEmpty());
        //a monkey cannot be added to isolation if it is already full
        assertThrows(IllegalArgumentException.class, () -> isolation.addMonkey(monkey2));
    }

    @Test
    void testRemoveMonkey() {
        assertThrows(IllegalArgumentException.class, () -> isolation.removeMonkey(monkey1)); // Expecting an error since the monkey is not there

        isolation.addMonkey(monkey1);
        assertFalse(isolation.isEmpty());

        isolation.removeMonkey(monkey1);
        assertTrue(isolation.isEmpty()); // Checking if the monkey is successfully removed
    }

    @Test
    void testGetCurrent() {
        assertTrue(isolation.getCurrent().isEmpty());
        isolation.addMonkey(monkey1);
        assertEquals(1, isolation.getCurrent().size());
        assertTrue(isolation.getCurrent().contains(monkey1)); // Check if the current list contains the added monkey
    }

    @Test
    void testToString() {
        assertEquals("empty area", isolation.toString());

        isolation.addMonkey(monkey1);
        String expectedContains = "Isolation contains:\n" + monkey1.toString();
        assertEquals(expectedContains, isolation.toString());
    }
}

