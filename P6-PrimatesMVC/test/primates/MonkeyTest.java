package primates;

import model.FavoriteFood;
import model.Monkey;
import model.Sex;
import model.Species;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MonkeyTest {
    private Monkey monkey1;
    private Monkey monkey2;

    @BeforeEach
    void setUp() {
        // Assuming the constructor for Monkey includes an isHealthy parameter.
        monkey1 = new Monkey("George", Species.DRILL, Sex.MALE, 12.5, 35.0, 5, FavoriteFood.FRUITS, true);
    }

    // Test for creating an invalid monkey
    @Test
    void testSetAttributeInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            monkey2 = new Monkey(null, null, null, -1, -1, -1, null, false);
        });
    }

    // Testing the getters to ensure they return the correct values
    @Test
    void testGetters() {
        assertEquals("George", monkey1.getName());
        assertEquals(Species.DRILL, monkey1.getSpecies());
        assertEquals(Sex.MALE, monkey1.getSex());
        assertEquals(12.5, monkey1.getSize());
        assertEquals(35.0, monkey1.getWeight());
        assertEquals(5, monkey1.getAge());
        assertEquals(FavoriteFood.FRUITS, monkey1.getFavoriteFood());
        assertTrue(monkey1.getIsHealthy());
    }

    // Testing the string representation for correct format and data
    @Test
    void testToString() {
        String expected = "Name: George\n" +
                "Species: DRILL\n" +
                "Sex: MALE\n" +
                "Size: 12.5\n" +
                "Weight: 35.0\n" +
                "Age: 5\n" +
                "FavoriteFood: FRUITS\n" +
                "IsHealthy: true\n";
        assertEquals(expected, monkey1.toString());
    }

    // Additional tests could include testing the setters and behavior changes, such as changing the health status
    @Test
    void testSetters() {
        // Assume monkey2 is initialized properly
        monkey2 = new Monkey("Anna", Species.MANGABEY, Sex.MALE, 10.0, 29.0, 7, FavoriteFood.NUTS, false);
        monkey2.setName("Ana");
        monkey2.setSpecies(Species.MANGABEY);
        monkey2.setSex(Sex.FEMALE);
        monkey2.setSize(11.0);
        monkey2.setWeight(30.0);
        monkey2.setAge(8);
        monkey2.setFavoriteFood(FavoriteFood.SEEDS);
        monkey2.setIsHealthy(true);

        assertEquals("Ana", monkey2.getName());
        assertEquals(Species.MANGABEY, monkey2.getSpecies());
        assertEquals(Sex.FEMALE, monkey2.getSex());
        assertEquals(11.0, monkey2.getSize());
        assertEquals(30.0, monkey2.getWeight());
        assertEquals(8, monkey2.getAge());
        assertEquals(FavoriteFood.SEEDS, monkey2.getFavoriteFood());
        assertTrue(monkey2.getIsHealthy());
    }
}

