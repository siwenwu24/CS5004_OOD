// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;


/**
 * Represents a Knight chess piece. This class extends {@link AbstractChessPiece} and
 * implements the specific movement behavior of a Knight on a chessboard.
 * A Knight moves in an L-shape: it can move two squares vertically and one square horizontally,
 * or two squares horizontally and one square vertically.
 */
public class Knight extends AbstractChessPiece {

    /**
     * Constructs a Knight with the specified position and color.
     *
     * @param row the row position of the Knight (0-7).
     * @param column the column position of the Knight (0-7).
     * @param color the color of the Knight.
     */
    public Knight(int row, int column, Color color) {
        super(row, column, color);
    }

    /**
     * Determines if the Knight can move to the specified position on the chessboard.
     * The move is considered valid if it is within the board's bounds, not to its current position,
     * and it adheres to the Knight's unique movement pattern.
     *
     * @param row the destination row for the Knight's move.
     * @param col the destination column for the Knight's move.
     * @return true if the move is valid; false otherwise.
     * @throws IllegalArgumentException if the destination row or column is not between 0 and 7.
     */
    @Override
    public boolean canMove(int row, int col) {
        checkRange(row, col);
        if (this.row == row && this.column == col) {
            return false;
        }
        return ( (Math.abs(row-this.row) == 2 && Math.abs(col-this.column) == 1) || (Math.abs(row-this.row) == 1 && Math.abs(col-this.column) == 2));
    }


    /**
     * Returns a string representation of the Knight, including its color, row, and column.
     *
     * @return A string that describes the Knight's color, position (row and column).
     */
    @Override
    public String toString() {
        return String.format("Knight {color=%s, row=%d, column=%d}", color, row, column);
    }

}