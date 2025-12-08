package view;

import fri.shapesge.Rectangle;
import model.Cell;
import model.GameState;
import model.Minefield;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles rendering of the Minesweeper game board, top bar, and individual cells.
 * Uses {@link VisualFactory} to generate visual elements and {@link VisualWrapper}
 * for consistent visibility control.
 */
public class Renderer {
    private final int canvasWidth = 600;
    private final int canvasHeight = 600;
    private final int topBarHeight = 90;
    private final int defaultMargin = 5;
    private final int fieldWidth = this.canvasWidth - this.defaultMargin * 2;
    private final int fieldHeight = this.canvasHeight - this.defaultMargin * 3 - topBarHeight;
    private final int topBarChildrenSize = 50;
    private final int timerX = 20;
    private final int timerY = 22;
    private final int gameStateX = 275;
    private final int gameStateY = 22;
    private final int mineCounterX = 440;
    private final int mineCounterY = 22;

    /**
     * Draws the default top bar including timer, game status, and mines counter.
     */
    public void drawDefaultBar() {
        Rectangle bg = new Rectangle(this.defaultMargin, this.defaultMargin);
        bg.changeColor("blue");
        bg.changeSize(this.canvasWidth - this.defaultMargin * 2, this.topBarHeight);
        bg.makeVisible();

        for (VisualWrapper v : VisualFactory.createTimer(this.timerX, this.timerY, this.topBarChildrenSize, 0)) {
            v.makeVisible();
        }

        for (VisualWrapper v : VisualFactory.createStatus(this.gameStateX, this.gameStateY, this.topBarChildrenSize, GameState.RUNNING)) {
            v.makeVisible();
        }

        for (VisualWrapper v : VisualFactory.createMinesCounter(this.mineCounterX, this.mineCounterY, this.topBarChildrenSize, 0, 0)) {
            v.makeVisible();
        }
    }

    /**
     * Draws the full minefield with all cells according to their state.
     *
     * @param minefield the minefield to draw
     * @return an array of three integers: { startX, startY, cellSize } used for layout
     */
    public int[] drawMinefield(Minefield minefield) {
        int startX = this.defaultMargin;
        int startY = this.topBarHeight + this.defaultMargin * 2;

        Rectangle bg = new Rectangle(startX, startY);
        bg.changeSize(this.fieldWidth, this.fieldHeight);
        bg.changeColor("red");
        bg.makeVisible();

        int cellColumns = minefield.getWidth();
        int cellRows = minefield.getHeight();
        int cellSize = Math.min(this.fieldWidth / cellColumns, this.fieldHeight / cellRows);
        int realStartX = startX + (this.fieldWidth - cellColumns * cellSize) / 2;
        int realStartY = startY + (this.fieldHeight - cellRows * cellSize) / 2;
        Cell[][] cells = minefield.getCells();

        for (int y = 0; y < cellRows; y++) {
            for (int x = 0; x < cellColumns; x++) {

                Cell temp = cells[y][x];
                int px = realStartX + x * cellSize;
                int py = realStartY + y * cellSize;

                List<VisualWrapper> cellShape;

                if (temp.isRevealed()) {
                    cellShape = temp.isMine()
                            ? VisualFactory.createMineCell(px, py, cellSize)
                            : VisualFactory.createRevealedCell(px, py, cellSize, temp.getNeighbouringMines());
                } else if (temp.isFlagged()) {
                    cellShape = VisualFactory.createFlaggedCell(px, py, cellSize);
                } else {
                    cellShape = VisualFactory.createCell(px, py, cellSize);
                }

                for (VisualWrapper v : cellShape) {
                    v.makeVisible();
                }
            }
        }

        return new int[] { realStartX, realStartY, cellSize };
    }

    /**
     * Updates the visual timer display.
     *
     * @param elapsedSeconds elapsed time in seconds
     */
    public void updateTimer(int elapsedSeconds) {
        for (VisualWrapper v : VisualFactory.createTimer(this.timerX, this.timerY, this.topBarChildrenSize, elapsedSeconds)) {
            v.makeVisible();
        }
    }

    /**
     * Updates the visual representation of the game state (face).
     *
     * @param gameState the current game state
     */
    public void updateGameState(GameState gameState) {
        for (VisualWrapper v : VisualFactory.createStatus(this.gameStateX, this.gameStateY, this.topBarChildrenSize, gameState)) {
            v.makeVisible();
        }
    }

    /**
     * Updates the visual mines counter.
     *
     * @param minesFlagged number of mines flagged
     * @param minesTotal   total number of mines
     */
    public void updateMinesCount(int minesFlagged, int minesTotal) {
        for (VisualWrapper v : VisualFactory.createMinesCounter(this.mineCounterX, this.mineCounterY, this.topBarChildrenSize, minesFlagged, minesTotal)) {
            v.makeVisible();
        }
    }

    /**
     * Updates the visual representation of a single cell.
     *
     * @param x    x-coordinate of the cell on the canvas
     * @param y    y-coordinate of the cell on the canvas
     * @param size size of the cell in pixels
     * @param cell the cell state to render
     */
    public void updateCell(int x, int y, int size, Cell cell) {
        List<VisualWrapper> cellShape;

        if (cell.isRevealed()) {
            cellShape = cell.isMine()
                    ? VisualFactory.createMineCell(x, y, size)
                    : VisualFactory.createRevealedCell(x, y, size, cell.getNeighbouringMines());
        } else if (cell.isFlagged()) {
            cellShape = VisualFactory.createFlaggedCell(x, y, size);
        } else {
            cellShape = VisualFactory.createCell(x, y, size);
        }

        for (VisualWrapper v : cellShape) {
            v.makeVisible();
        }
    }
}