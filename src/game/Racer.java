/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

/**
 *
 * @author Yassin Mostafa
 */
public class Racer {

    private int playerNumber;
    private String name;
    private int lap;
    private int nextCheckpoint;
    private boolean finished;
    private double finishTime;
    private double lapStart;
    private double bestLap = Double.POSITIVE_INFINITY;

    public double getLapTime(double now) {
        return now - lapStart;
    }

    public double getBestLap() {
        return bestLap;
    }

    public Racer(int playerNumber, String name) {
        this.playerNumber = playerNumber;
        this.name = name;
        this.lap = 0;
        this.nextCheckpoint = 1;
        this.finished = false;
        this.finishTime = 0;
    }

    public int getPlayerNumber() {
        return playerNumber;
    }

    public String getName() {
        return name;
    }

    public int getLap() {
        return lap;
    }

    public int getNextCheckpoint() {
        return nextCheckpoint;
    }

    public boolean isFinished() {
        return finished;
    }

    public double getFinishTime() {
        return finishTime;
    }

    void checkpointPassed() {
        if (nextCheckpoint <= 6) {
            nextCheckpoint++;
        }
    }

    void completeLap(double now) {
        bestLap = Math.min(bestLap, now - lapStart);
        lapStart = now;
        lap++;
        nextCheckpoint = 1;
    }

    void finish(double time) {
        finished = true;
        finishTime = time;
    }

    void reset() {
        lapStart = 0;
        bestLap = Double.POSITIVE_INFINITY;
        lap = 0;
        nextCheckpoint = 1;
        finished = false;
        finishTime = 0;
    }
}
