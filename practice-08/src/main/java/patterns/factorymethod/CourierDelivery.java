package patterns.factorymethod;

class CourierDelivery implements Delivery {
    public String deliver(String orderId) {
        return "Доставщик доставляє " + orderId;
    }
}
