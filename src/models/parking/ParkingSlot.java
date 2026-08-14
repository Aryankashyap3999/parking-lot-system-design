package models.parking;

import java.util.List;
import java.util.Optional;

import models.mobility.VechicleType;
import models.mobility.Vechicle;

public abstract class ParkingSlot {

    private final  List<VechicleType> supportedVechicles;
    private final int slotNumber;
    private ParkingSlotStatus status;
    private ParkingFloor floor;
    private Optional<Vechicle> vehicle;

    public ParkingSlot(int slotNumber, ParkingFloor floor, List<VechicleType> supportedVechicles) {
        this.slotNumber = slotNumber;
        this.floor = floor;
        this.status = ParkingSlotStatus.EMPTY;
        this.floor.addParkingSlot(this);
        this.supportedVechicles = supportedVechicles;
    }

    public List<VechicleType> getSupportedVechicles() {
        return supportedVechicles;
    }


    public ParkingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ParkingSlotStatus status) {
        this.status = status;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public ParkingFloor getFloor() {
        return floor;
    }

    public void setFloor(ParkingFloor floor) {
        this.floor = floor;
    }

    public Optional<Vechicle> getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vechicle vehicle) {
        this.status = ParkingSlotStatus.OCCUPIED;
        this.vehicle = Optional.of(vehicle);
    }

    public void removeVechicle() {
        this.status = ParkingSlotStatus.EMPTY;
        this.vehicle = Optional.empty();
    }

    public boolean isSlotAvailable() {
        return this.status == ParkingSlotStatus.EMPTY;
    }


    public boolean isVehicleSupported(Vechicle vechicle) {
        return supportedVechicles.contains(vechicle.getType());
    }

    public void display() {
        System.out.println("Floor " + floor.getFloorNumber() + ", Slot " + slotNumber);
    }

}
