/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package finallproject;

/**
 *
 * @author omarr
 */
public class FinallProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {


        Vehicle car = new sportsCar();
        Vehicle truck = new Truck();
        Vehicle bike = new Bike();

        car.setSpeed(100);
        truck.setSpeed(100);
        bike.setSpeed(100);

        car.onCollision();
        truck.onCollision();
        bike.onCollision();

        System.out.println(car.getName()
                + ": " + car.getSpeed());

        System.out.println(truck.getName()
                + ": " + truck.getSpeed());

        System.out.println(bike.getName()
                + ": " + bike.getSpeed());
    }
    
}
