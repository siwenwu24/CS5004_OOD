//create and implement by Siwen Wu

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import polynomial.PolynomialImpl;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PolynomialImplTest {

    private PolynomialImpl polynomial1;
    private PolynomialImpl polynomial2;
    private PolynomialImpl polynomial3;
    private PolynomialImpl polynomial4;
    private PolynomialImpl polynomial5;


    @BeforeEach
    public void setUp() {
        polynomial1 = new PolynomialImpl("-3x^4 -2x^5 -5 +11x^1");
        polynomial2 = new PolynomialImpl("4x^3 +3x^1 -5");
        polynomial3 = new PolynomialImpl();
        // more than one term with multiple terms with the same power
        polynomial4 = new PolynomialImpl("4x^3 +3x^3 -5");
        //a constant polynomial
        polynomial5 = new PolynomialImpl("2");
    }

    @Test
    public void testEmptyConstructor() {
        assertEquals("0", polynomial3.toString());
    }

    @Test
    public void testStringConstructor() {
        assertEquals("-2x^5 -3x^4 +11x^1 -5", polynomial1.toString());
        assertEquals("4x^3 +3x^1 -5", polynomial2.toString());
        assertEquals("7x^3 -5", polynomial4.toString());
        assertEquals("2", polynomial5.toString());

        //Test for an empty string argument
        PolynomialImpl polynomial_empty = new PolynomialImpl("");
        assertEquals("0", polynomial_empty.toString());

        //Test for an invalid string argument
        assertThrows(IllegalArgumentException.class, () -> new PolynomialImpl("hello"));
        assertThrows(IllegalArgumentException.class, () -> new PolynomialImpl("4x^x^3 +3x^2"));
        assertThrows(IllegalArgumentException.class, () -> new PolynomialImpl("4x^ +3x^2"));

        // Test for IllegalArgumentException with a negative exponent in the string
        assertThrows(IllegalArgumentException.class, () -> new PolynomialImpl("4x^3 +3x^-1 -5"));
    }

    @Test
    public void testAddTerm() {
        polynomial1.addTerm(0, 5);
        assertEquals("-2x^5 -3x^4 +11x^1 -5", polynomial1.toString());
        polynomial1.addTerm(5, 4);
        assertEquals("-2x^5 +2x^4 +11x^1 -5", polynomial1.toString());

        polynomial2.addTerm(2, 0);
        assertEquals("4x^3 +3x^1 -3", polynomial2.toString());
        polynomial2.addTerm(-2, 1);
        assertEquals("4x^3 +1x^1 -3", polynomial2.toString());

        polynomial5.addTerm(-2, 0);
        assertEquals("0", polynomial5.toString());

        //invalid case
        //throws an IllegalArgumentException if the power is negative
        assertThrows(IllegalArgumentException.class, () -> {
            polynomial1.addTerm(-2, -1);
        });
    }


    @Test
    public void testAdd() {
        PolynomialImpl other1 = new PolynomialImpl("2x^3 -4x^1 +1");
        PolynomialImpl result1 = (PolynomialImpl) polynomial1.add(other1);
        assertEquals("-2x^5 -3x^4 +2x^3 +7x^1 -4",result1.toString() );
        PolynomialImpl result2 = (PolynomialImpl) polynomial2.add(other1);
        assertEquals("6x^3 -1x^1 -4",result2.toString() );
        PolynomialImpl result3 = (PolynomialImpl) polynomial3.add(other1);
        assertEquals("2x^3 -4x^1 +1",result3.toString() );

        // there is no term with the same power in both polynomials
        PolynomialImpl other2 = new PolynomialImpl("2x^2 -4x^1");
        PolynomialImpl result4 = (PolynomialImpl) polynomial4.add(other2);
        assertEquals("7x^3 +2x^2 -4x^1 -5",result4.toString() );
    }

    @Test
    public void testIsSame() {
        PolynomialImpl same1 = new PolynomialImpl("-3x^4 -2x^5 -5 +11x^1");
        PolynomialImpl same2 = new PolynomialImpl();
        assertEquals(true, polynomial1.isSame(same1));
        assertEquals(false, polynomial2.isSame(same1));
        assertEquals(true, polynomial3.isSame(same2));
    }

    @Test
    public void testEvaluate() {
        //positive value
        double result1 = polynomial1.evaluate(2);
        assertEquals( -95.0, result1, 0.001);
        double result2 = polynomial2.evaluate(1.5);
        assertEquals(13.0, result2, 0.001);

        //negative value
        double result4 = polynomial4.evaluate(-1);
        assertEquals( -12, result4, 0.001);
    }


    @Test
    public void testGetCoefficient() {

        assertEquals(-2, polynomial1.getCoefficient(5));
        assertEquals(4, polynomial2.getCoefficient(3));
        assertEquals(-5, polynomial2.getCoefficient(0));

        //the polynomial is a constant
        assertEquals(2, polynomial5.getCoefficient(0));

        //when no term with the given power exists
        assertEquals(0, polynomial1.getCoefficient(3));
        assertEquals(0, polynomial2.getCoefficient(2));

    }

    @Test
    public void testGetDegree() {
        assertEquals(5, polynomial1.getDegree());
        assertEquals(3, polynomial2.getDegree());
        assertEquals(3, polynomial4.getDegree());
        //the polynomial is a constant
        assertEquals(0, polynomial5.getDegree());
        //the polynomial is a empty
        assertEquals(0, polynomial3.getDegree());
    }


    @Test
    public void testToString() {
        assertEquals("-2x^5 -3x^4 +11x^1 -5", polynomial1.toString());
        assertEquals("4x^3 +3x^1 -5", polynomial2.toString());
        assertEquals("0", polynomial3.toString());
        assertEquals("7x^3 -5", polynomial4.toString());
        assertEquals("2", polynomial5.toString());
    }
}
