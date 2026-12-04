package patterns.factorymethod;

class LockerDelivery implements Delivery {
    public String deliver(String orderId) {
        return "Шкаф містить " + orderId;
    }
}
