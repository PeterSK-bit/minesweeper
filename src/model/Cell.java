package model;

class Cell {
    private boolean isMine;
    private boolean isRevealed;
    private boolean isFlagged;
    private int neighbouringMines;

    Cell() {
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
            // TODO better handling
            System.out.printf("Mine count %d out of the range <0;8>%n", count);
            return;
        }

        this.neighbouringMines = count;
    }
}