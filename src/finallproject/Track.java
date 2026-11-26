/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package finallproject;

/**
 *
 * @author Egypt store
 */

import javafx.geometry.Bounds;
import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Track {

    private final double width = 1000;
    private final double height = 620;

    private final double centerX = 500;
    private final double centerY = 310;

    private final double outerRadiusX = 420;
    private final double outerRadiusY = 250;

    private final double innerRadiusX = 245;
    private final double innerRadiusY = 125;

    private final List<Checkpoint> checkpoints =
            new ArrayList<>();

    private final BoundingBox finishLine;

    private final Point2D player1Start;
    private final Point2D player2Start;

    public Track() {

        checkpoints.add(new Checkpoint(1, 465, 65, 70, 34));
        checkpoints.add(new Checkpoint(2, 755, 175, 55, 65));
        checkpoints.add(new Checkpoint(3, 755, 405, 55, 65));
        checkpoints.add(new Checkpoint(4, 465, 520, 70, 34));
        checkpoints.add(new Checkpoint(5, 190, 405, 55, 65));
        checkpoints.add(new Checkpoint(6, 190, 175, 55, 65));

        finishLine = new BoundingBox(485, 450, 30, 110);

        player1Start = new Point2D(455, 475);
        player2Start = new Point2D(515, 475);
    }

    // Draw the complete racing track
    public void draw(Pane pane) {

        pane.setPrefSize(width, height);

        // Grass background
        Rectangle grass = new Rectangle(
                0, 0, width, height);

        grass.setFill(Color.FORESTGREEN);

        pane.getChildren().add(grass);

        // Outer road
        Ellipse road = new Ellipse(
                centerX, centerY,
                outerRadiusX, outerRadiusY);

        road.setFill(Color.DIMGRAY);

        pane.getChildren().add(road);

        // Inner grass
        Ellipse innerGrass = new Ellipse(
                centerX, centerY,
                innerRadiusX, innerRadiusY);

        innerGrass.setFill(Color.FORESTGREEN);

        pane.getChildren().add(innerGrass);

        // Road center line
        Ellipse centerLine = new Ellipse(
                centerX, centerY,
                (outerRadiusX + innerRadiusX) / 2,
                (outerRadiusY + innerRadiusY) / 2);

        centerLine.setFill(Color.TRANSPARENT);
        centerLine.setStroke(Color.WHITE);
        centerLine.setStrokeWidth(2);

        centerLine.getStrokeDashArray()
                .addAll(18.0, 14.0);

        pane.getChildren().add(centerLine);

        // Start and finish line
        for (int i = 0; i < 7; i++) {

            Rectangle part = new Rectangle(
                    485, 450 + i * 15, 30, 15);

            if (i % 2 == 0)
                part.setFill(Color.WHITE);
            else
                part.setFill(Color.BLACK);

            pane.getChildren().add(part);
        }

        // Draw six checkpoints
        for (Checkpoint cp : checkpoints) {

            Rectangle marker = new Rectangle(
                    cp.getBounds().getMinX(),
                    cp.getBounds().getMinY(),
                    cp.getBounds().getWidth(),
                    cp.getBounds().getHeight()
            );

            marker.setFill(Color.color(1, 0.85, 0, 0.28));
            marker.setStroke(Color.YELLOW);

            pane.getChildren().add(marker);

            Label number = new Label(
                    String.valueOf(cp.getNumber()));

            number.setLayoutX(
                    cp.getBounds().getMinX() + 5);

            number.setLayoutY(
                    cp.getBounds().getMinY() + 3);

            pane.getChildren().add(number);
        }

        Label finishLabel = new Label("START / FINISH");

        finishLabel.setLayoutX(525);
        finishLabel.setLayoutY(490);
        finishLabel.setTextFill(Color.WHITE);

        pane.getChildren().add(finishLabel);
    }

    // Check if the car is on the road
    public boolean isOnRoad(double x, double y) {

        boolean outer = insideEllipse(
                x, y, centerX, centerY,
                outerRadiusX, outerRadiusY);

        boolean inner = insideEllipse(
                x, y, centerX, centerY,
                innerRadiusX, innerRadiusY);

        return outer && !inner;
    }

    // Check if a point is inside an ellipse
    private boolean insideEllipse(
            double x, double y,
            double cx, double cy,
            double rx, double ry) {

        double dx = (x - cx) / rx;
        double dy = (y - cy) / ry;

        return dx * dx + dy * dy <= 1;
    }

    // Detect checkpoint crossing
    public int getCrossedCheckpoint(
            Bounds previous,
            Bounds current) {

        for (Checkpoint cp : checkpoints) {

            Bounds checkpoint = cp.getBounds();

            boolean wasInside =
                    previous.intersects(checkpoint);

            boolean isInside =
                    current.intersects(checkpoint);

            if (!wasInside && isInside) {
                return cp.getNumber();
            }
        }

        return -1;
    }

    // Detect finish line crossing
    public boolean crossedFinishLine(
            Bounds previous,
            Bounds current) {

        boolean wasInside =
                previous.intersects(finishLine);

        boolean isInside =
                current.intersects(finishLine);

        return !wasInside && isInside;
    }

    // Get checkpoints
    public List<Checkpoint> getCheckpoints() {
        return Collections.unmodifiableList(checkpoints);
    }

    // Get starting positions
    public Point2D getPlayer1Start() {
        return player1Start;
    }

    public Point2D getPlayer2Start() {
        return player2Start;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    // Checkpoint class
    public static class Checkpoint {

        private final int number;
        private final BoundingBox bounds;

        public Checkpoint(
                int number,
                double x, double y,
                double w, double h) {

            this.number = number;

            bounds = new BoundingBox(
                    x, y, w, h);
        }

        public int getNumber() {
            return number;
        }

        public BoundingBox getBounds() {
            return bounds;
        }
    }
}
