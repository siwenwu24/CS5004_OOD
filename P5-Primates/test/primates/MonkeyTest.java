package primates;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class MonkeyTest {
    private Monkey monkey1;
    private Monkey monkey2;

    @BeforeEach
    void setUp() {
        monkey1 = new Monkey();
        monkey2 = new Monkey();
        // Set correct attributes for monkey1; monkey2 remains uninitialized for default value tests.
        monkey1.setAttribute("George", Species.DRILL, "Male", 12.5, 35.0, 5, FavoriteFood.FRUITS);
        monkey1.receiveMedicalAttention();  // To test the state post-medical attention.
    }


    //Test for creating an invalid monkey
    @Test
    void testSetAttributeInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            monkey2.setAttribute(null, null, null, -1, -1, -1, null);
        }, "Setting invalid attributes should throw IllegalArgumentException.");
    }

    @Test
    void testGetters() {
        assertEquals("George", monkey1.getName());
        assertEquals(Species.DRILL, monkey1.getSpecies());
        assertEquals("Male", monkey1.getSex());
        assertEquals(12.5, monkey1.getSize());
        assertEquals(35.0, monkey1.getWeight());
        assertEquals(5, monkey1.getAge());
        assertEquals(FavoriteFood.FRUITS, monkey1.getFavoriteFood());
        assertTrue(monkey1.getMedicalAttentionStatus());

        // Testing default values for monkey2.
        assertNull(monkey2.getName());
        assertNull(monkey2.getSpecies());
        assertNull(monkey2.getSex());
        assertEquals(0.0, monkey2.getSize());
        assertEquals(0.0, monkey2.getWeight());
        assertEquals(0, monkey2.getAge());
        assertNull(monkey2.getFavoriteFood());
        assertFalse(monkey2.getMedicalAttentionStatus());
    }



    @Test
    void testMedicalAttentionMethods() {
        assertFalse(monkey2.getMedicalAttentionStatus());
        monkey2.receiveMedicalAttention();
        assertTrue(monkey2.getMedicalAttentionStatus());
        monkey2.finishMedicalAttention();
        assertFalse(monkey2.getMedicalAttentionStatus());
    }

    @Test
    void testCanBeTransferredToEnclosure() {
        // Monkey1 has received medical attention and set attributes, but medical attention needs to be finished
        monkey1.finishMedicalAttention(); // Finish the medical attention to make it eligible for transfer
        assertTrue(monkey1.canBeTransferredToEnclosure());

        // Monkey2 has not received medical attention nor have attributes been set
        assertFalse(monkey2.canBeTransferredToEnclosure());
    }

    @Test
    void testToString() {
        // After receiving medical attention and having attributes set
        monkey1.finishMedicalAttention();  // Ensure medical attention status is consistent with canBeTransferredToEnclosure
        String expected = "Name: George\n" +
                "Species: DRILL\n" +
                "Sex: Male\n" +
                "Size: 12.5\n" +
                "Weight: 35.0\n" +
                "Age: 5\n" +
                "FavoriteFood: FRUITS\n" +
                "Received Medical Attention: No"; // Assuming medical attention has been finished
        assertEquals(expected, monkey1.toString());

        // Monkey2 has not had any attributes set
        String expected2 = "Name: null\n" +
                "Species: null\n" +
                "Sex: null\n" +
                "Size: 0.0\n" +
                "Weight: 0.0\n" +
                "Age: 0\n" +
                "FavoriteFood: null\n" +
                "Received Medical Attention: No"; // Assuming no medical attention was received
        assertEquals(expected2, monkey2.toString());
    }
}
