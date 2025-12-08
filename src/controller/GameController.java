package controller;

import fri.shapesge.Manager;
import model.*;
import view.*;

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

    public GameController() {
        this.manager = new Manager();
        manager.manageObject(this);

        this.resetGame();
    }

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
            }

            if (target.isFlagged()) {
                this.flaggedCells --;
                this.renderer.updateMinesCount(this.flaggedCells, this.numberOfMines);
            }

            if (this.minefield.revealCell(arr[0], arr[1]) == RevealResult.DEAD) {
                this.lose();
            } else if (this.flaggedCells == this.numberOfMines && this.minefield.checkWin()) {
                this.win();
            }

            this.renderer.drawMinefield(this.minefield);
        }
    }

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

    public void updateTimer() {
        if (this.gameState == GameState.RUNNING) {
            this.renderer.updateTimer(this.timer.getElapsedTime());
        }
    }

    private void win() {
        this.gameState = GameState.WIN;
        this.renderer.updateGameState(this.gameState);
        this.timer.stop();
    }

    private void lose() {
        this.gameState = GameState.LOSE;
        this.renderer.updateGameState(this.gameState);
        this.timer.start();
    }
}