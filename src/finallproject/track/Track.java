package finallproject.track;

import javafx.geometry.*;
import javafx.scene.canvas.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.*;
import javafx.scene.text.*;
import java.util.*;
import javafx.scene.text.TextAlignment;

public class Track {

    private final List<Checkpoint> checkpoints = List.of(new Checkpoint(1, 680, 35, 12, 108), new Checkpoint(2, 805, 190, 108, 12), new Checkpoint(3, 805, 325, 108, 12), new Checkpoint(4, 480, 378, 12, 108), new Checkpoint(5, 47, 325, 108, 12), new Checkpoint(6, 47, 190, 108, 12));
    private final BoundingBox finishLine = new BoundingBox(468, 35, 24, 108);
    private final Point2D player1Start = new Point2D(423, 70), player2Start = new Point2D(423, 112);
    private Canvas debug;

    public double getWidth() {
        return 960;
    }

    public double getHeight() {
        return 520;
    }

    public Point2D getPlayer1Start() {
        return player1Start;
    }

    public Point2D getPlayer2Start() {
        return player2Start;
    }

    public List<Checkpoint> getCheckpoints() {
        return checkpoints;
    }

    private boolean rounded(double x, double y, double l, double t, double w, double h, double r) {
        double dx = x - Math.max(l + r, Math.min(l + w - r, x)), dy = y - Math.max(t + r, Math.min(t + h - r, y));
        return dx * dx + dy * dy <= r * r;
    }

    public boolean isOnRoad(double x, double y) {
        return rounded(x, y, 47, 35, 866, 450, 150) && !rounded(x, y, 155, 143, 650, 234, 44);
    }

    private double x(Bounds b) {
        return (b.getMinX() + b.getMaxX()) / 2;
    }

    private double y(Bounds b) {
        return (b.getMinY() + b.getMaxY()) / 2;
    }

    private boolean cross(double a, double b, double line, int dir) {
        return dir > 0 ? a < line && b >= line : a > line && b <= line;
    }

    public int getCrossedCheckpoint(Bounds p, Bounds c) {
        for (Checkpoint cp : checkpoints) {
            Bounds b = cp.getBounds();
            int n = cp.getNumber();
            boolean vertical = n == 1 || n == 4;
            int dir = n <= 3 ? 1 : -1;
            double t = vertical ? x(c) : y(c), s = vertical ? x(p) : y(p), line = vertical ? b.getCenterX() : b.getCenterY(), other = vertical ? y(c) : x(c);
            if (cross(s, t, line, dir) && other >= (vertical ? b.getMinY() : b.getMinX()) && other <= (vertical ? b.getMaxY() : b.getMaxX()) && isOnRoad(x(c), y(c))) {
                return n;
            }
        }
        return -1;
    }

    public boolean crossedFinishLine(Bounds p, Bounds c) {
        return cross(x(p), x(c), 480, 1) && y(c) >= 35 && y(c) <= 143 && isOnRoad(x(c), y(c));
    }

    public void toggleDebug() {
        debug.setVisible(!debug.isVisible());
    }

    public void draw(Pane pane) {
        Canvas canvas = new Canvas(960, 520);
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.setFill(Color.web("#0c1c24"));
        g.fillRect(0, 0, 960, 520);
        g.setFill(Color.web("#080f17"));
        g.fillRoundRect(39, 27, 882, 466, 310, 310);
        g.setFill(new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE, new Stop(0, Color.web("#394651")), new Stop(1, Color.web("#25313d"))));
        g.fillRoundRect(47, 35, 866, 450, 300, 300);
        g.setFill(Color.web("#102b30"));
        g.fillRoundRect(155, 143, 650, 234, 88, 88);
        g.setLineWidth(7);
        g.setStroke(Color.web("#d45b6b"));
        g.strokeRoundRect(49, 37, 862, 446, 296, 296);
        g.strokeRoundRect(155, 143, 650, 234, 88, 88);
        g.setStroke(Color.web("#e5e5e1"));
        g.setLineDashes(6, 18);
        g.strokeRoundRect(49, 37, 862, 446, 296, 296);
        g.strokeRoundRect(155, 143, 650, 234, 88, 88);
        g.setStroke(Color.web("#667781"));
        g.setLineWidth(2);
        g.setLineDashes(18, 15);
        g.strokeRoundRect(102, 90, 756, 340, 190, 190);
        g.setLineDashes();
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 3; j++) {
                g.setFill((i + j) % 2 == 0 ? Color.WHITE : Color.web("#172332"));
                g.fillRect(468 + j * 8, 36 + i * 9, 8, 9);
            }
        }
        g.setStroke(Color.web("#244248"));
        g.strokeRoundRect(275, 192, 410, 136, 44, 44);
        g.setFill(Color.web("#8aa7aa"));
        g.setFont(Font.font("System", FontWeight.BOLD, 16));
        g.setTextAlign(TextAlignment.CENTER);

        g.setFont(Font.font("System", FontWeight.BOLD, 35));
        g.fillText("Race Beyond Limits", 480, 250);

        g.setTextAlign(TextAlignment.LEFT);

        g.setTextAlign(TextAlignment.LEFT);
        for (int x : new int[]{205, 235, 725, 755}) {
            for (int y : new int[]{190, 330}) {
                g.setFill(Color.web("#0b2025"));
                g.fillOval(x - 12, y - 9, 34, 34);
                g.setFill(Color.web("#23514f"));
                g.fillOval(x - 12, y - 13, 29, 29);
                g.setFill(Color.web("#2c6059"));
                g.fillOval(x - 7, y - 8, 19, 19);
            }
        }
        for (int x : new int[]{205, 475, 755}) {
            for (int y : new int[]{18, 502}) {
                g.setFill(Color.web("#132b36"));
                g.fillOval(x - 35, y - 16, 70, 32);
                g.setFill(Color.web("#a9e0eb"));
                g.fillRect(x - 7, y - 3, 14, 6);
            }
        }
        pane.getChildren().add(canvas);
        debug = new Canvas(960, 520);
        GraphicsContext d = debug.getGraphicsContext2D();
        d.setFill(Color.color(0, 1, 1, .25));
        for (Checkpoint cp : checkpoints) {
            Bounds b = cp.getBounds();
            d.fillRect(b.getMinX(), b.getMinY(), b.getWidth(), b.getHeight());
            d.setStroke(Color.WHITE);
            d.strokeText("" + cp.getNumber(), b.getCenterX(), b.getCenterY());
        }
        debug.setVisible(false);
        pane.getChildren().add(debug);
    }
}
