package primates;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static model.Species.*;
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
        monkey1 = new Monkey("Nora", HOWLER, Sex.FEMALE, 13.2, 37.5, 7, FavoriteFood.LEAVES,true);
        monkey2 = new Monkey("Zoe", HOWLER, Sex.FEMALE, 6.2, 37.5, 10, FavoriteFood.LEAVES,true);
        monkey3 = new Monkey("Max", Species.DRILL, Sex.MALE, 12.0, 34.0, 5, FavoriteFood.NUTS,true);
        monkey4 = new Monkey("Leo", HOWLER, Sex.MALE, 8.0, 20.0, 5, FavoriteFood.NUTS,true);
    }


    @Test
    void testAdmitAndTransferToEnclosure() {
        sanctuary.admitMonkey(monkey1);
        monkey1.setIsHealthy(false); // Simulate that monkey receives medical attention
        assertThrows(IllegalStateException.class, () -> sanctuary.transferToEnclosure(monkey1));

        monkey1.setIsHealthy(true); // Simulate completion of medical attention, making monkey eligible for transfer
        // Test the transfer from isolation to enclosure
        assertDoesNotThrow(() -> sanctuary.transferToEnclosure(monkey1));
    }


    @Test
    void testTransferToIsolation() {
        // Admit and transfer monkey to enclosure first
        sanctuary.admitMonkey(monkey2);
        sanctuary.transferToEnclosure(monkey2);

        // Now, transfer the monkey from enclosure back to isolation
        monkey2.setIsHealthy(false);
        assertDoesNotThrow(() -> sanctuary.transferToIsolation(monkey2));
    }


    //test for the report of species that are currently being housed in the sanctuary is correct
    @Test
    void testReportMonkeysInSanctuary() {

        sanctuary.admitMonkey(monkey1);
        sanctuary.admitMonkey(monkey2);
        sanctuary.admitMonkey(monkey3);
        sanctuary.admitMonkey(monkey4);

        sanctuary.transferToEnclosure(monkey1);
        sanctuary.transferToEnclosure(monkey2);
        sanctuary.transferToEnclosure(monkey4);

        Set<String> actualReport1 = new HashSet<>(sanctuary.reportMonkeysInEnclosure(Species.HOWLER));
        Set<String> actualReport2 = new HashSet<>(sanctuary.reportMonkeysInEnclosureUnits());
        Set<String> actualReport3 = new HashSet<>(sanctuary.reportMonkeysInIsolationUnits());

        Set<String> expectedReport1 = new HashSet<>(Arrays.asList(
                "Location: HOWLER, Name: Zoe, Sex: FEMALE, Favorite Food: LEAVES",
                "Location: HOWLER, Name: Nora, Sex: FEMALE, Favorite Food: LEAVES",
                "Location: HOWLER, Name: Leo, Sex: MALE, Favorite Food: NUTS"
        ));


        Set<String> expectedReport2 = new HashSet<>(Arrays.asList(
                "Location: HOWLER, Name: Zoe, Sex: FEMALE, Favorite Food: LEAVES",
                "Location: HOWLER, Name: Nora, Sex: FEMALE, Favorite Food: LEAVES",
                "Location: HOWLER, Name: Leo, Sex: MALE, Favorite Food: NUTS"
        ));

        Set<String> expectedReport3 = new HashSet<>(List.of(
                "Location: Isolation, Name: Max, Sex: MALE, Favorite Food: NUTS"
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

        sanctuary.transferToEnclosure(monkey1);
        sanctuary.transferToEnclosure(monkey2);

        List<Primate> allMonkeys = sanctuary.listAllMonkeysInOrder();
        assertEquals(4, allMonkeys.size());

        assertEquals("Leo", allMonkeys.get(0).getName());
        assertEquals("Max", allMonkeys.get(1).getName());
        assertEquals("Nora", allMonkeys.get(2).getName());
        assertEquals("Zoe", allMonkeys.get(3).getName());
    }

}


