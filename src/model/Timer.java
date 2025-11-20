package model;

public class Timer {
    private long startTime;
    private boolean running;


    public void start() {
        this.running = true;
        while(running) {
            Thread t = new Thread(() -> {
                try {
                    Thread.sleep(1000);
                    startTime++;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            t.setDaemon(true);
            t.start();

        }
    }

    public void stop() {
        this.running = false;
    }

    public int getElapsedTime() {
        return (int) startTime;
    }
}