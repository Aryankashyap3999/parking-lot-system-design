package models.parking;

import java.util.Arrays;

import models.mobility.VechicleType;

public class BikeParkingSlot extends ParkingSlot implements BikeSlot {

    public BikeParkingSlot(int slotNumber, ParkingFloor floor) {
        super(slotNumber, floor, Arrays.asList(VechicleType.BIKE));
    }

}
