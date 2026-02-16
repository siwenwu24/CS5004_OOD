//Created and Implemented by SiwenWu

package primates;

/**
 * The Monkey class implements the Primate interface, representing a specific primate with
 * various attributes such as name, species, sex, size, weight, age, favorite food, and medical attention status.
 * This class provides methods to set and retrieve these attributes.
 */
public class Monkey implements Primate {
    private String name;
    private Species species;
    private String sex;
    private double size;
    private double weight;
    private int age;
    private FavoriteFood favoriteFood;
    private boolean inMedicalAttention;

    /**
     * Constructs a new Monkey with default values. All numeric values are set to zero or appropriate
     * defaults, and boolean values are set to false, reflecting that no attributes have been set yet.
     */
    public Monkey() {
        this.name = null;
        this.species = null;
        this.sex = null;
        this.size = 0.0;
        this.weight = 0.0;
        this.age = 0;
        this.favoriteFood = null;
        this.inMedicalAttention = false;
    }

    /**
     * Sets the attributes of this Monkey. Additionally, sets the receivedMedicalAttention flag to true,
     * indicating that the monkey has received initial medical evaluation or care.
     *
     * @param name the name of the monkey
     * @param species the species of the monkey, represented as an enum
     * @param sex the sex of the monkey
     * @param size the size of the monkey in kilograms
     * @param weight the weight of the monkey in kilograms
     * @param age the age of the monkey in years
     * @param favoriteFood the favorite food of the monkey, represented as an enum
     */
    @Override
    public void setAttribute(String name, Species species, String sex, double size, double weight, int age, FavoriteFood favoriteFood) {
        if (name == null || name.trim().isEmpty() || species == null ||
                !"male".equalsIgnoreCase(sex) && !"female".equalsIgnoreCase(sex) ||
                size <= 0 || weight <= 0 || age < 0 || favoriteFood == null) {
            throw new IllegalArgumentException("Invalid arguments.");
        }
        this.name = name;
        this.species = species;
        this.sex = sex;
        this.size = size;
        this.weight = weight;
        this.age = age;
        this.favoriteFood = favoriteFood;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Species getSpecies() { return species; }

    @Override
    public String getSex() {
        return sex;
    }

    @Override
    public double getSize() {
        return size;
    }

    @Override
    public double getWeight() {
        return weight;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public FavoriteFood getFavoriteFood() {
        return favoriteFood;
    }

    @Override
    public boolean getMedicalAttentionStatus() {
        return inMedicalAttention;
    }


    /**
     * Initiates medical attention for this monkey, setting the 'inMedicalAttention' flag to true.
     */
    @Override
    public void receiveMedicalAttention() {
        this.inMedicalAttention = true;
    }


    /**
     * Completes medical attention for this monkey, setting the 'inMedicalAttention' flag to false.
     */
    @Override
    public void finishMedicalAttention() {
        this.inMedicalAttention = false;
    }

    /**
     * Checks if this monkey is eligible to be transferred to an enclosure. A monkey is eligible if all
     * its attributes are properly set and it is not currently in medical attention.
     *
     * @return true if the monkey can be transferred to an enclosure, false otherwise.
     */
    @Override
    public boolean canBeTransferredToEnclosure() {
        return name != null && species != null && sex != null && size != 0.0 && weight != 0.0 && age != 0
                && favoriteFood != null && !inMedicalAttention;
    }

    /**
     * Provides a string representation of the Monkey's attributes. If medical attention has not been received,
     * all attributes are represented as 'unknown'. Otherwise, the actual values of the attributes are returned.
     *
     * @return a string detailing the monkey's attributes, conditioned on whether it has received medical attention.
     */
    @Override
    public String toString(){
        return "Name: " + getName() +
                "\nSpecies: " + getSpecies() +
                "\nSex: " + getSex() +
                "\nSize: " + getSize() +
                "\nWeight: " + getWeight() +
                "\nAge: " + getAge() +
                "\nFavoriteFood: " + getFavoriteFood() +
                "\nReceived Medical Attention: " + (getMedicalAttentionStatus() ? "Yes" : "No");
    }

}

