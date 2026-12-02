/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject;

/**
 *
 * @author omarr
 */
public class Truck extends Vehicle {

    // Constructor
    public Truck() {
        super("Truck", 120, 2, 1);
    }

    @Override
    public void onCollision() {

        // Lose 20% of speed
        setSpeed(getSpeed() * 0.8);
    }
}
