package main.java;

import controller.GameController;

/**
 * Entry point for the Minesweeper application.
 * Initializes the game controller and starts the game.
 */
public class Main {

    /**
     * Main method called by the JVM to start the application.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        new Main().run();
    }

    /**
     * Runs the application by creating the game controller.
     */
    private void run() {
        GameController gameController = new GameController();
    }
}
