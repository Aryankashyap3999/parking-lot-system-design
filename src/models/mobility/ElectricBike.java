package models.mobility;

public class ElectricBike extends Vechicle implements ElectricVechicle {

    private float chargeLevel;

    public ElectricBike(String registrationNumber, String color) {
        super(registrationNumber, color, VechicleType.ELECTRIC_BIKE);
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
