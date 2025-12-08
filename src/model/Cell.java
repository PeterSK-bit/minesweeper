package model;

/**
 * Represents a single cell in a Minesweeper grid.
 * A cell may contain a mine, track its neighbouring mines,
 * and store its revealed/flagged state.
 */
public class Cell {
    private boolean isMine;
    private boolean isRevealed;
    private boolean isFlagged;
    private int neighbouringMines;

    /**
     * Creates a new unrevealed, unflagged, non-mine cell
     * with zero neighbouring mines.
     */
    public Cell() {
        this.isMine = false;
        this.isFlagged = false;
        this.isRevealed = false;
        this.neighbouringMines = 0;
    }

    /**
     * Reveals the cell. Does nothing if already revealed.
     */
    public void reveal() {
        this.isRevealed = true;
    }

    /**
     * Toggles the flagged state of the cell.
     * Flags are used by the player to mark suspected mines.
     */
    public void toggleFlag() {
        this.isFlagged = !this.isFlagged;
    }

    /**
     * Sets the number of neighbouring mines.
     *
     * @param count number of adjacent mines (0–8)
     * @throws IllegalArgumentException if the count is outside the allowed range
     */
    public void setNeighbouringMines(int count) {
        if (count < 0 || count > 8) {
            throw new IllegalArgumentException(
                    String.format("Mine count (%d) out of the range <0;8>%n", count)
            );
        }

        this.neighbouringMines = count;
    }

    /**
     * Marks this cell as containing a mine or not.
     *
     * @param state true if the cell contains a mine, false otherwise
     */
    public void setIsMine(boolean state) {
        this.isMine = state;
    }

    /**
     * @return true if this cell contains a mine
     */
    public boolean isMine() {
        return this.isMine;
    }

    /**
     * @return number of mines surrounding this cell (0–8)
     */
    public int getNeighbouringMines() {
        return this.neighbouringMines;
    }

    /**
     * @return true if the cell is flagged by the player
     */
    public boolean isFlagged() {
        return this.isFlagged;
    }

    /**
     * @return true if the cell has been revealed
     */
    public boolean isRevealed() {
        return this.isRevealed;
    }

    /**
     * Creates a deep copy of this cell.
     *
     * @return a new Cell instance with identical internal state
     */
    public Cell copy() {
        Cell c = new Cell();
        c.isMine = this.isMine;
        c.isFlagged = this.isFlagged;
        c.isRevealed = this.isRevealed;
        c.neighbouringMines = this.neighbouringMines;
        return c;
    }
}