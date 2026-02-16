// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;


/**
 * Represents a Rook chess piece. This class extends {@link AbstractChessPiece} and
 * implements the specific movement behavior of a Rook on a chessboard.
 * A Rook can move any number of squares along the rank or file on which it stands,
 * but cannot jump over other pieces.
 */
public class Rook extends AbstractChessPiece {

    /**
     * Constructs a Rook with the specified position and color.
     *
     * @param row the row position of the Rook (0-7).
     * @param column the column position of the Rook (0-7).
     * @param color the color of the Rook.
     */
    public Rook(int row, int column, Color color){
        super(row, column, color);
    }

    /**
     * Determines if the Rook can move to the specified position on the chessboard.
     * The move is considered valid if it is within the board's bounds, not to its current position,
     * and it is either along the same row or the same column as the Rook's current position.
     *
     * @param row the destination row for the Rook's move.
     * @param col the destination column for the Rook's move.
     * @return true if the move is valid; false otherwise.
     * @throws IllegalArgumentException if the destination row or column is not between 0 and 7.
     */
    @Override
    public boolean canMove(int row, int col) {
        checkRange(row, col);
        if (this.row == row && this.column == col) {
            return false;
        }
        return this.row == row || this.column == col;
    }

    /**
     * Returns a string representation of the Rook, including its color, row, and column.
     *
     * @return A string that describes the Rook's color, position (row and column).
     */
    @Override
    public String toString() {
        return String.format("Rook {color=%s, row=%d, column=%d}", color, row, column);
    }
}
