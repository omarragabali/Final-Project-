/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject;

/**
 *
 * @author name
 */
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Obstacle extends TrackObject {

    public Obstacle(double x, double y) {
        super(x - 13, y - 13, 26, 26, createShape());

        getDrawing().setTranslateX(x - 13);
        getDrawing().setTranslateY(y - 13);
    }

    private static Circle createShape() {
        Circle circle = new Circle(13, Color.ORANGERED);
        circle.setStroke(Color.BLACK);
        return circle;
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.onCollision();
        deactivate();
    }
}
