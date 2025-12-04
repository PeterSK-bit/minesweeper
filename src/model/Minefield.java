package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Minefield {
    private static final Random random = new Random();
    private int width;
    private int height;
    private List<List<Cell>> cells;

    public Minefield(int width, int height, List<List<Cell>>  cells) {
        if (width < 1 || height < 1) {
            throw new IllegalArgumentException("Width and height mus be greater than 0.");
        }

        if (cells == null) {
            throw new IllegalArgumentException("Cells cannot be null.");
        }

        if (cells.size() != height) {
            throw new IllegalArgumentException("List has wrong dimensions (height mismatch).");
        }

        for (List<Cell> row : cells) {
            if (row.size() != width) {
                throw new IllegalArgumentException("List has wrong dimensions (row width mismatch).");
            }
        }

        this.width = width;
        this.height = height;
        this.cells = cells;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public List<List<Cell>> getCells() {
        List<List<Cell>> copy = new ArrayList<>();
        for (List<Cell> row : this.cells) {
            copy.add(new ArrayList<>(row));
        }

        return copy;
    }

    public Cell getCell(int row, int col) {
        return  this.cells.get(row).get(col);
    }

    public void generateMines(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Mine count cannot be smaller than 0.");
        }

        int total = this.width * this.height;

        if (count > total) {
            throw new IllegalArgumentException(String.format("Mine count (%d) exceeds available cells (%d).", count, total));
        }

        // Fisher–Yates shuffle on a flattened list
        boolean[] cells = new boolean[total];

        for (int i = 0; i < count; i ++) {
            cells[i] = true;
        }

        for (int i = total - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            boolean temp = cells[i];
            cells[i] = cells[j];
            cells[j] = temp;
        }

        for (int i = 0; i < total; i++) {
            this.cells.get(i / this.width).get(i % this.width).setIsMine(cells[i]);
        }
    }

    public boolean checkWin() {
        boolean win = false;
        for (List<Cell> row : this.cells ) {
            for (Cell cell : row) {
                win = ((cell.isMine() && !(cell.isRevealed())) || (!(cell.isMine() && cell.isRevealed())));
            }
            if (win == false) {
                break;
            }
        }
        return win;
    }

    public void toggleFlag(int x, int y) {
        this.getCell(x, y).toggleFlag();
    }

    public RevealResult revealCell(int x, int y) {
        this.getCell(x, y).reveal();
        if (this.getCell(x, y).isMine()) {
            return RevealResult.DEAD;
        }
        return  RevealResult.SAFE;
    }
}