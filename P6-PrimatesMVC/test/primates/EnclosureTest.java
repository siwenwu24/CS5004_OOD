package primates;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EnclosureTest {
    private Enclosure enclosure;
    private Monkey monkey1;
    private Monkey monkey2;
    private Monkey monkey3;

    @BeforeEach
    void setUp() {
        enclosure = new Enclosure(Species.HOWLER);
        monkey1 = new Monkey("Zoe", Species.HOWLER, Sex.FEMALE, 7.5, 18.5, 2, FavoriteFood.LEAVES,true);
        monkey2 = new Monkey("Charlie", Species.HOWLER, Sex.MALE, 10.5, 30.0, 8, FavoriteFood.EGGS,true);
        monkey3 = new Monkey("Charlie", Species.DRILL, Sex.MALE, 10.5, 30.0, 8, FavoriteFood.EGGS,true);
    }

    @Test
    void testAddMonkey() {
        assertTrue(enclosure.isEmpty());
        enclosure.addMonkey(monkey1);
        assertFalse(enclosure.isEmpty());
        //a monkey cannot be added to a enclosure of different species
        assertThrows(IllegalArgumentException.class, () -> enclosure.addMonkey(monkey3));
        //a monkey cannot be added to an enclosure if ir has not been labelled as healthy
        monkey1.setIsHealthy(false);
        assertThrows(IllegalArgumentException.class, () -> enclosure.addMonkey(monkey1));
    }

    @Test
    void testGetCurrent() {
        assertTrue(enclosure.getCurrent().isEmpty());
        enclosure.addMonkey(monkey1);
        enclosure.addMonkey(monkey2);
        assertEquals(2, enclosure.getCurrent().size());
        assertTrue(enclosure.getCurrent().contains(monkey1));
        assertTrue(enclosure.getCurrent().contains(monkey2));
    }


    @Test
    void testListMonkey() {
        enclosure.addMonkey(monkey1);
        enclosure.addMonkey(monkey2);

        //Test for the list of a given enclosure is correct
        List<String> monkeyDetails = enclosure.listMonkey();
        assertEquals(2, monkeyDetails.size());
        assertEquals("Location: HOWLER, Name: Zoe, Sex: FEMALE, Favorite Food: LEAVES", monkeyDetails.getFirst());
        assertEquals("Location: HOWLER, Name: Charlie, Sex: MALE, Favorite Food: EGGS", monkeyDetails.get(1));
    }



    @Test
    void testToString() {
        String emptyEnclosure = "empty area";
        assertEquals(emptyEnclosure, enclosure.toString());

        enclosure.addMonkey(monkey1);
        String nonEmptyEnclosure = "HOWLER contains:\n" + monkey1.toString();
        assertEquals(nonEmptyEnclosure, enclosure.toString());
    }


}
