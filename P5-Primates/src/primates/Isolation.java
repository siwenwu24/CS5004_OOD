//Created and Implemented by SiwenWu

package primates;

/**
 * Represents an isolation unit within a primate sanctuary. This class manages individual primates
 * that require isolation either for medical reasons, as new arrivals undergoing quarantine, or for
 * other specific care needs that necessitate separation from the general primate population.
 */
public class Isolation extends AbstractHousing {

    /**
     * Determines if a primate can be added to this isolation unit.
     * @param monkey the primate to be considered for addition to this isolation unit.
     * @return true if the isolation unit is empty,false otherwise.
     */
    @Override
    public boolean canAddMonkey(Primate monkey) {
        return isEmpty();
    }

    /**
     * Provides a fixed location descriptor for the isolation unit.
     * @return a string "Isolation", identifying this specific housing type as an isolation unit.
     */
    @Override
    public String getLocation() {
        return "Isolation";
    }
}




