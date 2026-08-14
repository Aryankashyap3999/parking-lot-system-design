package services;

import factories.PricingStrategyFactory;
import models.pricing.PricingStrategy;
import models.pricing.PricingStrategyType;
import models.tickets.Ticket;

import java.util.List;

public class PricingService {

    public static long calculateParkingCharge(Ticket ticket) {
        // Check if we have hourly pricing strategy then we need to set the number of hours first
        List<PricingStrategy> pricingStrategies = ticket.getPricingStrategies();
        for (int i = 0; i < pricingStrategies.size(); i++) {
            PricingStrategy strategy = pricingStrategies.get(i);
            if (strategy.getType().equals(PricingStrategyType.HOURLY)) {
                pricingStrategies.set(i, PricingStrategyFactory.createHourlyPricingStrategy(ticket));
            }
        }

        return pricingStrategies.stream().mapToLong(PricingStrategy::calculatePrice).sum();
    }

}
