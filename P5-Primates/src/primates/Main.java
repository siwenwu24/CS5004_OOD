//Created and Implemented by SiwenWu

package primates;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Instantiate a new Sanctuary
        Sanctuary sanctuary = new Sanctuary();

        // Create and admit an array of primates to the sanctuary's isolation units
        Primate[] monkeys = new Primate[12];
        for (int i = 0; i < monkeys.length; i++) {
            monkeys[i] = new Monkey();
            sanctuary.admitMonkey(monkeys[i]);
        }

        // Set attributes for the first five monkeys and simulate receiving medical attention
        monkeys[0].setAttribute("George", Species.DRILL, "Male", 12.5, 35.0, 5, FavoriteFood.FRUITS);
        monkeys[1].setAttribute("Amelia", Species.GUEREZA, "Female", 10.0, 28.5, 6, FavoriteFood.NUTS);
        monkeys[2].setAttribute("Max", Species.HOWLER, "Male", 11.2, 32.0, 7, FavoriteFood.LEAVES);
        monkeys[3].setAttribute("Sophia", Species.MANGABEY, "Female", 9.8, 29.0, 4, FavoriteFood.SEEDS);
        monkeys[4].setAttribute("Charlie", Species.SAKI, "Male", 10.5, 30.0, 8, FavoriteFood.EGGS);
        monkeys[4].receiveMedicalAttention();

        // Assess each monkey's health and transfer healthy ones to their species-specific enclosures
        for (int i = 0; i < 5; i++) { // Assuming only the first five monkeys are evaluated for this example
            if (monkeys[i].canBeTransferredToEnclosure()) { // Assume isHealthy() is a method that checks health conditions
                sanctuary.transferToEnclosure(monkeys[i]);
            }
        }

        monkeys[4].finishMedicalAttention();

        monkeys[6].setAttribute("Lily", Species.SQUIRREL, "Female", 8.7, 22.0, 3, FavoriteFood.INSECTS);
        monkeys[7].setAttribute("Oscar", Species.SPIDER, "Male", 14.3, 40.0, 9, FavoriteFood.TREESAP);
        monkeys[8].setAttribute("Zoe", Species.TAMARIN, "Female", 7.5, 18.5, 2, FavoriteFood.EGGS);
        monkeys[9].setAttribute("Felix", Species.GUEREZA, "Male", 12.0, 33.0, 6, FavoriteFood.FRUITS);
        monkeys[10].setAttribute("Nora", Species.HOWLER, "Female", 13.2, 37.5, 7, FavoriteFood.LEAVES);

        // simulate receiving medical attention
        monkeys[2].receiveMedicalAttention();

        // transfers to isolation from enclosures
        sanctuary.transferToIsolation(monkeys[2]);

        // More transfers to enclosures
        for (int i = 4; i < 11; i++){
            try {
                sanctuary.transferToEnclosure(monkeys[i]);
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }

        // simulate finishing medical attention
        monkeys[2].finishMedicalAttention();
        // transfers back to enclosures
        sanctuary.transferToEnclosure(monkeys[2]);
        monkeys[10].receiveMedicalAttention();
        sanctuary.transferToIsolation(monkeys[10]);


        // Print a report of all monkeys in the sanctuary using the reportAllMonkeysInSanctuary method
        System.out.println("All monkeys in the sanctuary:");
        List<String> report = sanctuary.reportMonkeysInSanctuary();
        for (String monkey : report) {
            System.out.println(monkey);
        }


        // Print a list of all monkeys sorted by name
        System.out.println("All monkeys in the sanctuary sorted by name:");
        List<Primate> allMonkeys = sanctuary.listAllMonkeysInOrder();
        for (Primate monkey : allMonkeys) {
            System.out.println(monkey + "\n");
        }
    }
}



