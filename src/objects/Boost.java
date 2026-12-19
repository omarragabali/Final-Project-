
package objects;

// Import Vehicle class to apply boost effects on the vehicle.
import vehicle.Vehicle;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;

public class Boost extends TrackObject {

    // Constructor: receives the X and Y coordinates of the boost.
    public Boost(double x, double y) {

        // استدعاء Constructor الأب TrackObject.
        // x, y: مكان الـ Boost.
        // 38, 28: العرض والارتفاع.
        // shape(): الشكل الجرافيكي للـ Boost.
        super(x, y, 38, 28, shape());

        // تحديد مكان رسم الـ Boost على محور X.
        getDrawing().setTranslateX(x);

        // تحديد مكان رسم الـ Boost على محور Y.
        getDrawing().setTranslateY(y);
    }

    // Static method responsible for creating the boost shape.
    private static Group shape() {

        // Create a rectangle representing the boost background.
        Rectangle r = new Rectangle(38, 28, Color.web("#164852"));

        // تحديد درجة استدارة زوايا المستطيل.
        r.setArcWidth(6);
        r.setArcHeight(6);

        // Group combines all graphical shapes into one object.
        Group g = new Group(r);

        // Loop to create three arrows inside the boost.
        for (int i = 0; i < 3; i++) {

            // Create an arrow-like shape using Polyline.
            Polyline p = new Polyline(6. + i * 10, 7., 12. + i * 10, 14., 6. + i * 10, 21.);

            // Set the arrow color.
            p.setStroke(Color.web("#64e6d4"));

            // Set the arrow line thickness.
            p.setStrokeWidth(2);

            // Add the arrow to the Group.
            g.getChildren().add(p);
        }
        return g;
    }

    // applying the boost effect to the vehicle.
    public void applyEffect(Vehicle v) {

        // تطبيق تأثير زيادة السرعة على العربية.
        // 1.5 = معامل زيادة السرعة.
        // 2 = مدة تأثير الـ Boost.
        v.applyBoost(1.5, 2);

        // Deactivate the boost after it is collected.
        deactivate();
    }
}
