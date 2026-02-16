//Created and Implemented by SiwenWu

package model;

/**
 * The Monkey class implements the Primate interface, representing a specific primate with
 * various attributes such as name, species, sex, size, weight, age, favorite food, and medical attention status.
 * This class provides methods to set and retrieve these attributes.
 */
public class Monkey implements Primate {
    private String name;
    private Species species;
    private Sex sex;
    private double size;
    private double weight;
    private int age;
    private FavoriteFood favoriteFood;
    private boolean isHealthy;

    /**
     * Constructs a new Monkey with default values.
     *
     * @param name the name of the monkey
     * @param species the species of the monkey, represented as an enum
     * @param sex the sex of the monkey
     * @param size the size of the monkey in kilograms
     * @param weight the weight of the monkey in kilograms
     * @param age the age of the monkey in years
     * @param favoriteFood the favorite food of the monkey, represented as an enum
     */
    public Monkey(String name, Species species, Sex sex, double size, double weight, int age, FavoriteFood favoriteFood, boolean isHealthy) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        if (species == null) {
            throw new IllegalArgumentException("Species cannot be null.");
        }
        if (sex == null) {
            throw new IllegalArgumentException("Sex cannot be null.");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Size must be greater than 0.");
        }
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        if (favoriteFood == null) {
            throw new IllegalArgumentException("Favorite food cannot be null.");
        }
        this.name = name;
        this.species = species;
        this.sex = sex;
        this.size = size;
        this.weight = weight;
        this.age = age;
        this.favoriteFood = favoriteFood;
        this.isHealthy = isHealthy;
    }

    @Override
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid name.");
        }
        this.name = name;
    }

    @Override
    public void setSpecies(Species species) {
        if (species == null) {
            throw new IllegalArgumentException("Invalid species.");
        }
        this.species = species;
    }

    @Override
    public void setSex(Sex sex) {
        if (sex == null) {
            throw new IllegalArgumentException("Invalid sex.");
        }
        this.sex = sex;
    }

    @Override
    public void setSize(double size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Invalid size.");
        }
        this.size = size;
    }

    @Override
    public void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Invalid weight.");
        }
        this.weight = weight;
    }

    @Override
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Invalid age.");
        }
        this.age = age;
    }

    @Override
    public void setFavoriteFood(FavoriteFood favoriteFood) {
        if (favoriteFood == null) {
            throw new IllegalArgumentException("Invalid favorite food.");
        }
        this.favoriteFood = favoriteFood;
    }

    @Override
    public void setIsHealthy(boolean status) {
        this.isHealthy = status;
    }


    @Override
    public String getName() {
        return name;
    }

    @Override
    public Species getSpecies() { return species; }

    @Override
    public Sex getSex() {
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
    public boolean getIsHealthy() {
        return isHealthy;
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
                "\nIsHealthy: " + getIsHealthy() +
                "\n";

    }

}

