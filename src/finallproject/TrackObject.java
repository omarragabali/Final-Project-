
package finallproject;

/**
 *
 * @author HP EliteBook
 */

   

import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.layout.Pane;

public abstract class TrackObject {

    private Bounds bounds;
    private Node drawing;
    private boolean active = true;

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
        drawing.setVisible(false);
    }
}

