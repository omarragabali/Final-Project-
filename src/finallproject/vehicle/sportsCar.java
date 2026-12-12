/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallproject.vehicle;

/**
 *
 * @author omarr
 */
public class sportsCar extends Vehicle {

    
    public sportsCar() {
        super("Sports Car", 310, 265.0/60, 152.0/60);
    }

    @Override
    public void onCollision() {

        
        setSpeed(getSpeed() * 0.6);

        
        setSteeringPenaltyTime(2);
    }
}

