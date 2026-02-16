// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueenTest {
    private ChessPiece queen;

    @BeforeEach
    void setUp() {
        // Initialize a white queen for testing
        queen = new Queen(3, 3, Color.WHITE);
    }

    @Test
    void testGetRow() {
        assertEquals(3,queen.getRow());
    }

    @Test
    void testGetColumn() {
        assertEquals(3,queen.getColumn());
    }

    @Test
    void testGetColor() {
        assertEquals(Color.WHITE,queen.getColor());
    }

    @Test
    void testCanMove() {
        //valid case
        assertTrue(queen.canMove(3, 7), "Queen should be able to move horizontally");
        assertTrue(queen.canMove(1, 3), "Queen should be able to move vertically");
        assertTrue(queen.canMove(1, 1), "Queen should be able to move diagonally");
        //invalid case
        assertFalse(queen.canMove(4, 5), "Queen should not be able to move in L shapes");
        assertFalse(queen.canMove(3, 3), "Queen should not be able to stay in place");
        assertThrows(IllegalArgumentException.class, () -> queen.canMove(-1, -7), "Moving out of bounds should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> queen.canMove(8, 3), "Moving out of bounds should throw IllegalArgumentException");
    }

    @Test
    void testCanKill() {
        //valid case
        ChessPiece enemyPiece1 = new Pawn(3, 7, Color.BLACK); // Enemy piece within horizontal move range
        assertTrue(queen.canKill(enemyPiece1), "Queen should be able to kill an enemy piece within move range");
        ChessPiece enemyPiece2 = new Knight(7, 7, Color.BLACK); // Enemy piece within diagonal move range
        assertTrue(queen.canKill(enemyPiece2), "Queen should be able to kill an enemy piece diagonally");
        //invalid case
        ChessPiece friendlyPiece = new Pawn(7, 3, Color.WHITE); // Friendly piece within vertical move range
        assertFalse(queen.canKill(friendlyPiece), "Queen should not be able to kill a piece with same color");
        ChessPiece enemyPiece3 = new Pawn(4, 5, Color.BLACK); // An enemy piece not in a straight or diagonal path
        assertFalse(queen.canKill(enemyPiece3), "Queen should not be able to kill if not moving straight or diagonally");
    }


    @Test
    void testToString() {
        String expected = "Queen {color=WHITE, row=3, column=3}";
        assertEquals(expected, queen.toString(), "toString() method should return the correct format");
    }
}