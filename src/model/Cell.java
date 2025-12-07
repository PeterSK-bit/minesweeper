package model;

public class Cell {
    private boolean isMine;
    private boolean isRevealed;
    private boolean isFlagged;
    private int neighbouringMines;

    public Cell() {
        this.isMine = false;
        this.isFlagged = false;
        this.isRevealed = false;
        this.neighbouringMines = 0;
    }

    public void reveal() {
        this.isRevealed = true;
    }

    public void toggleFlag() {
        this.isFlagged = !this.isFlagged;
    }

    public void setNeighbouringMines(int count) {
        if (count < 0 || count > 8) {
            throw new IllegalArgumentException(
                    String.format("Mine count (%d) out of the range <0;8>%n", count)
            );
        }

        this.neighbouringMines = count;
    }

    public void setIsMine(boolean state) {
        this.isMine = state;
    }

    public boolean isMine() {
        return this.isMine;
    }

    public int getNeighbouringMines() {
        return this.neighbouringMines;
    }

    public boolean isFlagged() {
        return this.isFlagged;
    }

    public boolean isRevealed() {
        return this.isRevealed;
    }

    public Cell copy() {
        Cell c = new Cell();
        c.isMine = this.isMine;
        c.isFlagged = this.isFlagged;
        c.isRevealed = this.isRevealed;
        c.neighbouringMines = this.neighbouringMines;
        return c;
    }
}