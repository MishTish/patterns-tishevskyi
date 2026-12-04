package patterns.revisit;

// --- Composition root ---
class Main {
    public static void main(String[] args) {
        OrderService service = new OrderService(
                new PricingStrategyFactory(), new ConsoleOrderRepository(), new ConsoleNotifier());
        new OrderController(service).placeOrder("vip", 100, "a@x.com");
    }
}
