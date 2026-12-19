
package objects;
import vehicle.Vehicle;

/**
 * This is the parent class for all objects on the track.
 * الكلاس الأب المسؤول عن العناصر الموجودة على الطريق.
 */

// store vehicles that are currently touching the object.
import java.util.HashSet;

// manage a collection of vehicles.
import java.util.Set;
import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.scene.Node;

import javafx.scene.layout.Pane;

public abstract class TrackObject {

    // Stores the object's boundaries (position and size).
    // بيحدد حدود الـ Object عشان نستخدمها في اكتشاف التصادم.
    private Bounds bounds;

    // Stores the graphical representation of the object.
    // الشكل اللي المستخدم بيشوفه على الشاشة.
    private Node drawing;

    // Indicates whether the object is currently active.
    // true يعني العنصر شغال، و false يعني متوقف مؤقتاً.
    private boolean active = true;

    // Stores vehicles currently touching this object.
    // HashSet بتمنع تكرار تخزين نفس العربية.
    private final Set<Vehicle> touching = new HashSet<>();

    // Stores the remaining time before the object respawns.
    // الوقت المتبقي قبل ما العنصر يرجع يظهر تاني.
    private double respawnTime;

    // Updates the object state every frame.
    public void update(double dt) {

        // Check if the object is inactive.
        if (!active) {

   
            // تقليل الوقت المتبقي لظهور العنصر.
            respawnTime -= dt;

        
            if (respawnTime <= 0) {

                // Activate the object again.
                active = true;
                drawing.setVisible(true);
            }
        }
    }

    // Checks whether a vehicle collides with this object.
    public void checkCollision(Vehicle v, Bounds b) {

        // Check if the object and vehicle do NOT intersect.
        if (!bounds.intersects(b)) {

            // Remove the vehicle from the touching set.
            touching.remove(v);

            // If they intersect and this vehicle was not already touching,
            // check whether the object is active.
        } else if (touching.add(v) && active) {

          
            applyEffect(v);
        }
    }

    // Constructor: initializes the object's position, size, and drawing.
    public TrackObject(double x, double y,
            double width, double height, Node drawing) {

        // define the object's boundaries.

        this.bounds = new BoundingBox(x, y, width, height);
        this.drawing = drawing;
    }

    // Abstract method: each child class must implement it
    // كل Child Class لازم يحدد التأثير الخاص بيه.
    public abstract void applyEffect(Vehicle vehicle);

    // Checks whether the vehicle touches the object.
    public boolean touches(Bounds vehicleBounds) {

        // Returns true only if the object is active and intersects the vehicle.
        return active && bounds.intersects(vehicleBounds);
    }

    // Adds the object's drawing to the game screen.
    public void addTo(Pane pane) {

        // Add the graphical object to the Pane.
        pane.getChildren().add(drawing);
    }

    // Returns the graphical representation of the object.
    protected Node getDrawing() {

        return drawing;
    }

    public Bounds getBounds() {

        return bounds;
    }

    // Returns the current active state.
    public boolean isActive() {

        return active;
    }

    // Deactivates the object temporarily.
    public void deactivate() {
        active = false;

        respawnTime = 5;

        drawing.setVisible(false);
    }
}
