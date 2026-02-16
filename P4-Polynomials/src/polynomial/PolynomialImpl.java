//create and implement by Siwen Wu

package polynomial;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;


/**
 * This class represents a polynomial implementation, which is a function of one variable and
 * is defined as a weighted sum of terms. Each term consists of a coefficient and a power of the variable.
 * The polynomial implementation uses a TreeMap to store the terms with the keys representing the powers
 * and the values representing the coefficients.
 */
public class PolynomialImpl implements Polynomial{

    /** The TreeMap to store the terms of the polynomial. */
    private final Map<Integer,Integer> terms;


    /**
     * Constructs a PolynomialImpl object with an empty TreeMap to store the terms.
     * The TreeMap is initialized with a comparator to ensure the keys are sorted in descending order.
     */
    public PolynomialImpl(){
        this.terms = new TreeMap<>((a, b) -> b - a);
    }

    /**
     * Constructs a PolynomialImpl object from a string representation of a polynomial.
     * The string is parsed to extract the terms, which are then added to the TreeMap.
     *
     * @param polynomial the string representation of the polynomial
     */
    public PolynomialImpl(String polynomial){
        this.terms = new TreeMap<>((a, b) -> b - a);

        if (polynomial == null || polynomial.trim().isEmpty()) {
            return; // Early return for empty input, initializes to zero polynomial
        }

        Scanner scanner = new Scanner(polynomial);

        //when there are string not added
        while (scanner.hasNext()){
            String term = scanner.next();

            // Normalize the term format
            if (term.contains("x^")) {
                term = term.replace("x^", " ");
            } else {
                term += " 0";
            }

            String[] parts = term.trim().split(" ");

            if (parts.length != 2) {
                scanner.close();
                throw new IllegalArgumentException("Incorrect format string.");
            }

            int coefficient, power;
            try {
                coefficient = Integer.parseInt(parts[0]);
                power = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                scanner.close();
                throw new IllegalArgumentException("Incorrect format string.");
            }

            // call addTerm method to add term
            this.addTerm(coefficient, power);
        }
        scanner.close();
    }


    /**
     * Adds a term to the polynomial with the specified coefficient and power.
     * If the coefficient is zero, the term is not added to the polynomial.
     *
     * @param coefficient the coefficient of the term
     * @param power       the power of the term
     * @throws IllegalArgumentException if the power is negative
     */
    @Override
    public void addTerm(int coefficient, int power) throws IllegalArgumentException{

        //make sure the power is not negative
        if (power < 0) {
            throw new IllegalArgumentException("Power cannot be negative");
        }

        // if the coefficient is not 0
        if (coefficient != 0) {
            if (this.terms.containsKey(power)) { //check if the current poly contains element with the same power
                //calculate the new coefficient
                int newCoefficient = this.terms.get(power) + coefficient;
                if (newCoefficient != 0){ //check if the new coefficient is zero or not
                    this.terms.put(power, newCoefficient);
                } else { //if the new coefficient is zero, remove the pair
                         //easy for later compare or toString method
                    this.terms.remove(power);
                }
            } else { //if current poly doesn't contain element with the same power
                // add the pair
                this.terms.put(power, coefficient);
            }
        }
    }


    /**
     * Adds another polynomial to this polynomial and returns the result as a new polynomial.
     * Both polynomials remain unchanged.
     *
     * @param other the polynomial to be added
     * @return the resulting polynomial
     * @throws IllegalArgumentException if the parameter is not of type PolynomialImpl
     */
    @Override
    public Polynomial add(Polynomial other) throws IllegalArgumentException {
        if (!(other instanceof PolynomialImpl)) {
            throw new IllegalArgumentException("Parameter is not of type PolynomialImpl");
        }

        PolynomialImpl poly = new PolynomialImpl();

        // Add terms from this polynomial
        for (Map.Entry<Integer, Integer> entry : this.terms.entrySet()) {
            poly.addTerm(entry.getValue(), entry.getKey());
        }
        // Add terms from the other polynomial
        for (Map.Entry<Integer, Integer> entry : ((PolynomialImpl) other).terms.entrySet()) {
            poly.addTerm(entry.getValue(), entry.getKey());
        }

        return poly;
    }


    /**
     * Determines whether this polynomial is the same as the specified polynomial.
     * Two polynomials are considered the same if they are of the same concrete type and have the same terms.
     *
     * @param poly the polynomial to compare
     * @return true if the polynomials are the same, false otherwise
     */
    @Override
    public boolean isSame(Polynomial poly) {
        //check if they are same class
        if (!(poly instanceof PolynomialImpl)) {
            return false;
        }
        //check if the maps are the same
        return this.terms.equals(((PolynomialImpl) poly).terms);
    }


    /**
     * Evaluates the value of this polynomial at the specified value of the variable.
     *
     * @param x the value at which the polynomial is to be evaluated
     * @return the value of the polynomial at x
     */
    @Override
    public double evaluate(double x) {
        return this.terms.entrySet().stream()
                .mapToDouble(entry -> entry.getValue() * Math.pow(x, entry.getKey()))
                .sum();
    }


    /**
     * Returns the coefficient of the term with the specified power.
     * If the term does not exist, returns 0.
     *
     * @param power the power of the term
     * @return the coefficient of the term with the specified power
     */
    @Override
    public int getCoefficient(int power) {
        return this.terms.getOrDefault(power, 0);
    }


    /**
     * Returns the highest power (degree) of this polynomial.
     *
     * @return the highest power of this polynomial
     */
    @Override
    public int getDegree() {
        return this.terms.keySet().stream()
                .findFirst()
                .orElse(0);
    }


    /**
     * Returns a string representation of this polynomial.
     *
     * @return a string representation of this polynomial
     */
    @Override
    public String toString() {
        if (this.terms.isEmpty()) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        boolean isFirst = true;

        for (Map.Entry<Integer, Integer> entry : this.terms.entrySet()) {
            int power = entry.getKey();
            int coefficient = entry.getValue();

            if (isFirst) {
                isFirst = false;
            } else {
                if (coefficient > 0) {
                    sb.append(" +");
                } else {
                    sb.append(" ");
                }
            }

            if (power == 0) {
                sb.append(coefficient);
            } else {
                sb.append(coefficient).append("x^").append(power);
            }
        }

        return sb.toString();
    }

}
