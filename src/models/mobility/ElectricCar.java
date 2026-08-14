package models.mobility;

public class ElectricCar extends Vechicle implements ElectricVechicle {

    private float chargeLevel;

    public ElectricCar(String registrationNumber, String color) {
        super(registrationNumber, color, VechicleType.ELECTRIC_CAR);
        this.chargeLevel = 0.0f;
    }

    @Override
    public void charge() {
        chargeLevel = 100.0f;
    }

    @Override
    public float getChargeLevel() {
        return chargeLevel;
    }
}
