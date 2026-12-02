/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject;

/**
 *
 * @author omarr
 */
public class Bike extends Vehicle {

    // Constructor
    public Bike() {
        super("Bike", 180, 4, 5);
    }

    @Override
    public void onCollision() {

        // Lose 70% of speed
        setSpeed(getSpeed() * 0.3);
    }
}
