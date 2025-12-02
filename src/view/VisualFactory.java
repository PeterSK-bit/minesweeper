package  view;

import fri.shapesge.FontStyle;
import fri.shapesge.Rectangle;
import fri.shapesge.Circle;
import fri.shapesge.TextBlock;
import java.util.ArrayList;

import java.util.List;

public class VisualFactory {
    public static List<Object> createCell(int x, int y, int size) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        List<Object> shape = new ArrayList<Object>();

        return shape;
    }

    public static List<Object> createFlaggedCell(int x, int y, int size) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        List<Object> shape = new ArrayList<Object>();

        return shape;
    }

    public static List<Object> createMineCell(int x, int y, int size) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        // ratio of object compared to given arg (size)
        final double MINE_BODY_RATIO = 0.7;
        final double RECT_SPIKE_RATIO = 0.1;

        List<Object> shape = new ArrayList<Object>();

        Rectangle bg = new Rectangle(x, y);
        bg.changeColor("#f53d65");
        bg.changeSize(size, size);
        shape.add(bg);

        // margin:size = 1:5
        final int MINE_BODY_X = (int)(x + (size * ((1 - MINE_BODY_RATIO) / 2)));
        final int MINE_BODY_Y = (int)(y + (size * ((1 - MINE_BODY_RATIO) / 2)));

        Circle mineBody = new Circle(MINE_BODY_X, MINE_BODY_Y);
        mineBody.changeSize((int)(size * MINE_BODY_RATIO));
        mineBody.changeColor("black");
        shape.add(mineBody);

        // 12'oclock spike
        Rectangle spike1 = new Rectangle(x + (size / 2) - ((int)(size * RECT_SPIKE_RATIO) / 2), MINE_BODY_Y - (int)(size * RECT_SPIKE_RATIO - 1));
        spike1.changeSize((int)(size * RECT_SPIKE_RATIO), (int)(size * RECT_SPIKE_RATIO));
        spike1.changeColor("black");
        shape.add(spike1);

        // 6'oclock spike
        Rectangle spike2 = new Rectangle(x + (size / 2) - ((int)(size * RECT_SPIKE_RATIO) / 2), MINE_BODY_Y + (int)(size * MINE_BODY_RATIO - 1));
        spike2.changeSize((int)(size * RECT_SPIKE_RATIO), (int)(size * RECT_SPIKE_RATIO));
        spike2.changeColor("black");
        shape.add(spike2);

        // 3'oclock spike
        Rectangle spike3 = new Rectangle(MINE_BODY_X + (int)(size * MINE_BODY_RATIO - 1), y + (size / 2) - ((int)(size * RECT_SPIKE_RATIO) / 2));
        spike3.changeSize((int)(size * RECT_SPIKE_RATIO), (int)(size * RECT_SPIKE_RATIO));
        spike3.changeColor("black");
        shape.add(spike3);

        // 9'oclock spike
        Rectangle spike4 = new Rectangle(MINE_BODY_X - (int)(size * RECT_SPIKE_RATIO - 1), y + (size / 2) - ((int)(size * RECT_SPIKE_RATIO) / 2));
        spike4.changeSize((int)(size * RECT_SPIKE_RATIO), (int)(size * RECT_SPIKE_RATIO));
        spike4.changeColor("black");
        shape.add(spike4);

        return shape;
    }

    public static List<Object> createRevealedCell(int x, int y, int size, int neighbouringMines) {
        if (x < 0 || y < 0 || size < 0) {
            throw new IllegalArgumentException("(x), (y) or (size) cannot be smaller than 0.");
        }

        if (neighbouringMines < 0 || neighbouringMines > 8) {
            throw new IllegalArgumentException("neighbouringMines out of range <0;8>: " + neighbouringMines);
        }

        List<Object> shape = new ArrayList<Object>();

        Rectangle bg = new Rectangle(x, y);
        bg.changeColor("#b3aaaa");
        bg.changeSize(size, size);
        shape.add(bg);

        if (neighbouringMines == 0) {
            return shape;
        }

        // margin:size = 1:5

        // Text have very weard position handling and font size so numbers are what fits most, no reasonable ratio calcs are possible
        TextBlock number = new TextBlock(Integer.toString(neighbouringMines), x + (size / 5), (int)(y + size * 0.85));
        number.changeColor("black");
        number.changeFont("arail", FontStyle.PLAIN, size);
        shape.add(number);

        return shape;
    }
}