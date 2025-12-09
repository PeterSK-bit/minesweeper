package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents a Minesweeper minefield consisting of a 2D grid of cells.
 * Provides mine generation, neighbour updates, reveal logic and win-checking.
 */
public class Minefield {
    private static final Random random = new Random();
    private int width;
    private int height;
    private Cell[][] cells;

    /**
     * Creates a new empty minefield with the given dimensions.
     * All cells are initialized as non-mine, unrevealed, and unflagged.
     *
     * @param width  number of columns (must be > 0)
     * @param height number of rows (must be > 0)
     * @throws IllegalArgumentException if width or height is less than 1
     */
    public Minefield(int width, int height) {
        if (width < 1 || height < 1) {
            throw new IllegalArgumentException("Width and height mus be greater than 0.");
        }

        this.width = width;
        this.height = height;
        this.cells = new Cell[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                this.cells[i][j] = new Cell();
            }
        }
    }

    /**
     * @return width of the minefield in cells
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * @return height of the minefield in cells
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Returns a deep copy of the cell grid to prevent external mutation.
     *
     * @return 2D array containing copies of all cells
     */
    public Cell[][] getCells() {
        Cell[][] copy = new Cell[this.height][this.width];
        for (int y = 0; y < this.height; y++) {
            for (int x = 0; x < this.width; x++) {
                copy[y][x] = this.cells[y][x].copy();
            }
        }

        return copy;
    }

    /**
     * Returns a reference to the cell at the given coordinates.
     * No copying is performed.
     *
     * @param x column index
     * @param y row index
     * @return the cell at (x, y)
     */
    public Cell getCell(int x, int y) {
        return  this.cells[y][x];
    }

    /**
     * Randomly generates mines in the minefield.
     * A specific cell index is excluded (typically the first clicked cell).
     *
     * @param count          number of mines to place
     * @param forbiddenIndex flattened index of the cell that must not contain a mine
     * @throws IllegalArgumentException if count < 0 or exceeds available cells
     */
    public void generateMines(int count, int forbiddenIndex) {
        if (count < 0) {
            throw new IllegalArgumentException("Mine count cannot be smaller than 0.");
        }

        int total = this.width * this.height;

        if (count > total) {
            throw new IllegalArgumentException(String.format("Mine count (%d) exceeds available cells (%d).", count, total));
        }

        // Fisher–Yates shuffle on a flattened list
        boolean[] cells = new boolean[total - 1];

        for (int i = 0; i < count; i ++) {
            cells[i] = true;
        }

        for (int i = total - 2; i > 0; i--) {
            int j = random.nextInt(i + 1);
            boolean temp = cells[i];
            cells[i] = cells[j];
            cells[j] = temp;
        }

        int src = 0;
        for (int i = 0; i < total; i++) {
            if (i == forbiddenIndex) {
                this.cells[i / width][i % width].setIsMine(false);
            } else {
                this.cells[i / width][i % width].setIsMine(cells[src++]);
            }
        }

        this.updateNeighbours();
    }

    /**
     * Recalculates neighbouring mine counts for every non-mine cell.
     * Uses 8-direction adjacency.
     */
    private void updateNeighbours() {
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int y = 0; y < this.height; y++) {
            for (int x = 0; x < this.width; x++) {

                if (this.cells[y][x].isMine()) {
                    continue;
                }

                int count = 0;

                for (int i = 0; i < 8; i++) {
                    int nx = x + dx[i];
                    int ny = y + dy[i];

                    if (nx < 0 || ny < 0 || nx >= this.width || ny >= this.height) {
                        continue;
                    }

                    if (this.cells[ny][nx].isMine()) {
                        count++;
                    }
                }

                this.cells[y][x].setNeighbouringMines(count);
            }
        }
    }

    /**
     * Checks if the game is won.
     * A win occurs when all non-mine cells are revealed.
     *
     * @return true if the player has revealed all safe cells
     */
    public boolean checkWin() {
        for (Cell[] row : this.cells ) {
            for (Cell cell : row) {
                if (!cell.isMine() && !cell.isRevealed()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Toggles the flagged state of a specific cell.
     *
     * @param x column index
     * @param y row index
     */
    public void toggleFlag(int x, int y) {
        this.cells[y][x].toggleFlag();
    }

    /**
     * Reveals a cell and performs a flood-fill style expansion
     * if the cell has zero neighbouring mines.
     *
     * @param x column index
     * @param y row index
     * @return DEAD if the revealed cell is a mine, otherwise SAFE
     */
    public RevealResult revealCell(int x, int y) {
        this.cells[y][x].reveal();
        if (this.cells[y][x].isMine()) {
            return RevealResult.DEAD;
        }

        if (this.cells[y][x].getNeighbouringMines() == 0) {
            int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
            int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

            for (int i = 0; i < 8; i++) {
                int nX = x + dx[i];
                int nY = y + dy[i];

                if (nX >= 0 && nX < this.width && nY >= 0 && nY < this.height && !this.cells[nY][nX].isRevealed()) {
                    this.revealCell(nX, nY);
                }
            }
        }

        return RevealResult.SAFE;
    }

    public int getNumberOfFlaggedCells() {
        int c = 0;

        for (Cell[] line : this.cells) {
            for (Cell cell : line) {
                if (cell.isFlagged() && !cell.isRevealed()) {
                    c++;
                }
            }
        }

        return c;
    }

    public int countMines() {
        int c = 0;

        for (Cell[] line : this.cells) {
            for (Cell cell : line) {
                if (cell.isMine()) {
                    c++;
                }
            }
        }

        return c;
    }
}