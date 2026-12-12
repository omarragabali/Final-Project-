/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject.vehicle;

/**
 *
 * @author omarr
 */
public class Bike extends Vehicle {

    // Constructor
    public Bike() {
        super("Bike", 270, 220.0/60, 203.0/60);
    }

    @Override
    public void onCollision() {
        setSpeed(getSpeed() * 0.3);
    }
}

