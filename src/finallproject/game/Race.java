/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject.game;

import finallproject.track.Track;

/**
 *
 * @author Yassin Mostafa
 */
import javafx.geometry.Bounds;

public class Race {
     public enum State {
        COUNTDOWN,
        RUNNING,
        FINISHED
    }

    public interface TrackObjectHandler {
        void applyEffects(Racer racer, Bounds vehicleBounds);
    }

    private Track track;

    private Racer player1;
    private Racer player2;

    private int requiredLaps;

    private State state;

    private double countdownRemaining;
    private double goMessageRemaining;
    private double raceTime;

    private Racer winner;

    private TrackObjectHandler objectHandler;

    public Race(
            Track track,
            int requiredLaps,
            String player1Name,
            String player2Name,
            TrackObjectHandler objectHandler) {

        this.track = track;
        this.requiredLaps = requiredLaps;

        this.player1 = new Racer(1, player1Name);
        this.player2 = new Racer(2, player2Name);

        this.objectHandler = objectHandler;

        this.state = State.COUNTDOWN;
        this.countdownRemaining = 3;
        this.goMessageRemaining = 0;
        this.raceTime = 0;
        this.winner = null;
    }

    public void update(
            double deltaTime,
            Bounds player1Previous,
            Bounds player1Current,
            Bounds player2Previous,
            Bounds player2Current) {

        if (state == State.FINISHED) {
            return;
        }

        if (state == State.COUNTDOWN) {

            countdownRemaining -= deltaTime;

            if (countdownRemaining <= 0) {
                state = State.RUNNING;
                goMessageRemaining = 0.7;
            }

            return;
        }

        if (goMessageRemaining > 0) {
            goMessageRemaining -= deltaTime;
        }

        raceTime += deltaTime;

        if (objectHandler != null) {
            objectHandler.applyEffects(player1, player1Current);
            objectHandler.applyEffects(player2, player2Current);
        }

        updateRacer(
                player1,
                player1Previous,
                player1Current
        );

        if (state == State.FINISHED) return;
        updateRacer(
                player2,
                player2Previous,
                player2Current
        );
    }

    private void updateRacer(
            Racer racer,
            Bounds previous,
            Bounds current) {

        if (racer.isFinished()) {
            return;
        }

        int checkpoint = track.getCrossedCheckpoint(
                previous,
                current
        );

        if (checkpoint == racer.getNextCheckpoint()) {
            racer.checkpointPassed();
        }

        if (track.crossedFinishLine(previous, current)) {

            if (racer.getNextCheckpoint() == 7) {

                racer.completeLap(raceTime);

                if (racer.getLap() >= requiredLaps) {
                    racer.finish(raceTime);

                    if (winner == null) {
                        winner = racer;
                        state = State.FINISHED;
                    }
                }
            }
        }
    }

    public String getCountdownText() {

        if (state == State.FINISHED) {
            return "FINISHED";
        }

        if (state == State.RUNNING) {

            if (goMessageRemaining > 0) {
                return "GO!";
            }

            return "";
        }

        return String.valueOf(
                (int) Math.ceil(countdownRemaining)
        );
    }

    public void restart() {

        player1.reset();
        player2.reset();

        state = State.COUNTDOWN;

        countdownRemaining = 3;
        goMessageRemaining = 0;
        raceTime = 0;

        winner = null;
    }

    public boolean canDrive() {
        return state == State.RUNNING;
    }

    public State getState() {
        return state;
    }

    public double getRaceTime() {
        return raceTime;
    }

    public Racer getPlayer1() {
        return player1;
    }

    public Racer getPlayer2() {
        return player2;
    }

    public Racer getWinner() {
        return winner;
    }

    public int getRequiredLaps() {
        return requiredLaps;
    }
}


