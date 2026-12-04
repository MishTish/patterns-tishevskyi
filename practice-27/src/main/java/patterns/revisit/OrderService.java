package patterns.revisit;

// --- Service (use case) ---
class OrderService {
    private final PricingStrategyFactory pricing;
    private final OrderRepository repository;
    private final Notifier notifier;

    OrderService(PricingStrategyFactory pricing, OrderRepository repository, Notifier notifier) {
        this.pricing = pricing;
        this.repository = repository;
        this.notifier = notifier;
    }

    Order handle(String type, double amount, String email) {
        double total = pricing.forType(type).price(amount);
        Order order = new Order(type, amount, total, email);
        repository.save(order);
        notifier.orderConfirmed(order);
        return order;
    }
}
