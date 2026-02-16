// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PawnTest {

    private ChessPiece whitePawn1;
    private ChessPiece whitePawn2;
    private ChessPiece blackPawn1;
    private ChessPiece blackPawn2;

    @BeforeEach
    void setUp() {
        // Initialize white and black pawns
        whitePawn1 = new Pawn(1, 1, Color.WHITE); // White pawns start from row 1
        whitePawn2 = new Pawn(3, 1, Color.WHITE); // White pawns start from row 1
        blackPawn1 = new Pawn(6, 1, Color.BLACK); // Black pawns start from row 6
        blackPawn2 = new Pawn(4, 1, Color.BLACK); // Black pawns start from row 6
    }

    @Test
    void testGetRow() {
        assertEquals(1, whitePawn1.getRow());
        assertEquals(3, whitePawn2.getRow());
        assertEquals(6, blackPawn1.getRow());
        assertEquals(4, blackPawn2.getRow());
    }

    @Test
    void testGetColumn() {
        assertEquals(1, whitePawn1.getColumn());
        assertEquals(1, whitePawn2.getColumn());
        assertEquals(1, blackPawn1.getColumn());
        assertEquals(1, blackPawn2.getColumn());
    }

    @Test
    void testGetColor() {
        assertEquals(Color.WHITE, whitePawn1.getColor());
        assertEquals(Color.WHITE, whitePawn2.getColor());
        assertEquals(Color.BLACK, blackPawn1.getColor());
        assertEquals(Color.BLACK, blackPawn2.getColor());
    }

    @Test
    void testCanMove() {
        //valid case
        assertTrue(whitePawn1.canMove(3, 1), "White pawn should be able to move two squares ahead on its first move"); // Test initial double move
        assertTrue(blackPawn1.canMove(4, 1), "Black pawn should be able to move two squares ahead on its first move"); // Test initial double move
        assertTrue(whitePawn2.canMove(4, 1), "White pawn should be able to move one square ahead"); // Test normal single move
        assertTrue(blackPawn2.canMove(3, 1), "Black pawn should be able to move one square ahead"); // Test normal single move
        //invalid case
        assertFalse(whitePawn1.canMove(0, 1), "Pawns cannot move backward"); // Test move backward
        assertFalse(blackPawn1.canMove(7, 1), "Pawns cannot move backward"); // Test move backward
        assertFalse(whitePawn2.canMove(2, 1), "Pawns cannot move backward"); // Test move backward
        assertFalse(blackPawn2.canMove(5, 1), "Pawns cannot move backward"); // Test move backward
        assertFalse(whitePawn1.canMove(1, 1), "Pawns cannot stay in the same position");// Test move to the same position
        assertFalse(blackPawn1.canMove(3, 1), "Pawns cannot stay in the same position");// Test move to the same position
        assertThrows(IllegalArgumentException.class, () -> whitePawn2.canMove(-1, -7), "Moving out of bounds should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> blackPawn2.canMove(8, 3), "Moving out of bounds should throw IllegalArgumentException");
    }

    @Test
    void testCanKill() {
        // Assuming enemy pieces are placed diagonally from the pawns
        ChessPiece enemyPieceForWhite = new Pawn(2, 2, Color.BLACK);
        ChessPiece enemyPieceForBlack = new Pawn(5, 0, Color.WHITE);

        // valid case
        assertTrue(whitePawn1.canKill(enemyPieceForWhite), "White pawn should be able to kill diagonally");
        assertTrue(blackPawn1.canKill(enemyPieceForBlack), "Black pawn should be able to kill diagonally");

        // invalid case
        assertFalse(whitePawn1.canKill(new Pawn(2, 1, Color.BLACK)), "Pawns cannot kill straight ahead");
        assertFalse(blackPawn1.canKill(new Pawn(5, 1, Color.WHITE)), "Pawns cannot kill straight ahead");
        assertFalse(whitePawn1.canKill(new Pawn(2, 2, Color.WHITE)), "Pawns cannot kill pieces of the same color");
    }

    @Test
    void testToString() {
        assertEquals("Pawn {color=WHITE, row=1, column=1}", whitePawn1.toString(), "toString() method should return the correct format");
        assertEquals("Pawn {color=BLACK, row=6, column=1}", blackPawn1.toString(), "toString() method should return the correct format");
    }
}