package model;

/**
 * Result of revealing a cell in the minefield.
 */
public enum RevealResult {
    /**
     * The revealed cell is safe (not a mine).
     */
    SAFE,
    /**
     * The revealed cell contains a mine and results in game over.
     */
    DEAD;
}
