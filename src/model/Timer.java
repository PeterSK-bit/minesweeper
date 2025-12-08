package model;

/**
 * Simple stopwatch-like timer supporting start, pause, reset,
 * and reporting elapsed time in seconds.
 *
 * This implementation accumulates elapsed time across multiple
 * start/stop cycles. Time is measured using {@link System#currentTimeMillis()}.
 */
public class Timer {
    private long startTime;
    private long timeElapsedBeforePause;
    private boolean running;

    /**
     * Starts or resumes the timer.
     * Does nothing if already running.
     */
    public void start() {
        if (!this.running) {
            this.running = true;
            this.startTime = System.currentTimeMillis();
        }
    }

    /**
     * Pauses the timer and accumulates elapsed time.
     * Does nothing if already paused.
     */
    public void stop() {
        if (this.running) {
            this.running = false;
            this.timeElapsedBeforePause += System.currentTimeMillis() - this.startTime;
        }
    }

    /**
     * Resets the timer to zero and stops it.
     * Elapsed time is cleared completely.
     */
    public void reset() {
        this.running = false;
        this.timeElapsedBeforePause = 0;
    }

    /**
     * Returns the total elapsed time in seconds.
     * If running, includes the time since the last start().
     *
     * @return elapsed time in whole seconds
     */
    public int getElapsedTime() {
        if (this.running) {
            return (int)((System.currentTimeMillis() - this.startTime + this.timeElapsedBeforePause) / 1000);
        }
        return (int)this.timeElapsedBeforePause / 1000;
    }
}