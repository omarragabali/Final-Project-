package finallproject.app;

import finallproject.game.Race;
import finallproject.game.Racer;
import finallproject.objects.Boost;
import finallproject.objects.Obstacle;
import finallproject.objects.OilSpill;
import finallproject.objects.TrackObject;
import finallproject.track.Track;
import finallproject.vehicle.Bike;
import finallproject.vehicle.Truck;
import finallproject.vehicle.Vehicle;
import finallproject.vehicle.sportsCar;

import java.util.*;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.canvas.*;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;

public class FinallProject extends Application {

    private Stage stage;
    private AnimationTimer timer;
    private final Set<KeyCode> keys = EnumSet.noneOf(KeyCode.class);
    private String[] choices = {"Sports Car", "Truck"}, names = {"", ""};
    private int laps = 3;
    private static final double STEP = 1.0 / 60;
    private static final String[] ACC = {"#54dcc6", "#b79af9"};
    private static final String BG = "-fx-background-color: linear-gradient(to bottom right,#17243c,#101725,#1c172c);";
    private static final String PANEL = "-fx-background-color:#1b283e;-fx-background-radius:18;-fx-border-color:#33455c;-fx-border-radius:18;";

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage s) {
        stage = s;
        s.setTitle("Top-Down Racing | Night Series");
        s.focusedProperty().addListener((o, a, b) -> {
            if (!b) {
                keys.clear();
            }
        });
        showMenu();
        s.show();
    }

    private Vehicle createVehicle(String type) {
        return switch (type) {
            case "Truck" ->
                new Truck();
            case "Bike" ->
                new Bike();
            default ->
                new sportsCar();
        };
    }

    private Label label(String text, int size, String color, boolean bold) {
        Label l = new Label(text);
        l.setStyle("-fx-text-fill:" + color + ";-fx-font-size:" + size + "px;-fx-font-weight:" + (bold ? "bold" : "normal") + ";");
        return l;
    }

    private Button button(String text, String color, boolean selected) {
        Button b = new Button(text);
        style(b, color, selected);
        return b;
    }

    private void style(Button b, String c, boolean on) {
        b.setStyle("-fx-background-color:" + (on ? c : "#111c2e") + ";-fx-text-fill:" + (on ? "#10202a" : "#c5d4e7") + ";-fx-font-weight:bold;-fx-background-radius:8;-fx-border-radius:8;-fx-border-color:#33455c;-fx-padding:10 16;");
    }

    private Region space() {
        Region r = new Region();
        HBox.setHgrow(r, Priority.ALWAYS);
        return r;
    }

    private void scene(Parent root, double w, double h) {
        stage.setScene(new Scene(root, w, h));
        stage.sizeToScene();
        stage.setResizable(false);
    }

    private void showMenu() {
        stopTimer();
        VBox menu = new VBox(14);
        menu.setPadding(new Insets(36, 54, 30, 54));
        menu.setStyle(BG);
        menu.getChildren().addAll(label("NIGHT SERIES  /  LOCAL MULTIPLAYER", 12, ACC[0], true), label("Top-Down Racing", 39, "#f1f6fc", true), label("Your name. Your ride. Your race.", 15, "#9aafc8", false));
        HBox cards = new HBox(22, playerCard(0), playerCard(1));
        menu.getChildren().add(cards);
        HBox controls = new HBox(8);
        controls.setAlignment(Pos.CENTER_LEFT);
        controls.getChildren().add(label("Race length", 15, "#b5c6dc", true));
        List<Button> bs = new ArrayList<>();
        for (int n : new int[]{1, 3, 5}) {
            Button b = button("" + n, ACC[0], laps == n);
            bs.add(b);
            b.setOnAction(e -> {
                laps = n;
                for (Button x : bs) {
                    style(x, ACC[0], x == b);
                }
            });
            controls.getChildren().add(b);
        }
        Button start = button("Start Race", ACC[0], true);
        start.setPrefWidth(236);
        start.setOnAction(e -> startRace());
        controls.getChildren().addAll(space(), start);
        menu.getChildren().add(controls);
        Label hint = label("Drive clockwise. Cross all six checkpoints before the finish line.", 12, "#9aafc8", false);
        hint.setMaxWidth(Double.MAX_VALUE);
        hint.setAlignment(Pos.CENTER);
        menu.getChildren().add(hint);
        scene(menu, 960, 680);
    }

    private VBox playerCard(int i) {
        String c = ACC[i];
        VBox box = new VBox(10);
        box.setStyle(PANEL);
        box.setPadding(new Insets(20, 22, 18, 22));
        box.setPrefWidth(415);
        HBox title = new HBox(label("PLAYER " + (i + 1), 14, c, true), space(), label(i == 0 ? "W / A / S / D" : "Arrow keys", 12, "#9aafc8", false));
        TextField name = new TextField(names[i]);
        name.setPromptText("Enter your driver name");
        name.setStyle("-fx-background-color:#101929;-fx-text-fill:white;-fx-prompt-text-fill:#8299b3;-fx-padding:12;-fx-background-radius:8;");
        name.textProperty().addListener((o, a, b) -> names[i] = b);
        Pane preview = new Pane();
        preview.setPrefSize(368, 116);
        preview.setStyle("-fx-background-color:linear-gradient(to right,#101c2f,#25374a);-fx-background-radius:6;");
        Label garage = label("", 11, c, true);
        garage.relocate(12, 8);
        HBox options = new HBox(7);
        VBox stats = new VBox(4);
        List<Button> buttons = new ArrayList<>();
        Runnable refresh = () -> {
            preview.getChildren().clear();
            garage.setText("GARAGE / " + choices[i].toUpperCase());
            Ellipse glow = new Ellipse(184, 65, 96, 34);
            glow.setFill(Color.web(c, .10));
            glow.setStroke(Color.web(c, .35));
            Group car = car(choices[i], c, i + 1);
            car.setScaleX(3);
            car.setScaleY(3);
            car.setRotate(-13);
            car.setTranslateX(184);
            car.setTranslateY(66);
            preview.getChildren().addAll(glow, car, garage);
            Vehicle v = createVehicle(choices[i]);
            stats.getChildren().setAll(stat("Top speed", v.getTopSpeed(), 310, "px/s", c), stat("Acceleration", v.getAcceleration() * 60, 300, "px/s²", c), stat("Handling", v.getHandling() * 60, 300, "°/s", c));
            for (Button b : buttons) {
                style(b, c, b.getText().equals(choices[i]));
            }
        };
        for (String type : new String[]{"Sports Car", "Truck", "Bike"}) {
            Button b = button(type, c, type.equals(choices[i]));
            buttons.add(b);
            options.getChildren().add(b);
            b.setOnAction(e -> {
                choices[i] = type;
                refresh.run();
            });
        }
        refresh.run();
        box.getChildren().addAll(title, label("DRIVER NAME", 11, "#b5c6dc", true), name, preview, label("READY / PLAYER " + (i + 1), 12, c, true), options, stats);
        return box;
    }

    private HBox stat(String title, double val, double max, String unit, String c) {
        Label l = label(title, 11, "#b5c6dc", false);
        l.setPrefWidth(84);
        ProgressBar p = new ProgressBar(Math.min(1, val / max));
        p.setPrefWidth(143);
        p.setPrefHeight(8);
        p.setStyle("-fx-accent:" + c + ";");
        Label value = label(String.format("%.0f %s", val, unit), 11, "#edf5ff", true);
        HBox h = new HBox(8, l, p, space(), value);
        h.setAlignment(Pos.CENTER_LEFT);
        return h;
    }

    private Rectangle rect(double x, double y, double w, double h, String color, double arc) {
        Rectangle r = new Rectangle(x, y, w, h);
        r.setFill(Color.web(color));
        r.setArcWidth(arc);
        r.setArcHeight(arc);
        return r;
    }

    private Group car(String type, String c, int player) {
        Group g = new Group();
        boolean bike = type.equals("Bike"), truck = type.equals("Truck");
        double w = bike ? 9 : truck ? 20 : 18;
        g.getChildren().add(rect(-20, -w / 2 - 2, 40, w + 4, "#080e18", 6));
        for (int x : new int[]{-13, 9}) {
            for (int y : new int[]{-12, 8}) {
                if (!bike) {
                    g.getChildren().add(rect(x, y, 9, 5, "#0a101a", 2));
                }
            }
        }
        if (bike) {
            g.getChildren().addAll(rect(-17, -4, 34, 8, "#172633", 4), rect(-10, -6, 26, 12, c, 12), rect(-15, -4, 12, 8, "#314456", 3), rect(8, -2, 11, 4, "#b7faf2", 3));
        } else {
            g.getChildren().add(rect(-19, -w / 2, 38, w, c, 7));
            if (truck) {
                g.getChildren().add(rect(-17, -8, 22, 16, "#354154", 2));
                for (int x = -14; x < 3; x += 5) {
                    g.getChildren().add(rect(x, -7, 1, 14, "#a9a2bd", 0));
                }
                g.getChildren().add(rect(10, -7, 6, 14, "#223446", 2));
            } else {
                g.getChildren().addAll(rect(-12, -7, 6, 14, "#243946", 2), rect(3, -7, 8, 14, "#203546", 3), rect(-20, -11, 4, 22, c, 2));
            }
            for (int y : new int[]{-7, 5}) {
                g.getChildren().addAll(rect(15, y, 4, 3, "#e5ffff", 1), rect(-19, y, 3, 3, "#ff6475", 1));
            }
        }
        Circle badge = new Circle(0, 0, 5, Color.web("#0c1725"));
        Label n = label("" + player, 8, "white", true);
        n.relocate(-2.5, -6);
        g.getChildren().addAll(badge, n);
        return g;
    }

    private void place(Vehicle v, Point2D p) {
        v.setX(p.getX());
        v.setY(p.getY());
        v.setHeading(0);
    }

    private void draw(Group g, Vehicle v) {
        g.setTranslateX(v.getX());
        g.setTranslateY(v.getY());
        g.setRotate(v.getHeading());
    }

    private Bounds bounds(Vehicle v) {
        return new BoundingBox(v.getX() - 10, v.getY() - 7, 20, 14);
    }

    private void drive(Vehicle v, Track t, KeyCode up, KeyCode down, KeyCode left, KeyCode right) {
        if (keys.contains(up)) {
            v.throttle();
        } else if (keys.contains(down)) {
            v.reverse();
        } else {
            v.brake();
        }
        if (keys.contains(left)) {
            v.turnLeft();
        } else if (keys.contains(right)) {
            v.turnRight();
        }
        double x = v.getX(), y = v.getY();
        v.move(STEP);
        if (!t.isOnRoad(v.getX(), v.getY())) {
            v.setX(x);
            v.setY(y);
            v.setSpeed(0);
        }
    }

    private String name(int i) {
        return names[i].isBlank() ? "Player " + (i + 1) : names[i].strip();
    }

    private String time(double s) {
        int cs = (int) (s * 100);
        return String.format("%02d:%02d.%02d", cs / 6000, cs / 100 % 60, cs % 100);
    }

    private void startRace() {
        stopTimer();
        Track track = new Track();
        Vehicle a = createVehicle(choices[0]), b = createVehicle(choices[1]);
        place(a, track.getPlayer1Start());
        place(b, track.getPlayer2Start());
        Pane road = new Pane();
        road.setPrefSize(960, 520);
        track.draw(road);
        List<TrackObject> objects = List.of(new Obstacle(628, 60), new Obstacle(865, 315), new Obstacle(370, 450), new Boost(837, 190), new Boost(555, 398), new Boost(105, 270), new OilSpill(730, 100), new OilSpill(250, 415), new OilSpill(70, 200));
        for (TrackObject o : objects) {
            o.addTo(road);
        }
        Race race = new Race(track, laps, name(0), name(1), (r, bb) -> {
            Vehicle v = r.getPlayerNumber() == 1 ? a : b;
            for (TrackObject o : objects) {
                o.checkCollision(v, bb);
            }
        });
        Group ca = car(choices[0], ACC[0], 1), cb = car(choices[1], ACC[1], 2);
        road.getChildren().addAll(ca, cb);
        draw(ca, a);
        draw(cb, b);
        Label countdown = label("3", 82, "white", true);
        countdown.setMouseTransparent(true);
        StackPane field = new StackPane(road, countdown);
        field.setPrefSize(960, 520);
        VBox p1 = new VBox(5), p2 = new VBox(5);
        for (VBox p : List.of(p1, p2)) {
            p.setStyle(PANEL);
            p.setPadding(new Insets(12));
            p.setPrefWidth(330);
        }
        Label clock = label("00:00.00", 24, "white", true);
        Canvas map = new Canvas(166, 78);
        VBox mid = new VBox(4, label("LIVE MAP / RACE TIME", 10, "#a0b5cb", true), map, clock);
        mid.setAlignment(Pos.CENTER);
        HBox hud = new HBox(24, p1, mid, p2);
        hud.setAlignment(Pos.CENTER);
        hud.setPadding(new Insets(8));
        Label footer = label("W A S D  •  Player 1       /       Arrows  •  Player 2       /       F2  •  Checkpoints", 12, "#a9bcd1", false);
        footer.setMaxWidth(Double.MAX_VALUE);
        footer.setAlignment(Pos.CENTER);
        VBox root = new VBox(8, hud, field, footer);
        root.setStyle("-fx-background-color:#0e1925;");
        scene(root, 960, 730);
        Scene s = stage.getScene();
        s.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.F2 && !keys.contains(KeyCode.F2)) {
                track.toggleDebug();
            }
            keys.add(e.getCode());
        });
        s.setOnKeyReleased(e -> keys.remove(e.getCode()));
        root.requestFocus();
        Runnable update = () -> {
            hud(p1, race.getPlayer1(), a, 0, race.getRaceTime());
            hud(p2, race.getPlayer2(), b, 1, race.getRaceTime());
            clock.setText(time(race.getRaceTime()));
            GraphicsContext g = map.getGraphicsContext2D();
            g.clearRect(0, 0, 166, 78);
            g.setStroke(Color.web("#354e60"));
            g.setLineWidth(18);
            g.strokeRoundRect(10, 10, 146, 58, 34, 34);
            for (int i = 0; i < 2; i++) {
                Vehicle v = i == 0 ? a : b;
                g.setFill(Color.web(ACC[i]));
                g.fillOval(v.getX() / 960 * 146 + 8, v.getY() / 520 * 58 + 8, 6, 6);
            }
        };
        update.run();
        timer = new AnimationTimer() {
            long last;
            double acc;

            public void handle(long now) {
                if (last == 0) {
                    last = now;
                    return;
                }
                acc += Math.min(.1, (now - last) / 1e9);
                last = now;
                while (acc >= STEP) {
                    Bounds pa = bounds(a), pb = bounds(b);
                    if (race.canDrive()) {
                        for (TrackObject o : objects) {
                            o.update(STEP);
                        }
                        drive(a, track, KeyCode.W, KeyCode.S, KeyCode.A, KeyCode.D);
                        drive(b, track, KeyCode.UP, KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT);
                    }
                    race.update(STEP, pa, bounds(a), pb, bounds(b));
                    acc -= STEP;
                    if (race.getWinner() != null) {
                        break;
                    }
                }
                draw(ca, a);
                draw(cb, b);
                countdown.setText(race.getCountdownText());
                update.run();
                if (race.getWinner() != null) {
                    stopTimer();
                    winner(field, race, a, b, countdown);
                }
            }
        };
        timer.start();
    }

    private void hud(VBox p, Racer r, Vehicle v, int i, double now) {
        p.getChildren().setAll(label(r.getName() + "  |  " + v.getName(), 14, ACC[i], true), label("LAPS " + r.getLap() + "/" + laps + "  /  CP " + (r.getNextCheckpoint() == 7 ? "FINISH" : r.getNextCheckpoint()), 13, ACC[i], true), stat("SPEED", Math.abs(v.getActualSpeed()), v.getTopSpeed() * 1.5, "px/s", ACC[i]), stat("BOOST", v.getBoostTimeRemaining(), 2, "s", ACC[i]), label("LAP  " + time(r.getLapTime(now)) + "      BEST  " + (Double.isFinite(r.getBestLap()) ? time(r.getBestLap()) : "--:--.--"), 11, "#b5c6dc", true));
    }

    private void winner(StackPane field, Race race, Vehicle a, Vehicle b, Label countdown) {
        countdown.setVisible(false);
        Racer win = race.getWinner(), other = win == race.getPlayer1() ? race.getPlayer2() : race.getPlayer1();
        int i = win.getPlayerNumber() - 1;
        VBox panel = new VBox(13);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(22));
        panel.setMaxSize(640, 450);
        panel.setStyle(PANEL + "-fx-border-color:" + ACC[i] + ";");
        Group car = car(choices[i], ACC[i], i + 1);
        car.setScaleX(2.6);
        car.setScaleY(2.6);
        car.setRotate(-12);
        StackPane preview = new StackPane(car);
        preview.setPrefHeight(86);
        Button restart = button("Restart", ACC[0], true), menu = button("Back to Menu", ACC[0], false);
        restart.setOnAction(e -> startRace());
        menu.setOnAction(e -> showMenu());
        HBox buttons = new HBox(16, restart, menu);
        buttons.setAlignment(Pos.CENTER);
        panel.getChildren().addAll(label("RACE COMPLETE / CHAMPION", 13, ACC[i], true), label(win.getName() + " wins!", 34, "white", true), preview, label(choices[i] + " / " + laps + " LAPS / " + time(win.getFinishTime()), 16, "#b9cce1", true), result("01", win, time(win.getFinishTime()), ACC[i]), result("02", other, "RACE STOPPED", ACC[1 - i]), label("Runner-up: " + other.getLap() + "/" + laps + " laps completed.", 12, "#9aafc8", false), buttons);
        StackPane shade = new StackPane(panel);
        shade.setStyle("-fx-background-color:rgba(5,10,18,.78);");
        field.getChildren().add(shade);
    }

    private HBox result(String rank, Racer r, String time, String c) {
        HBox row = new HBox(15, label(rank, 25, c, true), new VBox(label(r.getName(), 16, "white", true), label(choices[r.getPlayerNumber() - 1], 12, "#9aafc8", false)), space(), label(time, 17, "white", true));
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(12));
        row.setStyle("-fx-background-color:#101a2a;-fx-background-radius:8;");
        return row;
    }

    private void stopTimer() {
        if (timer != null) {
            timer.stop();
        }
        keys.clear();
    }

    public void stop() {
        stopTimer();
    }
}
