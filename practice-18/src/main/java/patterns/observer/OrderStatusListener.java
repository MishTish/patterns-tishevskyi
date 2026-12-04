package patterns.observer;

interface OrderStatusListener {
    void onStatusChanged(String orderId, String status);
}