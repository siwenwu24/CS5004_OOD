// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KnightTest {

    private ChessPiece knight;

    @BeforeEach
    void setUp() {
        // Initialize a black knight for testing
        knight = new Knight(2, 2, Color.BLACK);
    }

    @Test
    void testGetRow(){
        assertEquals(2,knight.getRow());
    }

    @Test
    void testGetColumn(){
        assertEquals(2,knight.getColumn());
    }

    @Test
    void testGetColor(){
        assertEquals(Color.BLACK,knight.getColor());
    }

    @Test
    void canMove() {
        //valid case
        assertTrue(knight.canMove(4, 3), "Knight should be able to move in L shape: 2 up, 1 right");
        assertTrue(knight.canMove(4, 1), "Knight should be able to move in L shape: 2 up, 1 left");
        assertTrue(knight.canMove(3, 4), "Knight should be able to move in L shape: 1 up, 2 right");
        assertTrue(knight.canMove(3, 0), "Knight should be able to move in L shape: 1 up, 2 left");
        assertTrue(knight.canMove(1, 4), "Knight should be able to move in L shape: 1 down, 2 right");
        assertTrue(knight.canMove(1, 0), "Knight should be able to move in L shape: 1 down, 2 left");
        assertTrue(knight.canMove(0, 3), "Knight should be able to move in L shape: 2 down, 1 right");
        assertTrue(knight.canMove(0, 1), "Knight should be able to move in L shape: 2 down, 1 left");
        //invalid case
        assertFalse(knight.canMove(2, 2), "Knight should not be able to stay in place");
        assertFalse(knight.canMove(2, 5), "Knight cannot move straight");
        assertFalse(knight.canMove(5, 5), "Knight cannot move diagonally");
        assertThrows(IllegalArgumentException.class, () -> knight.canMove(-1, -7), "Moving out of bounds should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> knight.canMove(8, 3), "Moving out of bounds should throw IllegalArgumentException");
    }

    @Test
    void canKill() {
        //valid case
        ChessPiece enemyPiece1 = new Knight(3, 4, Color.WHITE); // Enemy piece within L-shaped move
        assertTrue(knight.canKill(enemyPiece1), "Knight should be able to kill an enemy piece within L-shaped move");
        //invalid case
        ChessPiece friendlyPiece = new Pawn(3, 4, Color.BLACK); // Friendly piece within L-shaped move
        assertFalse(knight.canKill(friendlyPiece), "Knight should not be able to kill piece with same color");
        ChessPiece enemyPiece2 = new Pawn(4, 5, Color.WHITE); // Enemy piece not in an L-shaped path
        assertFalse(knight.canKill(enemyPiece2), "Knight should not be able to kill if not moving in L shape");
    }

    @Test
    void testToString() {
        String expected = "Knight {color=BLACK, row=2, column=2}";
        assertEquals(expected, knight.toString(), "toString() method should return the correct format");
    }
}