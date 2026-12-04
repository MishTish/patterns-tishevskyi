package patterns.factorymethod;

class LockerDeliveryService extends DeliveryService {
    @Override protected Delivery createDelivery() { return new LockerDelivery(); }
}
