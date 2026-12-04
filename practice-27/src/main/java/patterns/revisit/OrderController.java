package patterns.revisit;

// --- Controller (entry point) ---
class OrderController {
    private final OrderService service;

    OrderController(OrderService service) {
        this.service = service;
    }

    void placeOrder(String type, double amount, String email) {
        service.handle(type, amount, email);
    }
}
