// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;


/**
 * Represents a King chess piece. This class extends {@link AbstractChessPiece} and
 * implements the specific movement behavior of a King on a chessboard.
 * A King can move exactly one square horizontally, vertically, or diagonally.
 */
public class King extends AbstractChessPiece{

    /**
     * Constructs a King with the specified position and color.
     *
     * @param row the row position of the King (0-7).
     * @param column the column position of the King (0-7).
     * @param color the color of the King.
     */
    public King(int row, int column, Color color){
        super(row, column, color);
    }


    /**
     * Determines if the King can move to the specified position on the chessboard.
     * The move is considered valid if it is within the board's bounds, not to its current position,
     * and the move is to a square that is one square away horizontally, vertically, or diagonally.
     *
     * @param row the destination row for the King's move.
     * @param col the destination column for the King's move.
     * @return true if the move is valid; false otherwise.
     * @throws IllegalArgumentException if the destination row or column is not between 0 and 7.
     */
    @Override
    public boolean canMove(int row, int col) {
        checkRange(row, col);
        if (this.row == row && this.column == col) {
            return false;
        }
        return Math.abs(col-this.column) <= 1 && Math.abs(row-this.row) <= 1 ;
    }

    /**
     * Returns a string representation of the King, including its color, row, and column.
     *
     * @return A string that describes the King's color, position (row and column).
     */
    @Override
    public String toString() {
        return String.format("King {color=%s, row=%d, column=%d}", color, row, column);
    }

}
