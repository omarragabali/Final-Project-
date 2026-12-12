package finallproject.objects;

import finallproject.vehicle.Vehicle;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;

public class Boost extends TrackObject {

    public Boost(double x, double y) {
        super(x, y, 38, 28, shape());
        getDrawing().setTranslateX(x);
        getDrawing().setTranslateY(y);
    }

    private static Group shape() {
        Rectangle r = new Rectangle(38, 28, Color.web("#164852"));
        r.setArcWidth(6);
        r.setArcHeight(6);
        Group g = new Group(r);
        for (int i = 0; i < 3; i++) {
            Polyline p = new Polyline(6. + i * 10, 7., 12. + i * 10, 14., 6. + i * 10, 21.);
            p.setStroke(Color.web("#64e6d4"));
            p.setStrokeWidth(2);
            g.getChildren().add(p);
        }
        return g;
    }

    public void applyEffect(Vehicle v) {
        v.applyBoost(1.5, 2);
        deactivate();
    }
}
