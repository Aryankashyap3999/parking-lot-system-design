package models.parking;

import java.util.Arrays;
import java.util.List;

import models.mobility.VechicleType;

public class CarParkingSlot extends ParkingSlot implements CarSLot {

    public CarParkingSlot(int slotNumber, ParkingFloor floor, List<VechicleType> supportedVechicles) {
        super(slotNumber, floor, Arrays.asList(VechicleType.BIKE, VechicleType.CAR));
        
    }

}
