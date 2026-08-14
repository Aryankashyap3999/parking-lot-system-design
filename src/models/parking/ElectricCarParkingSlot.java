package models.parking;

import java.util.Arrays;
import java.util.List;

import models.mobility.VechicleType;

public class ElectricCarParkingSlot extends ParkingSlot implements ElectricSlot, CarSLot {

    public ElectricCarParkingSlot(int slotNumber, ParkingFloor floor, List<VechicleType> supportedVechicles) {
        super(slotNumber, floor, Arrays.asList(VechicleType.ELECTRIC_BIKE, VechicleType.ELECTRIC_CAR));
        //TODO Auto-generated constructor stub
    }

    @Override
    public void chargeVehicle() {
        // TODO Auto-generated method stub
        System.out.println("Charging Electric Vechicle");
    }
    
}
