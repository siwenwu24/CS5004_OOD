// CS5004 Project2 Chess Pieces
// Feb 19 2024
// Created and implemented by Siwen Wu

package chess;

/**
 * Abstract class representing a chess piece. This class provides the common
 * functionality for all chess pieces, including storing the piece's position (row and column) and its color.
 * and basic interaction capabilities like checking the potential for one piece to capture another.
 * It enforces that the position must be within a valid range for a chessboard.
 */
public abstract class AbstractChessPiece implements ChessPiece {

    // Row position of the chess piece on the chessboard
    protected int row;
    // Column position of the chess piece on the chessboard
    protected int column;
    // Color of the chess piece (BLACK or WHITE)
    protected Color color;


    /**
     * Constructs a chess piece with the specified position and color.
     *
     * @param row the row position of the chess piece (0-7)
     * @param column the column position of the chess piece (0-7)
     * @param color the color of the chess piece
     * @throws IllegalArgumentException if the row or column is not between 0 and 7 (inclusive)
     */
    public AbstractChessPiece(int row, int column, Color color){
        if( row < 0 || row > 7 || column < 0 || column > 7){
            throw new IllegalArgumentException("row and column must be integer between 0 and 7");
        }
        this.row = row;
        this.column = column;
        this.color =color;
    }

    /**
     * Returns the row position of this chess piece on the chessboard.
     *
     * @return the row position of this chess piece
     */
    @Override
    public int getRow() {return this.row;}


    /**
     * Returns the column position of this chess piece on the chessboard.
     *
     * @return the column position of this chess piece
     */
    @Override
    public int getColumn() {return this.column;}


    /**
     * Returns the color of this chess piece.
     *
     * @return the color of this chess piece
     */
    @Override
    public Color getColor() {return this.color;}


    /**
     * Determines if this piece can move in such a way as to capture or kill another
     * chess piece. This is a general capability that must be further defined by
     * subclasses based on the specific movement patterns of each chess piece type.
     *
     * @param piece the chess piece that is the target of the potential kill.
     * @return true if this piece can move to the target piece's position to capture it,
     *         and if the target piece is of the opposite color; false otherwise.
     */
    @Override
    public boolean canKill(ChessPiece piece){
        return (this.canMove(piece.getRow(),piece.getColumn()) && this.color!=piece.getColor());
    }


    /**
     * Checks if the specified row and column are within the valid range for a chessboard.
     * Valid row and column numbers must be integers between 0 and 7, inclusive.
     *
     * @param row The row number to check.
     * @param col The column number to check.
     * @throws IllegalArgumentException if either the row or column number is not within the 0 to 7 range,
     */
    protected void checkRange(int row, int col) throws IllegalArgumentException{
        if(row < 0 || row > 7 || col < 0 || col > 7) {
            throw new IllegalArgumentException("row and column must be integer between 0 and 7");
        }
    }

}
