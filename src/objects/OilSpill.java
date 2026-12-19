
package objects;

// Import Vehicle class to apply oil spill effects.
import vehicle.Vehicle;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;

public class OilSpill extends TrackObject {

    // Constructor receives the oil spill position.
    public OilSpill(double x, double y) {

        // استدعاء Constructor الأب TrackObject.
        // x, y: موقع الزيت.
        // 34, 23: العرض والارتفاع.
        // shape(): الشكل الجرافيكي للزيت.
        super(x, y, 34, 23, shape());

        // Set the horizontal position.
        getDrawing().setTranslateX(x);

        // Set the vertical position.
        getDrawing().setTranslateY(y);
    }

    // creating the oil spill shape.
    private static Group shape() {

        // Create an ellipse representing the oil spill.
        Ellipse e = new Ellipse(17, 12, 17, 11);

        // Set the oil spill color to dark blue.
        e.setFill(Color.web("#101320"));

        // Create an arc to add a visual detail to the oil.
        Arc a = new Arc(15, 12, 10, 6, 30, 130);

        // Make the inside of the arc transparent.
        a.setFill(Color.TRANSPARENT);

        // Set the arc outline color.
        a.setStroke(Color.web("#b79af9"));

        // Set the outline thickness.
        a.setStrokeWidth(2);

        // Return both shapes inside one Group.
        return new Group(e, a);
    }

    // applying the oil spill effect.
    public void applyEffect(Vehicle v) {

        // تحديد مدة تأثير الزيت على التحكم في العربية.
        v.setSteeringPenaltyTime(1);

        // بيقلل  80% من سرعتها الحاليه
        v.setSpeed(v.getSpeed() * .8);
    }
}
