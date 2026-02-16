// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BishopTest {

    private ChessPiece bishop;

    @BeforeEach
    void setUp() {
        // Initialize a white knight in the center of the board for testing
        bishop = new Bishop(4, 4, Color.WHITE);
    }

    @Test
    void testGetRow(){
        assertEquals(4,bishop.getRow());
    }

    @Test
    void testGetColumn(){
        assertEquals(4,bishop.getColumn());
    }

    @Test
    void testGetColor(){
        assertEquals(Color.WHITE,bishop.getColor());
    }

    @Test
    void testCanMove() {
        //valid case
        assertTrue(bishop.canMove(3, 3), "Bishop should be able to move diagonally downwards left");
        assertTrue(bishop.canMove(6, 6), "Bishop should be able to move diagonally upwards right");
        assertTrue(bishop.canMove(3, 5), "Bishop should be able to move diagonally upwards left");
        assertTrue(bishop.canMove(7, 1), "Bishop should be able to move diagonally downwards right");
        //invalid case
        assertFalse(bishop.canMove(4, 5), "Bishop cannot move straight horizontally");
        assertFalse(bishop.canMove(5, 4), "Bishop cannot move straight vertically");
        assertFalse(bishop.canMove(4, 4), "Bishop cannot stay in the same position");
        assertThrows(IllegalArgumentException.class, () -> bishop.canMove(-1, -7), "Moving out of bounds should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> bishop.canMove(8, 3), "Moving out of bounds should throw IllegalArgumentException");
    }

    @Test
    void testCanKill() {
        //valid case
        ChessPiece enemyPiece1 = new Pawn(6, 6, Color.BLACK); // Enemy piece with diagonally move
        assertTrue(bishop.canKill(enemyPiece1), "Bishop should be able to kill an enemy piece diagonally");
        //invalid case
        ChessPiece friendlyPiece = new Pawn(6, 6, Color.WHITE); // Friendly piece with diagonally move
        assertFalse(bishop.canKill(friendlyPiece), "Bishop should not be able to kill a piece with same color");
        ChessPiece enemyPiece2 = new Pawn(5, 4, Color.BLACK); // An enemy piece not in a diagonal path from the bishop
        assertFalse(bishop.canKill(enemyPiece2), "Bishop should not be able to kill if not moving diagonally");
    }


    @Test
    void testToString() {
        String expected = "Bishop {color=WHITE, row=4, column=4}";
        assertEquals(expected, bishop.toString(), "toString() method should return the correct format");
    }

}