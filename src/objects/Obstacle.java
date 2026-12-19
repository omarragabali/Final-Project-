
package objects;

// Import Vehicle class to apply collision effects.
import vehicle.Vehicle;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;

public class Obstacle extends TrackObject {

    // Constructor receives the obstacle position.
    public Obstacle(double x, double y) {

        // استدعاء Constructor الأب.
        // x - 12, y - 12: تحريك نقطة البداية لتوسيط الشكل.
        // 24, 24: أبعاد الـ Obstacle.
        // shape(): إنشاء الشكل الجرافيكي.
        super(x - 12, y - 12, 24, 24, shape());

        // Set the horizontal position of the obstacle.
        getDrawing().setTranslateX(x - 12);

        // Set the vertical position of the obstacle.
        getDrawing().setTranslateY(y - 12);
    }

    // creating the obstacle shape.
    private static Group shape() {

        // بعمل ظل بقعه الزيت 
        Ellipse shadow = new Ellipse(12, 23, 12, 4);

        // Set the shadow color.
        shadow.setFill(Color.web("#101820"));

        // Create a triangular cone using Polygon.
        Polygon cone = new Polygon(12., 0., 23., 22., 1., 22.);

        // Set the cone color to orange.
        cone.setFill(Color.web("#ffa15e"));

        // Create a polygon representing the white stripe.
        Polygon stripe = new Polygon(8., 8., 16., 8., 18., 13., 6., 13.);

        // Set the stripe color.
        stripe.setFill(Color.web("#fff0da"));

        // Group the shadow, cone, and stripe together.
        return new Group(shadow, cone, stripe);
    }

    // applying the obstacle effect.
    public void applyEffect(Vehicle v) {

        // استدعاء Collision Method الموجودة في Vehicle.
        // تنفيذ تأثير الاصطدام بالعائق على العربية.
        v.onCollision();
    }
}
