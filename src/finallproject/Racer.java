/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject;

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

    void completeLap() {
        lap++;
        nextCheckpoint = 1;
    }

    void finish(double time) {
        finished = true;
        finishTime = time;
    }

    void reset() {
        lap = 0;
        nextCheckpoint = 1;
        finished = false;
        finishTime = 0;
    }
}
