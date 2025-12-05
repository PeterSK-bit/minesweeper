package controller;
import model.*;
import view.*;

public class GameController {

    private Minefield minefield;
    private Timer timer;
    private GameState gameState;
    //private Renderer renderer;    TODO: implement Renderer class

    public void handleClick(int x, int y, int button) {

    }

    public void resetGame() {

    }

    public void updateTimer() {
        this.timer.stop();
        this.timer.start();
    }

    public void updateGameState() {

    }
}