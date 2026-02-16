//Created and Implemented by SiwenWu

package primates;

import java.util.List;

/**
 * The Housing interface defines the common functionalities for any primate housing unit,
 * such as isolation units or enclosures. It is intended to manage primates within these units,
 * providing methods to check if the unit is empty, add primates to the unit, remove primates,
 * list the primates currently housed, and provide a string representation of the housing content.
 */
public interface Housing {

    /**
     * Checks if the housing unit is currently empty.
     * @return true if there are no primates in the unit, false otherwise.
     */
    boolean isEmpty();


    /**
     * Adds a primate to the housing unit.
     * @param monkey the primate to be added to the housing unit. It must not be null.
     * @throws IllegalArgumentException if the primate cannot be added due to specific conditions.
     */
    void addMonkey(Primate monkey);

    /**
     * Retrieves a list of all primates currently housed in the unit.
     * @return a list of primates currently in the housing unit. If no primates are present, returns an empty list.
     */
    List<Primate> getCurrent();

    /**
     * Removes a primate from the housing unit.
     * @param monkey the primate to be removed from the housing unit.
     * @throws IllegalArgumentException if the primate is not found in the housing.
     */
    void removeMonkey(Primate monkey);

    /**
     * Provides a list of details for each primate currently housed.
     * @return a list of strings where each string contains the details of a primate.
     */
    List<String> listMonkey();


    /**
     * Determines if a primate can be added to the housing unit.
     * Specific conditions for adding a primate must be implemented by subclasses.
     * @param monkey the primate to be considered for addition.
     * @return true if the monkey can be added, otherwise false.
     */
    boolean canAddMonkey(Primate monkey);

    /**
     * Provides the specific location description of the housing unit.
     * Must be implemented by subclasses to return the location description.
     * @return a string representing the location of the housing unit.
     */
    String getLocation();


}


