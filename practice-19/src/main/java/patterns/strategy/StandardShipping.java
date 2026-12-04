package patterns.strategy;

class StandardShipping implements ShippingStrategy {
    public double cost(double weight) {
        return weight * 5;
    }
}
