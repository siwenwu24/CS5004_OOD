// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;


/**
 * Represents a Pawn chess piece. This class extends {@link AbstractChessPiece} and
 * implements the specific movement behavior of a Pawn on a chessboard.
 * Pawns have the unique ability to move forward one square, with the option to move two squares
 * from their starting position. Pawns capture diagonally, one square forward.
 */
public class Pawn extends AbstractChessPiece{

    /**
     * Constructs a Pawn with the specified position and color. Validates the initial position
     * based on the Pawn's color to ensure Pawns start from their correct positions.
     * White Pawns must start between rows 1 and 7, and Black Pawns between rows 0 and 6.
     *
     * @param row the row position of the Pawn (0-7).
     * @param column the column position of the Pawn (0-7).
     * @param color the color of the Pawn.
     * @throws IllegalArgumentException if the Pawn's initial position does not follow the rules
     * based on its color.
     */
    public Pawn(int row, int column, Color color){
        super(row, column, color);
        if( color == Color.WHITE && row < 1 ){
            throw new IllegalArgumentException("white pawn's row must be integer between 1 and 7");
        }
        if( color == Color.BLACK && row > 6 ){
            throw new IllegalArgumentException("black pawn's row must be integer between 0 and 6");
        }
    }


    /**
     * Determines if the Pawn can move to the specified position on the chessboard.
     * The move is considered valid if it is within the board's bounds, directly forward
     * (one or two squares from its starting position, and one square otherwise),
     * and does not involve diagonal movement unless capturing.
     *
     * @param row the destination row for the Pawn's move.
     * @param col the destination column for the Pawn's move.
     * @return true if the move is valid; false otherwise.
     * @throws IllegalArgumentException if the destination row or column is not between 0 and 7.
     */
    @Override
    public boolean canMove(int row, int col) {
        checkRange(row, col);
        if (this.color == Color.WHITE) {
            if (this.row == 1) {
                return this.column == col && (row - this.row == 1 || row - this.row == 2);
            } else {
                return this.column == col && row - this.row == 1;
            }
        } else {
            if (this.row == 6) {
                return this.column == col && (this.row - row == 1 || this.row - row == 2);
            } else {
                return this.column == col && this.row - row == 1;
            }
        }
    }


    /**
     * Determines if the Pawn can kill (capture) the specified chess piece.
     * A Pawn can kill another piece if it moves diagonally forward one square to the piece's position,
     * and the piece is of the opposite color.
     *
     * @param piece the chess piece to determine if it can be killed.
     * @return true if the Pawn can kill the specified piece; false otherwise.
     */
    @Override
    public boolean canKill(ChessPiece piece) {
        if (this.color == Color.BLACK) {
            return Math.abs(piece.getColumn() - this.column) == 1 && piece.getRow() - this.row == -1 && this.color != piece.getColor();
        } else {
            return Math.abs(piece.getColumn() - this.column) == 1 && piece.getRow() - this.row == 1 && this.color != piece.getColor();
        }
    }


    /**
     * Returns a string representation of the Pawn, including its color, row, and column.
     *
     * @return A string that describes the Pawn's color, position (row and column).
     */
    @Override
    public String toString() {
        return String.format("Pawn {color=%s, row=%d, column=%d}", color, row, column);
    }
}
