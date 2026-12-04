package patterns.observer;

import java.util.ArrayList;
import java.util.List;

class OrderStatusPublisher {
    private final List<OrderStatusListener> listeners = new ArrayList<>();

    void subscribe(OrderStatusListener l) {
        listeners.add(l);
    }

    void unsubscribe(OrderStatusListener l) {
        listeners.remove(l);
    }

    void changeStatus(String orderId, String status) {
        System.out.println(orderId + " -> " + status);
        // виконуємо ітерацію за знімком, щоб підписник міг відписатися під час отримання сповіщення
        for (OrderStatusListener l : new ArrayList<>(listeners)) {
            l.onStatusChanged(orderId, status);
        }
    }
}
