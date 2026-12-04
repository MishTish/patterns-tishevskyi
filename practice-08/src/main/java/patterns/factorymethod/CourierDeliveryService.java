package patterns.factorymethod;

class CourierDeliveryService extends DeliveryService {
    @Override
    protected Delivery createDelivery() {
        return new CourierDelivery();
    }
}
