package model;

/**
 * Represents the current state of a Minesweeper game.
 */
public enum GameState {
    /**
     * Game is active and awaiting player actions.
     */
    RUNNING,

    /**
     * Game is temporarily halted.
     */
    PAUSE,

    /**
     * Player has triggered a mine and lost.
     */
    LOSE,

    /**
     * Player has successfully revealed all non-mine cells and flagged mines.
     */
    WIN
}
