
package finallproject;

/**
 *
 * @author HP EliteBook
 */
 

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Boost extends TrackObject {

    public Boost(double x, double y) {
        super(x, y, 42, 24, createShape());

        getDrawing().setTranslateX(x);
        getDrawing().setTranslateY(y);
    }

    private static Rectangle createShape() {
        Rectangle rectangle = new Rectangle(42, 24, Color.LIMEGREEN);
        rectangle.setArcWidth(8);
        rectangle.setArcHeight(8);
        rectangle.setStroke(Color.WHITE);
        return rectangle;
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.applyBoost(1.5, 2.0);
        deactivate();
    }
}