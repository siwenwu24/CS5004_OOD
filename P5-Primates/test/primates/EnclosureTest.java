package primates;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class EnclosureTest {
    private Enclosure enclosure;
    private Monkey monkey1;
    private Monkey monkey2;
    private Monkey monkey3;

    @BeforeEach
    void setUp() {
        enclosure = new Enclosure(Species.HOWLER);
        monkey1 = new Monkey();
        monkey2 = new Monkey();
        monkey3 = new Monkey();
        monkey1.setAttribute("Zoe", Species.HOWLER, "Female", 7.5, 18.5, 2, FavoriteFood.LEAVES);
        monkey3.setAttribute("Charlie", Species.DRILL, "Male", 10.5, 30.0, 8, FavoriteFood.EGGS);
    }

    @Test
    void testAddMonkey() {
        assertTrue(enclosure.isEmpty());
        enclosure.addMonkey(monkey1);
        assertFalse(enclosure.isEmpty());
        //a monkey cannot be added to an enclosure if it is not given attribute
        assertThrows(IllegalArgumentException.class, () -> enclosure.addMonkey(monkey2));
        //a monkey cannot be added to a enclosure of different species
        assertThrows(IllegalArgumentException.class, () -> enclosure.addMonkey(monkey3));
        //a monkey cannot be added to an enclosure if ir has not been labelled as healthy
        monkey1.receiveMedicalAttention();
        assertThrows(IllegalArgumentException.class, () -> enclosure.addMonkey(monkey1));
    }

    @Test
    void testGetCurrent() {
        assertTrue(enclosure.getCurrent().isEmpty());
        enclosure.addMonkey(monkey1);
        assertEquals(1, enclosure.getCurrent().size());
        assertTrue(enclosure.getCurrent().contains(monkey1));
    }


    @Test
    void testListMonkey() {
        monkey2.setAttribute("Charlie", Species.HOWLER, "Male", 10.5, 30.0, 8, FavoriteFood.EGGS);
        enclosure.addMonkey(monkey1);
        enclosure.addMonkey(monkey2);

        //Test for the list of a given enclosure is correct
        List<String> monkeyDetails = enclosure.listMonkey();
        assertEquals(2, monkeyDetails.size());
        assertEquals("Location: HOWLER, Name: Zoe, Sex: Female, Favorite Food: LEAVES", monkeyDetails.getFirst());
        assertEquals("Location: HOWLER, Name: Charlie, Sex: Male, Favorite Food: EGGS", monkeyDetails.get(1));
    }



    @Test
    void testToString() {
        String emptyEnclosure = "empty area";
        assertEquals(emptyEnclosure, enclosure.toString());

        enclosure.addMonkey(monkey1);
        String nonEmptyEnclosure = "HOWLER contains:\n" + monkey1.toString() + "\n";
        assertEquals(nonEmptyEnclosure, enclosure.toString());
    }


}
