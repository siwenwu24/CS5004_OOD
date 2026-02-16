// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;


/**
 * Represents a Queen chess piece. This class extends {@link AbstractChessPiece} and
 * implements the specific movement behavior of a Queen on a chessboard.
 * A Queen can move any number of squares along a rank, file, or diagonal, but cannot jump over other pieces.
 */
public class Queen extends AbstractChessPiece{

    /**
     * Constructs a Queen with the specified position and color.
     *
     * @param row the row position of the Queen (0-7).
     * @param column the column position of the Queen (0-7).
     * @param color the color of the Queen.
     */
    public Queen(int row, int column, Color color){
        super(row, column, color);
    }

    /**
     * Determines if the Queen can move to the specified position on the chessboard.
     * The move is considered valid if it is within the board's bounds, not to its current position,
     * and follows the Queen's movement pattern: horizontally, vertically, or diagonally.
     *
     * @param row the destination row for the Queen's move.
     * @param col the destination column for the Queen's move.
     * @return true if the move is valid; false otherwise.
     * @throws IllegalArgumentException if the destination row or column is not between 0 and 7.
     */
    @Override
    public boolean canMove(int row, int col) {
        checkRange(row, col);
        if (this.row == row && this.column == col) {
            return false;
        }
        return this.row == row || this.column == col || Math.abs(row-this.row) == Math.abs(col-this.column);
    }


    /**
     * Returns a string representation of the Queen, including its color, row, and column.
     *
     * @return A string that describes the Queen's color, position (row and column).
     */
    @Override
    public String toString() {
        return String.format("Queen {color=%s, row=%d, column=%d}", color, row, column);
    }
}
