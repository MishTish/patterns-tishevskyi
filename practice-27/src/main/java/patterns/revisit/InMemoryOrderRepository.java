package patterns.revisit;

import java.util.*;

class InMemoryOrderRepository implements OrderRepository {  // for tests and demos
    private final List<Order> orders = new ArrayList<>();

    public void save(Order o) {
        orders.add(o);
    }

    List<Order> all() {
        return List.copyOf(orders);
    }
}
