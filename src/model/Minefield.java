package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Minefield {
    private static final Random random = new Random();
    private int width;
    private int height;
    private Cell[][] cells;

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

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public Cell[][] getCells() {
        Cell[][] copy = new Cell[this.height][this.width];
        for (int y = 0; y < this.height; y++) {
            for (int x = 0; x < this.width; x++) {
                copy[y][x] = this.cells[y][x].copy();
            }
        }

        return copy;
    }

    public Cell getCell(int row, int col) {
        return  this.cells[row][col];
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
            this.cells[i / this.width][i % this.width].setIsMine(cells[i]);
        }

        this.updateNeighbours();
    }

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


    public boolean checkWin() {
        boolean win = false;
        for (Cell[] row : this.cells ) {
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