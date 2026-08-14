package models.tickets;

import models.mobility.Vechicle;
import models.parking.ParkingSlot;
import models.payments.PaymentStrategy;
import models.pricing.PricingStrategy;
import services.PricingService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Ticket {

    private String id;
    private Long entryTime;
    private Optional<Long> exitTime;
    private Vechicle vechicle;
    private ParkingSlot parkingSlot;
    private List<PricingStrategy> pricingStrategies;
    private Optional<PaymentStrategy> paymentStrategy;

    public Ticket(Long entryTime, Vechicle vechicle, ParkingSlot parkingSlot,
            List<PricingStrategy> pricingStrategies) {
        this.entryTime = entryTime;
        this.vechicle = vechicle;
        this.parkingSlot = parkingSlot;
        this.pricingStrategies = pricingStrategies;
        this.exitTime = Optional.empty();
        this.paymentStrategy = Optional.empty();
        this.id = UUID.randomUUID().toString();
    }

    public void setExitTime(Long exitTime) {
        this.exitTime = Optional.of(exitTime);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = Optional.of(paymentStrategy);
    }

    public Long getEntryTime() {
        return entryTime;
    }

    public Optional<Long> getExitTime() {
        return exitTime;
    }

    public List<PricingStrategy> getPricingStrategies() {
        return pricingStrategies;
    }

    public Vechicle getVechicle() {
        return vechicle;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public Optional<PaymentStrategy> getPaymentStrategy() {
        return paymentStrategy;
    }

    public void calculateAndPay() {
        long price = PricingService.calculateParkingCharge(this);
        System.out.println("Price calculated: " + price);
        paymentStrategy.get().pay(price);
    }

    public void display() {
        System.out.println("Ticket ID: " + id);
        System.out.println("Entry Time: " + entryTime);
        System.out.println("Vehicle: " + vechicle.getRegistrationNumber());
        System.out.println("Parking Slot: " + parkingSlot.getSlotNumber());
    }

}
