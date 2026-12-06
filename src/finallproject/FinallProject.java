package finallproject;

import java.util.*;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class FinallProject extends Application {
    private Stage stage;
    private AnimationTimer timer;
    private final Set<KeyCode> keys = EnumSet.noneOf(KeyCode.class);
    private String choice1 = "Sports Car", choice2 = "Bike";
    private int laps = 3;
    private static final double STEP = 1.0 / 60;

    public static void main(String[] args) { launch(args); }

    @Override public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Top-Down Racing");
        stage.focusedProperty().addListener((o, old, focused) -> { if (!focused) keys.clear(); });
        showMenu();
        stage.show();
    }

    // 1. Vehicle and lap selection
    private Vehicle createVehicle(String name) {
        switch (name) {
            case "Truck": return new Truck();
            case "Bike": return new Bike();
            default: return new sportsCar();
        }
    }
    private String stats(String name) {
        Vehicle v = createVehicle(name);
        return String.format("Top speed: %.0f%nAcceleration: %.0f%nHandling: %.0f", v.getTopSpeed(), v.getAcceleration(), v.getHandling());
    }
    private ComboBox<String> vehicleBox(String selected) {
        ComboBox<String> box = new ComboBox<>();
        box.getItems().addAll("Sports Car", "Truck", "Bike");
        box.setValue(selected);
        return box;
    }
    private void showMenu() {
        stopTimer();
        ComboBox<String> p1 = vehicleBox(choice1), p2 = vehicleBox(choice2);
        Label s1 = new Label(stats(choice1)), s2 = new Label(stats(choice2));
        p1.setOnAction(e -> s1.setText(stats(p1.getValue())));
        p2.setOnAction(e -> s2.setText(stats(p2.getValue())));
        ComboBox<Integer> lapBox = new ComboBox<>();
        lapBox.getItems().addAll(1, 3, 5); lapBox.setValue(laps);
        Button start = new Button("Start Race");
        start.setOnAction(e -> { choice1 = p1.getValue(); choice2 = p2.getValue(); laps = lapBox.getValue(); startRace(); });
        VBox a = new VBox(10, new Label("Player 1 - WASD"), p1, s1);
        VBox b = new VBox(10, new Label("Player 2 - Arrow keys"), p2, s2);
        HBox players = new HBox(60, a, b); players.setAlignment(Pos.CENTER);
        Label title = new Label("TOP-DOWN RACING"); title.setStyle("-fx-font-size: 30px; -fx-font-weight: bold;");
        VBox menu = new VBox(25, title, players, new Label("Number of laps"), lapBox, start);
        menu.setAlignment(Pos.CENTER); menu.setPadding(new Insets(25));
        stage.setScene(new Scene(menu, 650, 420)); stage.sizeToScene();
    }

    // 2. Race scene and integration with Tasks 1-4
    private void startRace() {
        stopTimer();
        Track track = new Track();
        Vehicle v1 = createVehicle(choice1), v2 = createVehicle(choice2);
        // Side by side, heading left on the bottom straight (clockwise).
        place(v1, 455, 475); place(v2, 455, 515);
        Pane road = new Pane(); track.draw(road);
        road.setMinSize(track.getWidth(), track.getHeight());
        road.setMaxSize(track.getWidth(), track.getHeight());
        List<TrackObject> objects = Arrays.asList(new Obstacle(175, 310), new Obstacle(825, 310), new Boost(350, 100), new Boost(600, 510), new OilSpill(680, 125));
        for (TrackObject object : objects) object.addTo(road);
        Race race = new Race(track, laps, "Player 1", "Player 2", (racer, bounds) -> {
            Vehicle v = racer.getPlayerNumber() == 1 ? v1 : v2;
            for (TrackObject object : objects) if (object.touches(bounds)) object.applyEffect(v);
        });
        Group car1 = car(Color.DODGERBLUE), car2 = car(Color.ORANGE);
        road.getChildren().addAll(car1, car2);
        drawCar(car1, v1); drawCar(car2, v2);
        Label countdown = new Label("3");
        countdown.setStyle("-fx-font-size: 64px; -fx-font-weight: bold; -fx-text-fill: white;");
        countdown.setMouseTransparent(true);
        StackPane field = new StackPane(road, countdown);
        Label hud1 = new Label(), hud2 = new Label(), clock = new Label();
        HBox hud = new HBox(35, hud1, clock, hud2); hud.setAlignment(Pos.CENTER); hud.setPadding(new Insets(10));
        VBox root = new VBox(hud, field);
        Scene scene = new Scene(root);
        scene.setOnKeyPressed(e -> keys.add(e.getCode()));
        scene.setOnKeyReleased(e -> keys.remove(e.getCode()));
        stage.setScene(scene); stage.sizeToScene(); root.requestFocus();
        updateHUD(race, v1, v2, hud1, hud2, clock);

        // 3. Fixed-step game loop: both players updated together
        timer = new AnimationTimer() {
            private long last;
            private double accumulator;
            @Override public void handle(long now) {
                if (last == 0) { last = now; return; }
                accumulator += Math.min((now - last) / 1e9, 0.1); last = now;
                while (accumulator >= STEP) {
                    Bounds before1 = bounds(v1), before2 = bounds(v2);
                    if (race.canDrive()) {
                        drive(v1, track, KeyCode.W, KeyCode.S, KeyCode.A, KeyCode.D);
                        drive(v2, track, KeyCode.UP, KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT);
                    }
                    race.update(STEP, before1, bounds(v1), before2, bounds(v2));
                    accumulator -= STEP;
                    if (race.getWinner() != null) break;
                }
                drawCar(car1, v1); drawCar(car2, v2);
                countdown.setText(race.getCountdownText());
                updateHUD(race, v1, v2, hud1, hud2, clock);
                if (race.getWinner() != null) { stopTimer(); showWinner(race); }
            }
        };
        timer.start();
    }

    // 4. Keyboard controls and track boundaries
    private void place(Vehicle v, double x, double y) { v.setX(x); v.setY(y); v.setHeading(180); }
    private void drive(Vehicle v, Track track, KeyCode up, KeyCode down, KeyCode left, KeyCode right) {
        if (keys.contains(up)) v.throttle();
        else if (keys.contains(down)) v.reverse();
        if (keys.contains(left)) v.turnLeft();
        if (keys.contains(right)) v.turnRight();
        if (!track.isOnRoad(v.getX(), v.getY())) v.setSpeed(v.getSpeed() * 0.85);
        v.move(STEP);
        double x = Math.max(18, Math.min(track.getWidth() - 18, v.getX()));
        double y = Math.max(18, Math.min(track.getHeight() - 18, v.getY()));
        if (x != v.getX() || y != v.getY()) v.setSpeed(0);
        v.setX(x); v.setY(y);
    }
    private Bounds bounds(Vehicle v) {
        double a = Math.toRadians(v.getHeading());
        double w = 32 * Math.abs(Math.cos(a)) + 18 * Math.abs(Math.sin(a));
        double h = 32 * Math.abs(Math.sin(a)) + 18 * Math.abs(Math.cos(a));
        return new BoundingBox(v.getX()-w/2, v.getY()-h/2, w, h);
    }

    // 5. Vehicle drawing and rotation (Bonus)
    private Group car(Color color) {
        Rectangle body = new Rectangle(-16, -9, 32, 18); body.setFill(color); body.setArcWidth(6); body.setArcHeight(6);
        Rectangle front = new Rectangle(5, -6, 7, 12); front.setFill(Color.WHITE);
        return new Group(body, front);
    }
    private void drawCar(Group car, Vehicle v) { car.setTranslateX(v.getX()); car.setTranslateY(v.getY()); car.setRotate(v.getHeading()); }

    // 6. Heads-up display
    private void updateHUD(Race race, Vehicle v1, Vehicle v2, Label p1, Label p2, Label clock) {
        p1.setText(hudText(race.getPlayer1(), v1)); p2.setText(hudText(race.getPlayer2(), v2));
        clock.setText(String.format("Time: %.1f s", race.getRaceTime()));
    }
    private String hudText(Racer r, Vehicle v) {
        return String.format("%s | %s%nLap %d/%d | Speed: %.0f px/s", r.getName(), v.getName(), Math.min(r.getLap()+1, laps), laps, Math.abs(v.getSpeed()));
    }

    // 7. Winner screen and navigation
    private void showWinner(Race race) {
        Label winner = new Label(race.getWinner().getName() + " wins!"); winner.setStyle("-fx-font-size: 32px; -fx-font-weight: bold;");
        Label time = new Label(String.format("Race time: %.2f seconds", race.getWinner().getFinishTime()));
        Button restart = new Button("Restart"), menu = new Button("Back to Menu");
        restart.setOnAction(e -> startRace()); menu.setOnAction(e -> showMenu());
        VBox root = new VBox(20, winner, time, restart, menu); root.setAlignment(Pos.CENTER);
        stage.setScene(new Scene(root, 500, 350)); stage.sizeToScene();
    }
    private void stopTimer() { if (timer != null) timer.stop(); keys.clear(); }
    @Override public void stop() { stopTimer(); }
}
