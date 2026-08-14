package models.mobility;

public class Bike extends Vechicle {

    public Bike(String registrationNumber, String color) {
        super(registrationNumber, color, VechicleType.BIKE);
    }
}
