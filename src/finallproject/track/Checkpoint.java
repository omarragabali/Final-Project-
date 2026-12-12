/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject.track;

/**
 *
 * @author Egypt store
 */
import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Checkpoint {

        private final int number;
        private final BoundingBox bounds;

        public Checkpoint(int number, double x, double y, double w, double h) {
            this.number = number;
            bounds = new BoundingBox(x, y, w, h);
        }

        public int getNumber() {
            return number;
        }

        public BoundingBox getBounds() {
            return bounds;
        }
    }
