package models.mobility;

public class Car extends Vechicle {

    public Car(String registrationNumber, String color) {
        super(registrationNumber, color, VechicleType.CAR);
    }
}
