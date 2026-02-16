// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KingTest {

    private ChessPiece king;

    @BeforeEach
    void setUp() {
        // Initialize a white king for testing
        king = new King(7, 4, Color.BLACK);
    }

    @Test
    void testGetRow() {
        assertEquals(7, king.getRow());
    }

    @Test
    void testGetColumn() {
        assertEquals(4, king.getColumn());
    }

    @Test
    void testGetColor() {
        assertEquals(Color.BLACK,king.getColor());
    }

    @Test
    void testCanMove() {
        //valid case
        assertTrue(king.canMove(6, 4), "King should be able to move down one square");
        assertTrue(king.canMove(7, 5), "King should be able to move right one square");
        assertTrue(king.canMove(7, 3), "King should be able to move left one square");
        assertTrue(king.canMove(6, 3), "King should be able to move diagonally down-left one square");
        assertTrue(king.canMove(6, 5), "King should be able to move diagonally down-right one square");
        //invalid case
        assertFalse(king.canMove(7, 4), "King cannot stay in the same position");
        assertFalse(king.canMove(5, 4), "King cannot move more than one square vertically");
        assertFalse(king.canMove(7, 6), "King cannot move more than one square horizontally");
        assertThrows(IllegalArgumentException.class, () -> king.canMove(-1, 4), "Moving out of bounds should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> king.canMove(8, 3), "Moving out of bounds should throw IllegalArgumentException");
    }

    @Test
    void testCanKill() {
        //valid case
        ChessPiece enemyPiece1 = new Bishop(6, 4, Color.WHITE); // Enemy piece within move range
        assertTrue(king.canKill(enemyPiece1), "King should be able to kill an enemy piece within move range");
        //invalid case
        ChessPiece friendlyPiece = new Bishop(6, 4, Color.BLACK); // Friendly piece within move range
        assertFalse(king.canKill(friendlyPiece), "King should not be able to kill a piece with same color");
        ChessPiece EnemyPiece2 = new Pawn(5, 3, Color.WHITE); // Enemy piece out of move range
        assertFalse(king.canKill(EnemyPiece2), "King should not be able to kill if the enemy piece is out of move range");
    }

    @Test
    void testToString() {
        String expected = "King {color=BLACK, row=7, column=4}";
        assertEquals(expected, king.toString(), "toString() method should return the correct format");
    }
}