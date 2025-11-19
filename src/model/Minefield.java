package model;

import java.util.List;

class Minefield {
    private int width;
    private int height;
    private List<List<Cell>> cells;

    Minefield(int width, int height, List<List<Cell>>  cells) {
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
}