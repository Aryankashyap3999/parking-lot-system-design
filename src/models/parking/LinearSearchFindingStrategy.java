package models.parking;

import java.util.Optional;

import models.mobility.Vechicle;

public class LinearSearchFindingStrategy implements FindSlotStrategy{

    @Override
    public Optional<ParkingSlot> findSLot(ParkingLot parkingLot, Vechicle vechicle) {
        for (ParkingFloor floor : parkingLot.getFloors()) {
            for (ParkingSlot slot : floor.getParkingSlots()) {
                if (slot.isSlotAvailable() && slot.isVehicleSupported(vechicle)) {
                    return Optional.of(slot);
                }
            }
        }
        System.out.println("No slot available");
        return Optional.empty();
    }
    
}
