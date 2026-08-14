package models.pricing;

public class ConstantPricingStrategy implements PricingStrategy {

    private final int price;

    public ConstantPricingStrategy(int price) {
        this.price = price;
    }

    @Override
    public long calculatePrice() {
        return price;
    }

    @Override
    public PricingStrategyType getType() {
        return PricingStrategyType.CONSTANT;
    }

}
