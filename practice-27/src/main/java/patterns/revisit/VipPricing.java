package patterns.revisit;

class VipPricing implements PricingStrategy {
    public double price(double amount) {
        return amount * 0.9;
    }
}
