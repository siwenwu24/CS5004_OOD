//Created and Implemented by SiwenWu

package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The Sanctuary class manages a sanctuary environment for primates, providing facilities for isolation
 * and communal living through specific housing units. It includes methods for admitting new primates,
 * transferring them between isolation and enclosures, and listing all primates under its care.
 */
public class Sanctuary {
    private final List<Isolation> isolationUnits;
    private final Map<String, Enclosure> enclosureUnits;

    /**
     * Constructs a new Sanctuary with a specified number of isolation units and one enclosure for each species.
     */
    public Sanctuary() {
        isolationUnits = new ArrayList<>();
        int isolationCapacity = 20;
        for (int i = 0; i < isolationCapacity; i++) {
            isolationUnits.add(new Isolation());
        }

        enclosureUnits = new HashMap<>();
        // Populate enclosures for each species
        for (Species species : Species.values()) {
            enclosureUnits.put(species.name(), new Enclosure(species));
        }
    }

    /**
     * Admits a new monkey into the sanctuary by placing it into isolation unit.
     * @param monkey the monkey to be admitted into the sanctuary.
     */
    public void admitMonkey(Primate monkey) {
        addToIsolationUnits(monkey);
    }

    /**
     * Add a monkey into isolation unit when it is available.
     * @param monkey the monkey to be admitted into the sanctuary.
     * @throws IllegalStateException if all isolation units are full.
     */
    public void addToIsolationUnits(Primate monkey){
        for (Isolation isolation : isolationUnits) {
            if (isolation.isEmpty()) {
                isolation.addMonkey(monkey);
                return;
            }
        }
        throw new IllegalStateException("All isolation units are full.");
    }

    /**
     * Transfers a primate from isolation to a species-specific enclosure after it has received medical attention.
     * @param monkey The primate to transfer.
     * @throws IllegalStateException If the primate hasn't received medical attention or isn't found in any isolation unit.
     */
    public void transferToEnclosure(Primate monkey) {
        if (!monkey.getIsHealthy()){
            throw new IllegalStateException("Cannot transfer " +monkey.getName()+ " to enclosure, because it is unhealthy.");
        }

        boolean found = false;

        while (!found) {
            for (Isolation isolation : isolationUnits) {
                if (!isolation.isEmpty() && isolation.getCurrent().contains(monkey)) {
                    isolation.removeMonkey(monkey); // Remove the monkey from the isolation unit
                    Enclosure enclosure = enclosureUnits.get(monkey.getSpecies().name());
                    enclosure.addMonkey(monkey);
                    System.out.println("transfer " + monkey.getName() +" to enclosure successfully");
                    found = true;
                }
            }
        }

        if (!found) {
            throw new IllegalStateException("Cannot move. Monkey is in isolation units.");
        }
    }

    /**
     * Transfers a primate from its enclosure back to isolation, typically for medical reasons.
     * @param monkey The primate to transfer.
     * @throws IllegalStateException If the primate is not found in its species-specific enclosure.
     */
    public void transferToIsolation(Primate monkey) {
        Enclosure enclosure = enclosureUnits.get(monkey.getSpecies().name());
        if (enclosure != null && enclosure.getCurrent().contains(monkey)) {
            enclosure.removeMonkey(monkey);
            addToIsolationUnits(monkey);
            System.out.println("transfer " + monkey.getName() +" to isolation successfully");
        } else {
            throw new IllegalStateException("Cannot move. Monkey is not in enclosure units.");
        }
    }


    /**
     * Returns a list of monkey names in the enclosure of a specific species.
     * @param species The species whose enclosure we want to check.
     * @return List of monkey names in the specified enclosure.
     */
    public ArrayList<String> reportMonkeysInEnclosure(Species species) {
        Enclosure enclosure = enclosureUnits.get(species.name());
        return enclosure.listMonkey();
    }


    /**
     * Reports the details of all monkeys currently housed in enclosures within the sanctuary.
     * Details include the name, species, sex, and favorite food of each monkey.
     * @return An ArrayList of strings containing the details of all monkeys in all enclosures.
     */
    public ArrayList<String> reportMonkeysInEnclosureUnits() {
        ArrayList<String> allMonkeysDetails = new ArrayList<>();
        for (Map.Entry<String, Enclosure> entry : enclosureUnits.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                List<String> enclosureMonkeys = entry.getValue().listMonkey();
                allMonkeysDetails.addAll(enclosureMonkeys);
            }
        }
        return allMonkeysDetails;
    }


    /**
     * Reports the details of all monkeys currently housed in isolation units within the sanctuary.
     * This includes their names, species, sex, and favorite food.
     * @return An ArrayList of strings with each monkey's details in isolation units.
     */
    public ArrayList<String> reportMonkeysInIsolationUnits() {
        ArrayList<String> allMonkeysDetails = new ArrayList<>();
        for (Isolation isolation : isolationUnits) {
            if (!isolation.isEmpty()) {
                List<String> isolationMonkeys = isolation.listMonkey();
                allMonkeysDetails.addAll(isolationMonkeys);
            }
        }
        return allMonkeysDetails;
    }


    /**
     * Lists all primates currently housed in the sanctuary, both in isolation units and enclosures,
     * sorted alphabetically by their names. This provides a comprehensive view of all primates in the facility.
     * @return A list of all primates in the sanctuary, sorted alphabetically by name.
     */
    public List<Primate> listAllMonkeysInOrder() {
        List<Primate> allMonkeys = new ArrayList<>();

        for (Isolation isolation : isolationUnits) {
            if (!isolation.isEmpty()) {
                allMonkeys.addAll(isolation.getCurrent());
            }
        }

        for (Enclosure enclosure : enclosureUnits.values()) {
            if (!enclosure.isEmpty()) {
                allMonkeys.addAll(enclosure.getCurrent());
            }
        }

        return allMonkeys.stream()
                .sorted((m1, m2) -> {
                    if (m1.getName() == null && m2.getName() == null) return 0;
                    if (m1.getName() == null) return 1;
                    if (m2.getName() == null) return -1;
                    return m1.getName().compareTo(m2.getName());
                })
                .collect(Collectors.toList());
    }


    /**
     * Generates a detailed list of all monkeys sorted alphabetically by their names.
     * This method is useful for generating reports or displaying all monkeys in the sanctuary.
     * @return An ArrayList of strings, each representing a monkey's detailed description.
     */
    public ArrayList<String> listAllMonkeyDetailsInOrder(){
        ArrayList<String> allMonkeyDetails = new ArrayList<>();
        for (Primate monkey: listAllMonkeysInOrder()){
            allMonkeyDetails.add(monkey.toString());
        }
        return allMonkeyDetails;
    }


    /**
     * Finds a monkey within the sanctuary based on the provided name, species, and age.
     * This method iterates through all the monkeys in the sanctuary and matches the specified criteria.
     * @param monkeyName The name of the monkey to find.
     * @param species The species of the monkey.
     * @return The found monkey if a match is found; otherwise, throws an IllegalArgumentException.
     * @throws IllegalArgumentException If no monkey matches the given criteria.
     */
    public Primate findMonkey(String monkeyName, Species species) {
        for (Primate monkey : listAllMonkeysInOrder()) {
            // Check all conditions: name, species, and age
            if (monkey.getName().equals(monkeyName) &&
                    monkey.getSpecies().equals(species)) {
                return monkey;
            }
        }
        throw new IllegalArgumentException("Monkey with name '" + monkeyName + "', and species '" + species + "' not found.");
    }

}


