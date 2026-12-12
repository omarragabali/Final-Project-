/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject.vehicle;

/**
 *
 * @author omarr
 */
public abstract class Vehicle {

    private String name;
    private double topSpeed;
    private double speed;
    private double acceleration;
    private double handling;
    private double x;
    private double y;
    private double heading;
    private double steeringPenaltyTime;
    private double boostMultiplier = 1.0;
    private double boostTimeRemaining = 0;

    public Vehicle(String name, double topSpeed,
            double acceleration, double handling) {

        this.name = name;
        this.topSpeed = topSpeed;
        this.acceleration = acceleration;
        this.handling = handling;

        this.speed = 0;
        this.x = 0;
        this.y = 0;
        this.heading = 0;
        this.steeringPenaltyTime = 0;
    }

    public String getName() {
        return name;
    }

    public double getTopSpeed() {
        return topSpeed;
    }

    public double getSpeed() {
        return speed;
    }

    public double getAcceleration() {
        return acceleration;
    }

    public double getHandling() {
        return handling;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getHeading() {
        return heading;
    }

    public double getSteeringPenaltyTime() {
        return steeringPenaltyTime;
    }

    public void setSpeed(double speed) {
        if (speed > topSpeed) {
            this.speed = topSpeed;
        } else if (speed < -topSpeed / 4) {
            this.speed = -topSpeed / 4;
        } else {
            this.speed = speed;
        }
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setHeading(double heading) {
        this.heading = heading;
    }

    public void setSteeringPenaltyTime(double time) {
        this.steeringPenaltyTime = Math.max(0, time);
    }

    public void throttle() {
        setSpeed(speed + acceleration);
    }

    public void brake() {
        if (speed > 0) {
            speed = Math.max(0, speed - acceleration);
        } else if (speed < 0) {
            speed = Math.min(0, speed + acceleration);
        }
    }

    public void reverse() {
        if (speed > 0) {
            brake();
        } else {
            setSpeed(speed - acceleration);
        }
    }

    public void turnLeft() {
        if (steeringPenaltyTime > 0) {
            heading -= 0;
        } else {
            heading -= handling;
        }
    }

    public void turnRight() {
        if (steeringPenaltyTime > 0) {
            heading += 0;
        } else {
            heading += handling;
        }
    }

    public void move(double deltaTime) {

        double angle = Math.toRadians(heading);

        double currentSpeed = speed;

        if (boostTimeRemaining > 0) {
            currentSpeed *= boostMultiplier;
            boostTimeRemaining = Math.max(0, boostTimeRemaining - deltaTime);
        } else {
            boostMultiplier = 1.0;
        }

        x += currentSpeed * Math.cos(angle) * deltaTime;
        y += currentSpeed * Math.sin(angle) * deltaTime;

        steeringPenaltyTime
                = Math.max(0, steeringPenaltyTime - deltaTime);
    }

    public double getBoostTimeRemaining() {
        return boostTimeRemaining;
    }

    public double getActualSpeed() {
        return speed * (boostTimeRemaining > 0 ? boostMultiplier : 1);
    }

    public abstract void onCollision();

    public void applyBoost(double multiplier, double duration) {
        boostMultiplier = multiplier;
        boostTimeRemaining = duration;
    }

}
