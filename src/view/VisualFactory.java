package  view;

import fri.shapesge.*;
import model.GameState;

import java.lang.reflect.Method;
import java.util.ArrayList;

import java.util.List;

/**
 * Factory class for creating visual representations of game elements using ShapesGE library.
 * All returned objects are wrapped in {@link VisualWrapper} for uniform handling.
 */
public class VisualFactory {

    /**
     * Creates the visual representation of a basic unrevealed cell.
     *
     * @param x    x-coordinate of the cell
     * @param y    y-coordinate of the cell
     * @param size size of the cell in pixels
     * @return a list of {@link VisualWrapper} representing the cell
     * @throws IllegalArgumentException if x, y, or size is negative
     */
    public static List<VisualWrapper> createCell(int x, int y, int size) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        final double BG_RATIO = 0.9;

        List<VisualWrapper> shape = new ArrayList<VisualWrapper>();

        Rectangle bg0 = new Rectangle(x, y);
        bg0.changeColor("#b3aaaa");
        bg0.changeSize(size, size);
        shape.add(new VisualWrapper(bg0));

        final int BG1_X = (int)(x + (size * ((1 - BG_RATIO) / 2)));
        final int BG1_Y = (int)(y + (size * ((1 - BG_RATIO) / 2)));

        Rectangle bg1 = new Rectangle(BG1_X, BG1_Y);
        bg1.changeColor("#cccccc");
        bg1.changeSize((int)(size * BG_RATIO), (int)(size * BG_RATIO));;
        shape.add(new VisualWrapper(bg1));

        return shape;
    }

    /**
     * Creates the visual representation of a flagged cell.
     *
     * @param x    x-coordinate of the cell
     * @param y    y-coordinate of the cell
     * @param size size of the cell in pixels
     * @return a list of {@link VisualWrapper} representing the flagged cell
     * @throws IllegalArgumentException if x, y, or size is negative
     */
    public static List<VisualWrapper> createFlaggedCell(int x, int y, int size) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        final double BG_RATIO = 0.9;
        final double POLE_WIDTH_RATIO = 0.1;
        final double POLE_HEIGHT_RATIO = 0.5;
        final double BASE_WIDTH_RATIO = 0.3;
        final double BASE_HEIGHT_RATIO = 0.1;
        final double FLAG_WIDTH_RATIO = 0.3;
        final double FLAG_HEIGHT_RATIO = 0.2;

        List<VisualWrapper> shape = new ArrayList<VisualWrapper>();

        Rectangle bg0 = new Rectangle(x, y);
        bg0.changeColor("#b3aaaa");
        bg0.changeSize(size, size);
        shape.add(new VisualWrapper(bg0));

        final int BG1_X = (int)(x + (size * ((1 - BG_RATIO) / 2)));
        final int BG1_Y = (int)(y + (size * ((1 - BG_RATIO) / 2)));

        Rectangle bg1 = new Rectangle(BG1_X, BG1_Y);
        bg1.changeColor("#cccccc");
        bg1.changeSize((int)(size * BG_RATIO), (int)(size * BG_RATIO));;
        shape.add(new VisualWrapper(bg1));

        Rectangle flag = new Rectangle(x + (size / 2) - ((int)(size * FLAG_WIDTH_RATIO)), y + (size / 2) - ((int)(size * FLAG_HEIGHT_RATIO) ));
        flag.changeSize((int)(size * FLAG_WIDTH_RATIO), (int)(size * FLAG_HEIGHT_RATIO));
        flag.changeColor("red");
        shape.add(new VisualWrapper(flag));

        Rectangle pole = new Rectangle(x + (size / 2) - ((int)(size * POLE_WIDTH_RATIO) / 2), y + (size / 2) - ((int)(size * POLE_HEIGHT_RATIO) / 2));
        pole.changeSize((int)(size * POLE_WIDTH_RATIO), (int)(size * POLE_HEIGHT_RATIO));
        pole.changeColor("black");
        shape.add(new VisualWrapper(pole));

        Rectangle base = new Rectangle(x + (size / 2) - ((int)(size * BASE_WIDTH_RATIO) / 2), y + (size / 2) + ((int)(size * BASE_HEIGHT_RATIO * 2) ));
        base.changeSize((int)(size * BASE_WIDTH_RATIO), (int)(size * BASE_HEIGHT_RATIO));
        base.changeColor("black");
        shape.add(new VisualWrapper(base));

        return shape;
    }

    /**
     * Creates the visual representation of a mine cell.
     *
     * @param x    x-coordinate of the cell
     * @param y    y-coordinate of the cell
     * @param size size of the cell in pixels
     * @return a list of {@link VisualWrapper} representing the mine cell
     * @throws IllegalArgumentException if x, y, or size is negative
     */
    public static List<VisualWrapper> createMineCell(int x, int y, int size) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        // ratio of object compared to given arg (size)
        final double MINE_BODY_RATIO = 0.7;
        final double RECT_SPIKE_RATIO = 0.1;

        List<VisualWrapper> shape = new ArrayList<VisualWrapper>();

        Rectangle bg = new Rectangle(x, y);
        bg.changeColor("#f53d65");
        bg.changeSize(size, size);
        shape.add(new VisualWrapper(bg));

        // margin:size = 1:5
        final int MINE_BODY_X = (int)(x + (size * ((1 - MINE_BODY_RATIO) / 2)));
        final int MINE_BODY_Y = (int)(y + (size * ((1 - MINE_BODY_RATIO) / 2)));

        Circle mineBody = new Circle(MINE_BODY_X, MINE_BODY_Y);
        mineBody.changeSize((int)(size * MINE_BODY_RATIO));
        mineBody.changeColor("black");
        shape.add(new VisualWrapper(mineBody));

        // 12'oclock spike
        Rectangle spike1 = new Rectangle(x + (size / 2) - ((int)(size * RECT_SPIKE_RATIO) / 2), MINE_BODY_Y - (int)(size * RECT_SPIKE_RATIO - 1));
        spike1.changeSize((int)(size * RECT_SPIKE_RATIO), (int)(size * RECT_SPIKE_RATIO));
        spike1.changeColor("black");
        shape.add(new VisualWrapper(spike1));

        // 6'oclock spike
        Rectangle spike2 = new Rectangle(x + (size / 2) - ((int)(size * RECT_SPIKE_RATIO) / 2), MINE_BODY_Y + (int)(size * MINE_BODY_RATIO - 1));
        spike2.changeSize((int)(size * RECT_SPIKE_RATIO), (int)(size * RECT_SPIKE_RATIO));
        spike2.changeColor("black");
        shape.add(new VisualWrapper(spike2));

        // 3'oclock spike
        Rectangle spike3 = new Rectangle(MINE_BODY_X + (int)(size * MINE_BODY_RATIO - 1), y + (size / 2) - ((int)(size * RECT_SPIKE_RATIO) / 2));
        spike3.changeSize((int)(size * RECT_SPIKE_RATIO), (int)(size * RECT_SPIKE_RATIO));
        spike3.changeColor("black");
        shape.add(new VisualWrapper(spike3));

        // 9'oclock spike
        Rectangle spike4 = new Rectangle(MINE_BODY_X - (int)(size * RECT_SPIKE_RATIO - 1), y + (size / 2) - ((int)(size * RECT_SPIKE_RATIO) / 2));
        spike4.changeSize((int)(size * RECT_SPIKE_RATIO), (int)(size * RECT_SPIKE_RATIO));
        spike4.changeColor("black");
        shape.add(new VisualWrapper(spike4));

        return shape;
    }

    /**
     * Creates the visual representation of a revealed cell, optionally showing the number
     * of neighbouring mines.
     *
     * @param x                x-coordinate of the cell
     * @param y                y-coordinate of the cell
     * @param size             size of the cell in pixels
     * @param neighbouringMines number of mines around the cell (0–8)
     * @return a list of {@link VisualWrapper} representing the revealed cell
     * @throws IllegalArgumentException if x, y, size < 0 or neighbouringMines is not in 0–8
     */
    public static List<VisualWrapper> createRevealedCell(int x, int y, int size, int neighbouringMines) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        if (neighbouringMines < 0 || neighbouringMines > 8) {
            throw new IllegalArgumentException("neighbouringMines out of range <0;8>: " + neighbouringMines);
        }

        List<VisualWrapper> shape = new ArrayList<VisualWrapper>();

        Rectangle bg = new Rectangle(x, y);
        bg.changeColor("#b3aaaa");
        bg.changeSize(size, size);
        shape.add(new VisualWrapper(bg));

        if (neighbouringMines == 0) {
            return shape;
        }

        // margin:size = 1:5

        // Text have very weard position handling and font size so numbers are what fits most, no reasonable ratio calcs are possible
        TextBlock number = new TextBlock(Integer.toString(neighbouringMines), x + (size / 5), (int)(y + size * 0.85));
        number.changeColor("black");
        number.changeFont("roboto", FontStyle.PLAIN, size);
        shape.add(new VisualWrapper(number));

        return shape;
    }

    /**
     * Creates a visual representation of the game status (face) according to {@link GameState}.
     *
     * @param x         x-coordinate
     * @param y         y-coordinate
     * @param size      size of the face
     * @param gameState current game state
     * @return a list of {@link VisualWrapper} representing the status face
     * @throws IllegalArgumentException if x, y, or size is negative
     */
    public static List<VisualWrapper> createStatus(int x, int y, int size, GameState gameState) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        List<VisualWrapper> shape = new ArrayList<VisualWrapper>();

        Rectangle bg = new Rectangle(x, y);
        bg.changeColor("#1c1c1c");
        bg.changeSize(size, size);
        shape.add(new VisualWrapper(bg));

        Circle head = new Circle(x + 1, y + 1);
        head.changeColor("yellow");
        head.changeSize(size - 2);
        shape.add(new VisualWrapper(head));

        Circle eye1 = new Circle((int)(x + (size / 4)), (int)(y + (size / 4)));
        eye1.changeColor("black");
        eye1.changeSize((int)(size/4));
        shape.add(new VisualWrapper(eye1));

        Circle eye2 = new Circle((int)(x + (size * 0.75)), (int)(y + (size / 4)));
        eye2.changeColor("black");
        eye2.changeSize((int)(size/4));
        shape.add(new VisualWrapper(eye2));

        Ellipse mouthBase = new Ellipse((int)(x + (size / 4)), (int)(y + (size * 0.75)));
        mouthBase.changeSize((int)(size / 2), (int)(size / 6));
        mouthBase.changeColor("black");
        shape.add(new VisualWrapper(mouthBase));


        Ellipse mouthModifier = new Ellipse();
        switch (gameState) {
            case WIN:
                mouthModifier = new Ellipse((int)(x + (size / 4)), (int)(y + (size * 0.7)));
                mouthModifier.changeColor("yellow");
                mouthModifier.changeSize((int)(size / 2), (int)(size / 6));
                shape.add(new VisualWrapper(mouthModifier));
                break;
            case LOSE:
                mouthModifier = new Ellipse((int)(x + (size / 4)), (int)(y + (size * 0.8)));
                mouthModifier.changeColor("yellow");
                mouthModifier.changeSize((int)(size / 2), (int)(size / 6));
                shape.add(new VisualWrapper(mouthModifier));
                break;
            default:
                break;
        }

        return shape;
    }

    /**
     * Creates a visual timer showing elapsed time in MM:SS format.
     *
     * @param x                  x-coordinate
     * @param y                  y-coordinate
     * @param size               height of the timer display
     * @param timeElapsedSeconds elapsed time in seconds
     * @return a list of {@link VisualWrapper} representing the timer
     * @throws IllegalArgumentException if x, y, or timeElapsedSeconds is negative
     */
    public static List<VisualWrapper> createTimer(int x, int y, int size,  int timeElapsedSeconds) {
        if (x < 0 || y < 0 || timeElapsedSeconds < 0) {
            throw new IllegalArgumentException("(x), (y) or (timeElapsedSeconds) cannot be smaller than 0.");
        }

        int seconds = timeElapsedSeconds % 60;
        int minutes = timeElapsedSeconds / 60;
        ArrayList<VisualWrapper> shape = new ArrayList<VisualWrapper>();

        Rectangle bg = new Rectangle(x, y);
        bg.changeSize((int)(size * 2.5) + 10, size);
        bg.changeColor("black");
        shape.add(new VisualWrapper(bg));

        TextBlock time = new TextBlock(String.format("%02d:%02d", minutes, seconds), x + 5, (int)(y + size * 0.85));
        time.changeFont("arail", FontStyle.PLAIN, size);
        time.changeColor("red");
        shape.add(new VisualWrapper(time));

        return shape;
    }

    /**
     * Creates a visual counter showing the number of flagged mines versus total mines.
     *
     * @param x           x-coordinate
     * @param y           y-coordinate
     * @param size        height of the counter display
     * @param minesFlagged number of currently flagged mines
     * @param minesTotal   total number of mines
     * @return a list of {@link VisualWrapper} representing the mines counter
     * @throws IllegalArgumentException if x, y, size, minesFlagged, or minesTotal are negative
     */
    public static List<VisualWrapper> createMinesCounter(int x, int y, int size, int minesFlagged, int minesTotal) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        if (minesFlagged < 0 || minesTotal < 0) {
            throw new IllegalArgumentException("(minesFlagged) or (minesTotal) cannot be smaller than 0.");
        }

        ArrayList<VisualWrapper> shape = new ArrayList<VisualWrapper>();

        Rectangle bg = new Rectangle(x, y);
        bg.changeSize((int)(size * 2.5) + 10, size);
        bg.changeColor("black");
        shape.add(new VisualWrapper(bg));

        TextBlock time = new TextBlock(String.format("%02d/%02d", minesFlagged, minesTotal), x + 5, (int)(y + size * 0.85));
        time.changeFont("arail", FontStyle.PLAIN, size);
        time.changeColor("red");
        shape.add(new VisualWrapper(time));

        return shape;
    }
}