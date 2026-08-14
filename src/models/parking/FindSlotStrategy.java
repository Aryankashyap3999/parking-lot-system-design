package models.parking;

import java.util.Optional;

import models.mobility.Vechicle;

public interface FindSlotStrategy {
    Optional<ParkingSlot> findSLot(ParkingLot parkingLot, Vechicle vechicle);
}
