//Created and Implemented by SiwenWu

package primates;

/**
 * The Primate interface defines the essential attributes and functionalities for a primate object.
 * It is used to set and retrieve various characteristics such as name, species, sex, size, weight,
 * age, favorite food, and medical attention status.
 */
public interface Primate {

    /**
     * Sets the attributes for a primate.
     *
     * @param name the name of the primate.
     * @param species the species of the primate, defined by the Species enum.
     * @param sex the sex of the primate.
     * @param size the size of the primate in kilograms.
     * @param weight the weight of the primate in kilograms.
     * @param age the age of the primate in years.
     * @param favoriteFood the preferred food of the primate, defined by the FavoriteFood enum.
     */
    void setAttribute(String name, Species species, String sex, double size, double weight, int age, FavoriteFood favoriteFood);

    /**
     * Returns the name of the primate.
     * @return the name of the primate.
     */
    String getName();

    /**
     * Returns the species of the primate.
     * @return the species as a value of the Species enum.
     */
    Species getSpecies();

    /**
     * Returns the sex of the primate.
     * @return the sex of the primate.
     */
    String getSex();

    /**
     * Returns the size of the primate in kilograms.
     * @return the size of the primate.
     */
    double getSize();

    /**
     * Returns the weight of the primate in kilograms.
     * @return the weight of the primate.
     */
    double getWeight();

    /**
     * Returns the age of the primate in years.
     * @return the age of the primate.
     */
    int getAge();

    /**
     * Returns the favorite food of the primate.
     * @return the favorite food as a value of the FavoriteFood enum.
     */
    FavoriteFood getFavoriteFood();

    /**
     * Checks if the primate is in medical attention.
     * @return true if the primate is in medical attention, otherwise false.
     */
    boolean getMedicalAttentionStatus();

    /**
     * Marks the primate as receiving medical attention.
     */
    void receiveMedicalAttention();

    /**
     * Marks the completion of medical attention for the primate.
     */
    void finishMedicalAttention();

    /**
     * Determines if the primate can be transferred to an enclosure.
     * This method checks if all necessary attributes are set and the primate is no longer in medical attention,
     * @return true if the primate can be transferred to an enclosure, false otherwise.
     */
    boolean canBeTransferredToEnclosure();

}
