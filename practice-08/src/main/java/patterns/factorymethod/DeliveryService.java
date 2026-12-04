package patterns.factorymethod;

abstract class DeliveryService {
    // Factory
    protected abstract Delivery createDelivery();

    // бізнес-логіка залежить лише від абстракції
    public String deliver(String orderId) {
        Delivery delivery = createDelivery();
        return delivery.deliver(orderId);
    }
}
