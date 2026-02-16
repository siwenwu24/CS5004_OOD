package model;

/**
 * The Primate interface defines the necessary attributes and behaviors
 * that all primate classes must implement. This interface ensures that
 * all types of primates in a zoo or sanctuary setting can be managed
 * consistently and support a standardized set of features for handling
 * primate data.
 */
public interface Primate {

    /**
     * Sets the name of the primate.
     * @param name the name to set, cannot be null or empty.
     */
    void setName(String name);

    /**
     * Sets the species of the primate.
     * @param species the species to set, cannot be null.
     */
    void setSpecies(Species species);

    /**
     * Sets the sex of the primate.
     * @param sex the sex to set, typically "male" or "female".
     */
    void setSex(Sex sex);

    /**
     * Sets the body size of the primate in kilograms.
     * @param size the size to set, must be a positive number.
     */
    void setSize(double size);

    /**
     * Sets the weight of the primate in kilograms.
     * @param weight the weight to set, must be a positive number.
     */
    void setWeight(double weight);

    /**
     * Sets the age of the primate in years.
     * @param age the age to set, must be a non-negative integer.
     */
    void setAge(int age);

    /**
     * Sets the favorite food of the primate.
     * @param favoriteFood the favorite food to set, cannot be null.
     */
    void setFavoriteFood(FavoriteFood favoriteFood);

    /**
     * Sets the health status of the primate.
     * @param status the health status to set, true if healthy, false otherwise.
     */
    void setIsHealthy(boolean status);

    /**
     * Gets the name of the primate.
     * @return the name of the primate.
     */
    String getName();

    /**
     * Gets the species of the primate.
     * @return the species of the primate.
     */
    Species getSpecies();

    /**
     * Gets the sex of the primate.
     * @return the sex of the primate.
     */
    Sex getSex();

    /**
     * Gets the size of the primate in kilograms.
     * @return the size of the primate.
     */
    double getSize();

    /**
     * Gets the weight of the primate in kilograms.
     * @return the weight of the primate.
     */
    double getWeight();

    /**
     * Gets the age of the primate in years.
     * @return the age of the primate.
     */
    int getAge();

    /**
     * Gets the favorite food of the primate.
     * @return the favorite food of the primate.
     */
    FavoriteFood getFavoriteFood();

    /**
     * Gets the health status of the primate.
     * @return true if the primate is healthy, false otherwise.
     */
    boolean getIsHealthy();
}


