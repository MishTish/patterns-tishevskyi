package patterns.revisit;

class RegularPricing implements PricingStrategy {
    public double price(double amount) {
        return amount;
    }
}
