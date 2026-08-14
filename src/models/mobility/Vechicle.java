package models.mobility;

public abstract class Vechicle {
    private String registrationNumber;
    private String color;

    private VechicleType type;

    protected Vechicle(String registrationNumber, String color, VechicleType type) {
        this.registrationNumber = registrationNumber;
        this.color = color;
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public VechicleType getType() {
        return type;
    }

    public void setType(VechicleType type) {
        this.type = type;
    }
}
