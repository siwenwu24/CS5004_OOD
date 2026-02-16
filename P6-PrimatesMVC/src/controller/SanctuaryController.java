//Created and Implemented by SiwenWu

package controller;

import model.*;
import view.*;

/**
 * Controls the operations between the model and the view in the Sanctuary management system.
 * It handles user interactions, updates the model based on those interactions, and updates the view to reflect changes in the model.
 */
public class SanctuaryController {
    private final Sanctuary sanctuary;
    private final SanctuaryView view;

    /**
     * Constructs a SanctuaryController with a specific Sanctuary and SanctuaryView.
     *
     * @param sanctuary the Sanctuary model this controller will manage.
     * @param view      the SanctuaryView this controller will update.
     */
    public SanctuaryController(Sanctuary sanctuary, SanctuaryView view) {
        this.view = view;
        this.sanctuary = sanctuary;
    }


    /**
     * Creates a new monkey and admits it to the sanctuary.
     *
     * @param name          the name of the monkey.
     * @param species       the species of the monkey.
     * @param sex           the sex of the monkey.
     * @param size          the size of the monkey in kilograms.
     * @param weight        the weight of the monkey in kilograms.
     * @param age           the age of the monkey in years.
     * @param favoriteFood  the favorite food of the monkey.
     * @param isHealthy     the health status of the monkey.
     */
    public void createAndAdmitMonkey(String name, Species species, Sex sex, double size, double weight, int age, FavoriteFood favoriteFood, boolean isHealthy) {
        try {
            Primate newMonkey = new Monkey(name, species, sex, size, weight, age, favoriteFood, isHealthy);
            sanctuary.admitMonkey(newMonkey);
            view.displayMessage("Monkey " + name + " created and admitted to isolation.");
        } catch (IllegalArgumentException e) {
            view.displayError("Input Error: " + e.getMessage());
        } catch (IllegalStateException e) {
            view.displayError("System Error: " + e.getMessage());
        }
    }

    /**
     * Finds a monkey based on name, and species.
     * @param monkeyName the name of the monkey.
     * @param species    the species of the monkey.
     * @return the found monkey or null if no matching monkey is found.
     */
    public Primate findMonkey(String monkeyName, Species species) {
        try {
            return sanctuary.findMonkey(monkeyName,species);
        } catch (IllegalArgumentException e) {
            view.displayError(e.getMessage());
            return null;
        }
    }

    /**
     * Handles updating all monkey attributes through the controller only if they have changed.
     * Displays a message indicating the changes that have been made.
     *
     * @param monkey The primate object to update.
     * @param newName The new name for the monkey.
     * @param newSpecies The new species for the monkey.
     * @param newSex The new sex for the monkey.
     * @param newSize The new size for the monkey in kilograms.
     * @param newWeight The new weight for the monkey in kilograms.
     * @param newAge The new age for the monkey in years.
     * @param newFood The new favorite food for the monkey.
     * @param isHealthy The new health status of the monkey.
     */
    public void updateMonkey(Primate monkey, String newName, Species newSpecies, Sex newSex, double newSize, double newWeight, int newAge, FavoriteFood newFood, boolean isHealthy) {
        boolean somethingChanged = !monkey.getName().equals(newName) ||
                monkey.getSpecies() != newSpecies ||
                monkey.getSex() != newSex ||
                monkey.getSize() != newSize ||
                monkey.getWeight() != newWeight ||
                monkey.getAge() != newAge ||
                monkey.getFavoriteFood() != newFood ||
                monkey.getIsHealthy() != isHealthy;

        if (somethingChanged) {
            monkey.setName(newName);
            monkey.setSpecies(newSpecies);
            monkey.setSex(newSex);
            monkey.setSize(newSize);
            monkey.setWeight(newWeight);
            monkey.setAge(newAge);
            monkey.setFavoriteFood(newFood);
            monkey.setIsHealthy(isHealthy);

            view.displayMessage("Monkey details updated successfully.");
        } else {
            view.displayMessage("No changes were made.");
        }
    }


    /**
     * Transfers a monkey to an enclosure if the monkey is found and is healthy.
     *
     * @param monkeyName the name of the monkey to transfer.
     * @param species the species of the monkey.
     */
    public void transferMonkeyToEnclosure(String monkeyName, Species species) {
        try {
            Primate monkey = sanctuary.findMonkey(monkeyName,species);
            if (monkey != null) {
                sanctuary.transferToEnclosure(monkey);
                view.displayMessage(monkeyName + " is transferred to enclosure " + monkey.getSpecies() + " successfully.");
            } else {
                view.displayError("Monkey not found");
            }
        } catch (IllegalStateException e) {
            view.displayError(e.getMessage());
        }
    }


    /**
     * Transfers a monkey to isolation if the monkey is found.
     *
     * @param monkeyName the name of the monkey to transfer.
     * @param species the species of the monkey.
     */
    public void transferMonkeyToIsolation(String monkeyName, Species species) {
        try {
            Primate monkey = sanctuary.findMonkey(monkeyName,species);
            if (monkey != null) {
                sanctuary.transferToIsolation(monkey);
                view.displayMessage(monkeyName + " is transferred to isolation successfully.");
            } else {
                view.displayError("Monkey not found");
            }
        } catch (IllegalStateException e) {
            view.displayError(e.getMessage());
        }
    }


    /**
     * Displays a list of all monkeys in the sanctuary in a sorted order.
     */
    public void listAllMonkeys() {
        view.displayMonkeys(sanctuary.listAllMonkeyDetailsInOrder());
    }

    /**
     * Displays a list of all monkeys currently in isolation units.
     */
    public void viewMonkeysInIsolation() {
        view.displayMonkeysInIsolations(sanctuary.reportMonkeysInIsolationUnits());
    }

    /**
     * Displays a list of all monkeys currently in enclosure units.
     */
    public void viewMonkeysInEnclosure() {
        view.displayMonkeysInEnclosures(sanctuary.reportMonkeysInEnclosureUnits());
    }

    /**
     * Displays a list of all monkeys in a specific species' enclosure.
     * @param species the species of the enclosure to display the monkeys from.
     */
    public void viewMonkeysInEnclosures(Species species) {
        view.displayMonkeysInEveryEnclosures(sanctuary.reportMonkeysInEnclosure(species));
    }

}