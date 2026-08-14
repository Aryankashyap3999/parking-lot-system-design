package services;

import java.util.HashMap;
import java.util.Optional;

import models.mobility.Vechicle;
import models.parking.FindSlotStrategy;
import models.parking.ParkingLot;
import models.parking.ParkingSlot;
import models.tickets.Ticket;

public class ParkingLotService {
    private ParkingLot parkingLot;
    private FindSlotStrategy findSlotStrategy;
    private HashMap<String, ParkingSlot> vehicleSlotMap = new HashMap<>();
    private HashMap<String, Ticket> vehicleTicketMap = new HashMap<>();

    public ParkingLotService(ParkingLot parkingLot, FindSlotStrategy findSlotStrategy) {
        this.parkingLot = parkingLot;
        this.findSlotStrategy = findSlotStrategy;
    }

    public void parkCar(Vechicle vechicle) {
        Optional<ParkingSlot> slot = findSlotStrategy.findSLot(parkingLot, vechicle);
        if (!slot.isPresent()) {
            System.out.println("Parking is full !!!!");
            return;
        }
        slot.get().setVehicle(vechicle);
        vehicleSlotMap.put(vechicle.getRegistrationNumber(), slot.get());
        System.out.println("Vehicle parked at slot: ");
        slot.get().display();
        // Lets create a ticket
        Ticket ticket = new Ticket(System.currentTimeMillis(), vechicle, slot.get(),
                parkingLot.getPricingStrategies());
        vehicleTicketMap.put(vechicle.getRegistrationNumber(), ticket);
        ticket.display();
    }

    public void leaveParking(Vechicle vechicle) {
        ParkingSlot slot = vehicleSlotMap.get(vechicle.getRegistrationNumber());
        if (slot == null) {
            System.out.println("Vehicle not found in parking lot");
            return;
        }
        slot.removeVechicle();
        vehicleSlotMap.remove(vechicle.getRegistrationNumber());
        Ticket ticket = vehicleTicketMap.get(vechicle.getRegistrationNumber());
        ticket.setExitTime(System.currentTimeMillis());
        ticket.calculateAndPay();
        vehicleTicketMap.remove(vechicle.getRegistrationNumber());
        System.out.println("Vehicle left parking lot");
    }
}
