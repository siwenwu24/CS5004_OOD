// CS5004 Project1 Vector3D
// Jan 25 2024
// Vector3DTest.java
// Created and implemented by Siwen Wu

import org.junit.jupiter.api.*;
import project01.Vector3D;

import static org.junit.jupiter.api.Assertions.*;


public class Vector3DTest {

    private Vector3D v0;
    private Vector3D v1;
    private Vector3D v2;

    @BeforeEach
    public void setUp() {
        v0 = new Vector3D(0, 0, 0);
        v1 = new Vector3D(1, 2, 3);
        v2 = new Vector3D(4.0, 5.0, 6.0);
    }

    @Test
    public void testGetX() {
        assertEquals(0, v0.getX(), 1e-10);
        assertEquals(1, v1.getX(), 1e-10);
        assertEquals(4.0, v2.getX(), 1e-10);
    }

    @Test
    public void testGetY() {
        assertEquals(0, v0.getY(), 1e-10);
        assertEquals(2, v1.getY(), 1e-10);
        assertEquals(5.0, v2.getY(), 1e-10);
    }

    @Test
    public void testGetZ() {
        assertEquals(0, v0.getZ(), 1e-10);
        assertEquals(3, v1.getZ(), 1e-10);
        assertEquals(6.0, v2.getZ(), 1e-10);
    }

    @Test
    public void testToString() {
        assertEquals("(0.00, 0.00, 0.00)", v0.toString());
        assertEquals("(1.00, 2.00, 3.00)", v1.toString());
        assertEquals("(4.00, 5.00, 6.00)", v2.toString());
    }

    @Test
    public void testGetMagnitude() {
        assertEquals(0, v0.getMagnitude(), 1e-10);
        assertEquals(Math.sqrt(14), v1.getMagnitude(), 1e-10);
        assertEquals(Math.sqrt(77), v2.getMagnitude(), 1e-10);
    }

    @Test
    public void testNormalize() {
        Vector3D v1_normalized = v1.normalize();
        Vector3D v2_normalized = v2.normalize();
        assertEquals(1.0, v1_normalized.getMagnitude(), 1e-10);
        assertEquals(1.0, v2_normalized.getMagnitude(), 1e-10);
        //test exceptions
        assertThrows(IllegalStateException.class, () -> {v0.normalize();} );
    }


    @Test
    public void testAdd() {
        Vector3D sum1 = v1.add(v2);
        assertEquals(5, sum1.getX(), 1e-10);
        assertEquals(7, sum1.getY(), 1e-10);
        assertEquals(9, sum1.getZ(), 1e-10);

        Vector3D sum2 = v1.add(v0);
        assertEquals(1, sum2.getX(), 1e-10);
        assertEquals(2, sum2.getY(), 1e-10);
        assertEquals(3, sum2.getZ(), 1e-10);
    }

    @Test
    public void  testMultiply() {
        Vector3D v0_m = v0.multiply(5);
        assertEquals(0, v0_m.getX(), 1e-10);
        assertEquals(0, v0_m.getY(), 1e-10);
        assertEquals(0, v0_m.getZ(), 1e-10);

        Vector3D v1_m = v1.multiply(1.5);
        assertEquals(1.5, v1_m.getX(), 1e-10);
        assertEquals(3, v1_m.getY(), 1e-10);
        assertEquals(4.5, v1_m.getZ(), 1e-10);

        Vector3D v2_m = v2.multiply(2);
        assertEquals(8, v2_m.getX(), 1e-10);
        assertEquals(10, v2_m.getY(), 1e-10);
        assertEquals(12, v2_m.getZ(), 1e-10);
    }

    @Test
    public void testDotProduct() {
        double dotProduct1 = v1.dotProduct(v0);
        assertEquals(0, dotProduct1, 1e-10);
        double dotProduct2 = v1.dotProduct(v2);
        assertEquals(32, dotProduct2, 1e-10);
    }

    @Test
    public void testAngleBetween() {
        double angle = v1.angleBetween(v2);
        assertEquals(Math.toDegrees(Math.acos(32/(Math.sqrt(14)*Math.sqrt(77)))),angle, 1e-10);
        //test exceptions
        assertThrows(IllegalStateException.class, () -> {v1.angleBetween(v0);} );
        assertThrows(IllegalStateException.class, () -> {v0.angleBetween(v0);} );
    }


    @Test
    public void testCrossProduct() {
        Vector3D cross1 = v1.crossProduct(v0);
        assertEquals(0, cross1.getX(), 1e-10);
        assertEquals(0, cross1.getY(), 1e-10);
        assertEquals(0, cross1.getZ(), 1e-10);

        Vector3D cross2 = v1.crossProduct(v2);
        assertEquals(-3, cross2.getX(), 1e-10);
        assertEquals(6, cross2.getY(), 1e-10);
        assertEquals(-3, cross2.getZ(), 1e-10);

    }
}