//Created and Implemented by SiwenWu

package primates;

/**
 * Represents a specific type of housing unit for primates within a sanctuary environment.
 * This class manages groups of primates that belong to the same species, allowing them to
 * interact in a species-specific environment.
 */
public class Enclosure extends AbstractHousing {
    private final Species species;

    /**
     * Constructs a new Enclosure designated for a specific species of primate.
     * This enclosure will only accept primates of the specified species.
     * @param species the species of primate this enclosure is designated for,
     */
    public Enclosure(Species species) {
        super();
        this.species = species;
    }

    /**
     * Checks if a primate can be added to this enclosure based on species compatibility
     * and the primate's eligibility for transfer to a group setting.
     * @param monkey the primate to be considered for addition to this enclosure.
     * @return true if the primate's species matches this enclosure's designated species
     *         and if the primate is eligible for transfer to an enclosure, otherwise false.
     */
    @Override
    public boolean canAddMonkey(Primate monkey) {
        return monkey.canBeTransferredToEnclosure() && this.species.equals(monkey.getSpecies());
    }

    /**
     * Provides a description of the location based on the species designation of the enclosure.
     * @return a string representation of the species for which the enclosure is designated.
     */
    @Override
    public String getLocation() {
        return species.toString();
    }
}

