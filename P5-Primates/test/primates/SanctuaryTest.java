package primates;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class SanctuaryTest {
    private Sanctuary sanctuary;
    private Monkey monkey1;
    private Monkey monkey2;
    private Monkey monkey3;
    private Monkey monkey4;


    @BeforeEach
    void setUp() {
        sanctuary = new Sanctuary();
        monkey1 = new Monkey();
        monkey2 = new Monkey();
        monkey3 = new Monkey();
        monkey4 = new Monkey();
    }


    @Test
    void testAdmitAndTransferToEnclosure() {
        sanctuary.admitMonkey(monkey1);
        monkey1.setAttribute("Nora", Species.HOWLER, "Female", 13.2, 37.5, 7, FavoriteFood.LEAVES);
        monkey1.receiveMedicalAttention(); // Simulate that monkey receives medical attention
        assertThrows(IllegalStateException.class, () -> sanctuary.transferToEnclosure(monkey1));

        monkey1.finishMedicalAttention(); // Simulate completion of medical attention, making monkey eligible for transfer
        // Test the transfer from isolation to enclosure
        assertDoesNotThrow(() -> sanctuary.transferToEnclosure(monkey1));
        //assertTrue(sanctuary.getEnclosureUnits().contains("Location: HOWLER, Name: Nora, Sex: Female, Favorite Food: LEAVES"));
    }


    //Test a monkey can be moved from isolation to an enclosure
    @Test
    void testTransferToIsolation() {
        // Admit and transfer monkey to enclosure first
        sanctuary.admitMonkey(monkey2);
        monkey2.setAttribute("Momo", Species.HOWLER, "Female", 6.2, 37.5, 10, FavoriteFood.LEAVES);
        sanctuary.transferToEnclosure(monkey2);

        // Now, transfer the monkey from enclosure back to isolation
        monkey2.receiveMedicalAttention();
        assertDoesNotThrow(() -> sanctuary.transferToIsolation(monkey2));
        // Check that monkey is no longer in the enclosure
       // assertFalse(sanctuary.getEnclosureUnits().contains("Name: Zoe, Sex: Female, Favorite Food: FRUITS"));
        // Check that monkey is back in isolation
        //assertTrue(sanctuary.listAllMonkeys().contains(monkey2));
        monkey2.finishMedicalAttention();
    }


    //test for the report of species that are currently being housed in the sanctuary is correct
    @Test
    void testReportMonkeysInSanctuary() {

        sanctuary.admitMonkey(monkey1);
        sanctuary.admitMonkey(monkey2);
        sanctuary.admitMonkey(monkey3);
        sanctuary.admitMonkey(monkey4);


        monkey1.setAttribute("Nora", Species.HOWLER, "Female", 13.2, 37.5, 7, FavoriteFood.LEAVES);
        monkey2.setAttribute("Zoe", Species.GUEREZA, "Female", 10.0, 28.0, 6, FavoriteFood.FRUITS);
        monkey3.setAttribute("Max", Species.DRILL, "Male", 12.0, 34.0, 5, FavoriteFood.NUTS);
        monkey4.setAttribute("Leo", Species.HOWLER, "Male", 8.0, 20.0, 5, FavoriteFood.NUTS);

        sanctuary.transferToEnclosure(monkey1);
        sanctuary.transferToEnclosure(monkey2);
        sanctuary.transferToEnclosure(monkey4);

        Set<String> actualReport1 = new HashSet<>(sanctuary.reportMonkeysInSanctuary());
        Set<String> actualReport2 = new HashSet<>(sanctuary.reportMonkeysInEnclosureUnits());
        Set<String> actualReport3 = new HashSet<>(sanctuary.reportMonkeysInIsolationUnits());

        Set<String> expectedReport1 = new HashSet<>(Arrays.asList(
                "Location: Isolation, Name: Max, Sex: Male, Favorite Food: NUTS",
                "Location: GUEREZA, Name: Zoe, Sex: Female, Favorite Food: FRUITS",
                "Location: HOWLER, Name: Nora, Sex: Female, Favorite Food: LEAVES",
                "Location: HOWLER, Name: Leo, Sex: Male, Favorite Food: NUTS"
        ));

        Set<String> expectedReport2 = new HashSet<>(Arrays.asList(
                "Location: GUEREZA, Name: Zoe, Sex: Female, Favorite Food: FRUITS",
                "Location: HOWLER, Name: Nora, Sex: Female, Favorite Food: LEAVES",
                "Location: HOWLER, Name: Leo, Sex: Male, Favorite Food: NUTS"
        ));

        Set<String> expectedReport3 = new HashSet<>(List.of(
                "Location: Isolation, Name: Max, Sex: Male, Favorite Food: NUTS"
        ));

        assertEquals(expectedReport1, actualReport1);
        assertEquals(expectedReport2, actualReport2);
        assertEquals(expectedReport3, actualReport3);

    }



    //test for the list of all monkeys housed in the Sanctuary is ordered by name
    @Test
    void testListAllMonkeysInOrder() {
        sanctuary.admitMonkey(monkey1);
        sanctuary.admitMonkey(monkey2);
        sanctuary.admitMonkey(monkey3);
        sanctuary.admitMonkey(monkey4);

        // Set attributes and simulate the transfer to enclosure for other monkeys
        monkey1.setAttribute("Nora", Species.HOWLER, "Female", 13.2, 37.5, 7, FavoriteFood.LEAVES);
        monkey2.setAttribute("Zoe", Species.GUEREZA, "Female", 10.0, 28.0, 6, FavoriteFood.FRUITS);
        monkey3.setAttribute("Max", Species.DRILL, "Male", 12.0, 34.0, 5, FavoriteFood.NUTS);

        sanctuary.transferToEnclosure(monkey1);
        sanctuary.transferToEnclosure(monkey2);

        List<Primate> allMonkeys = sanctuary.listAllMonkeysInOrder();
        assertEquals(4, allMonkeys.size()); // Ensure three monkeys are listed after setting attributes and transferring

        assertEquals("Max", allMonkeys.get(0).getName());
        assertEquals("Nora", allMonkeys.get(1).getName());
        assertEquals("Zoe", allMonkeys.get(2).getName());
        assertNull(allMonkeys.get(3).getName());
    }



}


