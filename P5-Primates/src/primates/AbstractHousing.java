//Created and Implemented by SiwenWu

package primates;

import java.util.ArrayList;
import java.util.List;

/**
 * The {@code AbstractHousing} class provides a template for housing units within a primate sanctuary.
 * It includes common functionalities shared by different types of housing like isolation units and enclosures.
 * This abstract class requires specific implementations to define how primates are added based on specific conditions
 * and to provide the exact location description of the housing unit.
 */
public abstract class AbstractHousing implements Housing {
    protected List<Primate> currentMonkeys;

    /**
     * Constructs an {@code AbstractHousing} with an empty list of primates.
     */
    public AbstractHousing() {
        this.currentMonkeys = new ArrayList<>();
    }

    /**
     * Determines if the housing is currently empty.
     *
     * @return true if there are no primates in the housing, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return currentMonkeys.isEmpty();
    }

    /**
     * Retrieves a defensive copy of the list of all primates currently housed in this unit.
     *
     * @return a list of primates currently housed; returns an empty list if no primates are present.
     */
    @Override
    public List<Primate> getCurrent() {
        return new ArrayList<>(currentMonkeys);
    }

    /**
     * Adds a primate to the housing unit, checking if the addition meets specific conditions.
     *
     * @param monkey the primate to be added.
     * @throws IllegalArgumentException if the primate cannot be added due to not meeting the necessary conditions.
     */
    @Override
    public void addMonkey(Primate monkey) {
        if (!canAddMonkey(monkey)) {
            throw new IllegalArgumentException("Cannot add monkey: conditions not met.");
        }
        currentMonkeys.add(monkey);
    }

    /**
     * Removes a specified primate from the housing unit.
     *
     * @param monkey the primate to be removed.
     * @throws IllegalArgumentException if the primate is not found in the housing.
     */
    @Override
    public void removeMonkey(Primate monkey) {
        if (!currentMonkeys.contains(monkey)) {
            throw new IllegalArgumentException("The primate is not in the housing.");
        }
        currentMonkeys.remove(monkey);
    }

    /**
     * Generates a list of string representations for each primate in the housing,
     * detailing the primate's location, name, sex, and favorite food.
     *
     * @return a list of strings where each string contains detailed information about a primate.
     */
    @Override
    public List<String> listMonkey() {
        List<String> monkeyDetails = new ArrayList<>();
        for (Primate monkey : currentMonkeys) {
            String details = "Location: " + getLocation() +
                    ", Name: " + monkey.getName() +
                    ", Sex: " + monkey.getSex() +
                    ", Favorite Food: " + monkey.getFavoriteFood();
            monkeyDetails.add(details);
        }
        return monkeyDetails;
    }

    /**
     * Provides a string representation of the contents of the housing unit,
     * listing all primates housed or indicating that the unit is empty.
     *
     * @return a string detailing the contents or indicating that the unit is empty.
     */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "empty area";
        }
        StringBuilder builder = new StringBuilder(getLocation() + " contains:\n");
        for (Primate monkey : currentMonkeys) {
            builder.append(monkey.toString()).append("\n");
        }
        return builder.toString();
    }

}



