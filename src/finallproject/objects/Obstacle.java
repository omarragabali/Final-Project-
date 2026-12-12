package finallproject.objects;

import finallproject.vehicle.Vehicle;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;

public class Obstacle extends TrackObject {

    public Obstacle(double x, double y) {
        super(x - 12, y - 12, 24, 24, shape());
        getDrawing().setTranslateX(x - 12);
        getDrawing().setTranslateY(y - 12);
    }

    private static Group shape() {
        Ellipse shadow = new Ellipse(12, 23, 12, 4);
        shadow.setFill(Color.web("#101820"));
        Polygon cone = new Polygon(12., 0., 23., 22., 1., 22.);
        cone.setFill(Color.web("#ffa15e"));
        Polygon stripe = new Polygon(8., 8., 16., 8., 18., 13., 6., 13.);
        stripe.setFill(Color.web("#fff0da"));
        return new Group(shadow, cone, stripe);
    }

    public void applyEffect(Vehicle v) {
        v.onCollision();
    }
}
