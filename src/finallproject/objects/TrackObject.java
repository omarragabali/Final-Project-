package finallproject.objects;

import finallproject.vehicle.Vehicle;

/**
 *
 * @author HP EliteBook
 */
import java.util.HashSet;
import java.util.Set;
import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.layout.Pane;

public abstract class TrackObject {

    private Bounds bounds;
    private Node drawing;
    private boolean active = true;
    private final Set<Vehicle> touching = new HashSet<>();
    private double respawnTime;

    public void update(double dt) {
        if (!active) {
            respawnTime -= dt;
            if (respawnTime <= 0) {
                active = true;
                drawing.setVisible(true);
            }
        }
    }

    public void checkCollision(Vehicle v, Bounds b) {
        if (!bounds.intersects(b)) {
            touching.remove(v);
        } else if (touching.add(v) && active) {
            applyEffect(v);
        }
    }

    public TrackObject(double x, double y,
            double width, double height, Node drawing) {

        this.bounds = new BoundingBox(x, y, width, height);
        this.drawing = drawing;
    }

    public abstract void applyEffect(Vehicle vehicle);

    public boolean touches(Bounds vehicleBounds) {
        return active && bounds.intersects(vehicleBounds);
    }

    public void addTo(Pane pane) {
        pane.getChildren().add(drawing);
    }

    protected Node getDrawing() {
        return drawing;
    }

    public Bounds getBounds() {
        return bounds;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        active = false;
        respawnTime = 5;
        drawing.setVisible(false);
    }
}
