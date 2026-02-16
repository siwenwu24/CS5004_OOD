// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RookTest {

    private ChessPiece rook;

    @BeforeEach
    void setUp() {
        // Initialize a white rook for testing
        rook = new Rook(0, 0, Color.WHITE);
    }

    @Test
    void testGetRow() {
        assertEquals(0,rook.getRow());
    }

    @Test
    void testGetColumn() {
        assertEquals(0,rook.getColumn());
    }

    @Test
    void testGetColor() {
        assertEquals(Color.WHITE,rook.getColor());
    }

    @Test
    void testCanMove() {
        //valid case
        assertTrue(rook.canMove(0, 7), "Rook should be able to move horizontally");
        assertTrue(rook.canMove(4, 0), "Rook should be able to move vertically");
        //invalid case
        assertFalse(rook.canMove(5, 5), "Rook cannot move diagonally");
        assertFalse(rook.canMove(0, 0), "Rook cannot stay in the same position");
        assertThrows(IllegalArgumentException.class, () -> rook.canMove(-1, -7), "Moving out of bounds should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> rook.canMove(8, 3), "Moving out of bounds should throw IllegalArgumentException");
    }

    @Test
    void testCanKill() {
        //valid case
        ChessPiece enemyPiece1 = new Knight(0, 6, Color.BLACK); // Enemy piece within horizontal move range
        assertTrue(rook.canKill(enemyPiece1), "Rook should be able to kill an enemy piece within move range");
        //invalid case
        ChessPiece friendlyPiece = new Knight(0, 6, Color.WHITE); // Friendly piece within vertical move range
        assertFalse(rook.canKill(friendlyPiece), "Rook should not be able to kill a piece with same color");
        ChessPiece enemyPiece = new Pawn(5, 5, Color.BLACK); // An enemy piece not in a straight path from the rook
        assertFalse(rook.canKill(enemyPiece), "Rook should not be able to kill if not moving straight");
    }


    @Test
    void testToString() {
        String expected = "Rook {color=WHITE, row=0, column=0}";
        assertEquals(expected, rook.toString(), "toString() method should return the correct format");
    }
}