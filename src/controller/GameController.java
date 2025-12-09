package controller;

import fri.shapesge.Manager;
import model.*;
import view.*;

/**
 * Controls the Minesweeper game logic and coordinates interactions between
 * the model ({@link Minefield}, {@link Cell}, {@link Timer}) and the view ({@link Renderer}).
 * Handles user input, game state updates, and rendering of game elements.
 */
public class GameController {
    private Minefield minefield;
    private Timer timer = new Timer();
    private GameState gameState;
    private Renderer renderer = new Renderer();
    private Manager manager;
    private int[] minefieldInfo;
    private boolean firstClickDone = false;
    // temp constants, next feat user input
    private final int numberOfMines = 15;
    private final int fieldWidth = 10;
    private final int fieldHeight = 10;

    private int flaggedCells = 0;

    /**
     * Initializes the game controller, sets up the manager, and starts a new game.
     */
    public GameController() {
        this.manager = new Manager();
        manager.manageObject(this);

        this.resetGame();
    }

    /**
     * Translates canvas coordinates to minefield cell indices.
     *
     * @param x x-coordinate on canvas
     * @param y y-coordinate on canvas
     * @return integer array {xIndex, yIndex} or null if click is out of bounds
     */
    private int[] translateClick(int x, int y) {
        if (x < this.minefieldInfo[0] || y < this.minefieldInfo[1]) {
            return null;
        }

        int xIndex = (x - this.minefieldInfo[0]) / this.minefieldInfo[2];
        int yIndex = (y - this.minefieldInfo[1]) / this.minefieldInfo[2];

        if (xIndex >= this.minefield.getWidth() || yIndex >= this.minefield.getHeight()) {
            return null;
        }

        return new int[] {xIndex, yIndex};
    }

    /**
     * Handles left-click input on the canvas.
     * Reveals the clicked cell and triggers game logic such as mine generation
     * on first click, checking for death or win conditions.
     *
     * @param x x-coordinate on canvas
     * @param y y-coordinate on canvas
     */
    public void leftClick(int x, int y) {
        int[] arr = this.translateClick(x, y);

        if (arr == null) {
            return;
        }

        System.out.printf("LEFT [%d, %d] -> [%d, %d]%n", x, y, arr[0], arr[1]);

        Cell target = this.minefield.getCell(arr[0], arr[1]);
        if (!target.isRevealed() && this.gameState == GameState.RUNNING) {
            if (!this.firstClickDone) {
                this.firstClickDone = true;
                timer.start();
                this.renderer.updateMinesCount(this.flaggedCells, this.numberOfMines);
                this.minefield.generateMines(this.numberOfMines, arr[0] + arr[1] * this.minefield.getWidth());
                System.out.println(this.minefield.countMines());
            }

            if (this.minefield.revealCell(arr[0], arr[1]) == RevealResult.DEAD) {
                this.lose();
            } else if (this.flaggedCells == this.numberOfMines && this.minefield.checkWin()) {
                this.win();
            }

            this.flaggedCells = this.minefield.getNumberOfFlaggedCells();
            this.renderer.updateMinesCount(this.flaggedCells, this.numberOfMines);
            this.renderer.drawMinefield(this.minefield);
        }
    }

    /**
     * Handles right-click input on the canvas.
     * Toggles a flag on the clicked cell and updates the mines counter.
     *
     * @param x x-coordinate on canvas
     * @param y y-coordinate on canvas
     */
    public void rightClick(int x, int y) {
        int[] arr = this.translateClick(x, y);

        if (arr == null || this.gameState != GameState.RUNNING) {
            return;
        }

        System.out.printf("RIGHT [%d, %d] -> [%d, %d]%n", x, y, arr[0], arr[1]);

        Cell target = this.minefield.getCell(arr[0], arr[1]);

        if (target.isRevealed()) {
            return;
        }

        target.toggleFlag();
        this.renderer.updateCell(this.minefieldInfo[0] + (arr[0] * this.minefieldInfo[2]),
                this.minefieldInfo[1] + (arr[1] * this.minefieldInfo[2]),
                this.minefieldInfo[2], target);
        this.flaggedCells += target.isFlagged() ? 1 : -1;
        this.renderer.updateMinesCount(this.flaggedCells, this.numberOfMines);

        if (this.flaggedCells == this.numberOfMines && this.minefield.checkWin()) {
            this.win();
        }
    }

    /**
     * Resets the game state, timer, minefield, and renderer.
     */
    public void resetGame() {
        System.out.printf("R -> reset game%n");
        this.timer.reset();
        this.minefield = new Minefield(this.fieldWidth, this.fieldHeight);
        this.gameState = GameState.RUNNING;
        this.firstClickDone = false;
        this.renderer.drawDefaultBar();
        this.minefieldInfo = this.renderer.drawMinefield(this.minefield);
        this.flaggedCells = 0;
    }

    /**
     * Updates the visual timer display.
     * Should be called periodically during a running game.
     */
    public void updateTimer() {
        if (this.gameState == GameState.RUNNING) {
            this.renderer.updateTimer(this.timer.getElapsedTime());
        }
    }

    /**
     * Marks the game as won, updates the renderer, and stops the timer.
     */
    private void win() {
        this.gameState = GameState.WIN;
        this.renderer.updateGameState(this.gameState);
        this.timer.stop();
    }

    /**
     * Marks the game as lost, updates the renderer, and stops the timer.
     */
    private void lose() {
        this.gameState = GameState.LOSE;
        this.renderer.updateGameState(this.gameState);
        this.timer.stop();
    }
}