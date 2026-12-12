/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject.vehicle;

/**
 *
 * @author omarr
 */
public class Truck extends Vehicle {

    // Constructor
    public Truck() {
        super("Truck", 224, 158.0/60, 120.0/60);
    }

    @Override
    public void onCollision() {

        setSpeed(getSpeed() * 0.8);
    }
}

