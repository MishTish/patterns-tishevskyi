package patterns.strategy;

class ExpressShipping implements ShippingStrategy {
    public double cost(double weight) {
        return weight * 12 + 20;
    }
}
