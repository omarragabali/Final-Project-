package finallproject.objects;

import finallproject.vehicle.Vehicle;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;

public class OilSpill extends TrackObject {

    public OilSpill(double x, double y) {
        super(x, y, 34, 23, shape());
        getDrawing().setTranslateX(x);
        getDrawing().setTranslateY(y);
    }

    private static Group shape() {
        Ellipse e = new Ellipse(17, 12, 17, 11);
        e.setFill(Color.web("#101320"));
        Arc a = new Arc(15, 12, 10, 6, 30, 130);
        a.setFill(Color.TRANSPARENT);
        a.setStroke(Color.web("#b79af9"));
        a.setStrokeWidth(2);
        return new Group(e, a);
    }

    public void applyEffect(Vehicle v) {
        v.setSteeringPenaltyTime(1);
        v.setSpeed(v.getSpeed() * .8);
    }
}
