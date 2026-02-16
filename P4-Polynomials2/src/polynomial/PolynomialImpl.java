//create and implement by Siwen Wu

package polynomial;
import java.util.Scanner;


/**
 * This class represents a polynomial implementation as a function of one variable,
 * defined as a weighted sum of terms. Each term consists of a coefficient and a power of the variable.
 * This implementation uses a singly linked list to store the terms, with each node representing a term.
 * The nodes are sorted in descending order based on their power to facilitate operations like addition and evaluation.
 */
public class PolynomialImpl implements Polynomial{

    public static class Node {
        int power;
        int coefficient;
        Node next;
        public Node(int power, int coefficient) {
            this.power = power;
            this.coefficient = coefficient;
            this.next = null;
        }
    }


    private final Node head;


    /**
     * Constructs an empty PolynomialImpl object. Initializes the head of the linked list,
     * which acts as a dummy node to simplify list operations.
     */
    public PolynomialImpl(){
        this.head = new Node(0,0);
    }

    /**
     * Constructs a PolynomialImpl object from a string representation of a polynomial.
     * The string is parsed to extract terms, which are then added to the linked list.
     * Terms in the string should be separated by spaces and in the form of "coefficientx^power".
     *
     * @param polynomial the string representation of the polynomial
     */
    public PolynomialImpl(String polynomial){
        this.head = new Node(0,0);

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
            Node prev = head;
            Node current = head.next;
            while (current != null && current.power > power) {
                prev = current;
                current = current.next;
            }
            if (current != null && current.power == power) {
                // If the new coefficient becomes 0, remove the node
                if (current.coefficient + coefficient == 0) {
                    prev.next = current.next; // Remove the current node
                } else {
                    current.coefficient += coefficient;
                }
            } else {
                // Insert a new node at the correct position
                Node newNode = new Node(power, coefficient);
                newNode.next = prev.next;
                prev.next = newNode;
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

        PolynomialImpl otherPoly = (PolynomialImpl) other;
        PolynomialImpl poly = new PolynomialImpl();

        // Add terms from this polynomial
        Node currentThis = this.head.next;
        while (currentThis != null) {
            poly.addTerm(currentThis.coefficient,currentThis.power);
            currentThis = currentThis.next;
        }

        Node currentOther = otherPoly.head.next; // Skip dummy head
        while (currentOther != null) {
            poly.addTerm(currentOther.coefficient, currentOther.power);
            currentOther = currentOther.next;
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

        PolynomialImpl other = (PolynomialImpl) poly;

        Node currentThis = this.head.next;
        Node currentOther = other.head.next;

        //check if the maps are the same
        while (currentThis != null && currentOther != null) {
            // Check if power and coefficient of current nodes are the same
            if (currentThis.power != currentOther.power || currentThis.coefficient != currentOther.coefficient) {
                return false; // Found a mismatch
            }
            // Move to the next node in both lists
            currentThis = currentThis.next;
            currentOther = currentOther.next;
        }

        return currentThis == null && currentOther == null;
    }


    /**
     * Evaluates the value of this polynomial at the specified value of the variable.
     *
     * @param x the value at which the polynomial is to be evaluated
     * @return the value of the polynomial at x
     */
    @Override
    public double evaluate(double x) {
        double res = 0;
        Node current = this.head.next;
        while (current != null){
            res += current.coefficient * Math.pow(x, current.power);
            current = current.next;
        }
        return res;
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
        Node current = this.head.next;
        while (current != null && current.power != power){
            current = current.next;
        }

        if (current == null) {
            return 0;
        } else {
            return current.coefficient;
        }

    }


    /**
     * Returns the highest power (degree) of this polynomial.
     *
     * @return the highest power of this polynomial
     */
    @Override
    public int getDegree() {
        if (this.head.next == null){
            return 0;
        }
        return this.head.next.power;
    }


    /**
     * Returns a string representation of this polynomial.
     * Constructs the polynomial string in descending order of power,
     * ensuring the proper format and spacing, including handling of the first term's sign.
     *
     * @return a string representation of this polynomial
     */
    @Override
    public String toString() {
        if (this.head.next == null) {
            return "0";
        }

        Node current = this.head.next;
        StringBuilder sb = new StringBuilder();
        boolean isFirst = true;


        while (current != null) {
            int power = current.power;
            int coefficient = current.coefficient;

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

            current = current.next;
        }

        return sb.toString();
    }

}
