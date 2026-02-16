// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;


/**
 * Represents a Bishop chess piece. This class extends {@link AbstractChessPiece} and
 * implements specific movement behavior of a Bishop on a chessboard.
 * A Bishop can move diagonally any number of squares without jumping over other pieces.
 */
public class Bishop extends AbstractChessPiece {

    /**
     * Constructs a Bishop with the specified position and color.
     *
     * @param row the row position of the Bishop (0-7).
     * @param column the column position of the Bishop (0-7).
     * @param color the color of the Bishop.
     */
    public Bishop(int row, int column, Color color) {
        super(row, column, color);
    }


    /**
     * Determines if the Bishop can move to the specified position on the chessboard.
     * The move is considered valid if it is within the board's bounds and
     * follows the Bishop's movement pattern of moving diagonally.
     *
     * @param row the destination row for the Bishop's move.
     * @param col the destination column for the Bishop's move.
     * @return true if the move is valid; false otherwise.
     * @throws IllegalArgumentException if the destination row or column is not between 0 and 7.
     */
    @Override
    public boolean canMove(int row, int col) {
        checkRange(row, col);
        if (this.row == row && this.column == col) {
            return false;
        }
        return Math.abs(row-this.row) == Math.abs(col-this.column);
    }

    /**
     * Returns a string representation of the Bishop, including its color, row, and column.
     *
     * @return A string that describes the Bishop's color, position (row and column).
     */
    @Override
    public String toString() {
        return String.format("Bishop {color=%s, row=%d, column=%d}", color, row, column);
    }


}