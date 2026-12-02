
package finallproject;

/**
 *
 * @author HP EliteBook
 */


import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;

public class OilSpill extends TrackObject {

    public OilSpill(double x, double y) {
        super(x, y, 48, 25, createShape());

        getDrawing().setTranslateX(x);
        getDrawing().setTranslateY(y);
    }

    private static Ellipse createShape() {
        Ellipse oil = new Ellipse(24, 12, 24, 12);
        oil.setFill(Color.BLACK);
        oil.setStroke(Color.DARKGRAY);
        return oil;
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.setSteeringPenaltyTime(1.0);
        vehicle.setSpeed(vehicle.getSpeed() * 0.8);
        deactivate();
    }
}