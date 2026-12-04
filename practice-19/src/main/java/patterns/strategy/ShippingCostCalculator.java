package patterns.strategy;

class ShippingCostCalculator {
    private ShippingStrategy strategy;

    ShippingCostCalculator(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    void setStrategy(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    double calculate(double weight) {
        return strategy.cost(weight);
    }
}
