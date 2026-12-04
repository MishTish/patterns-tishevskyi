package patterns.revisit;

class ConsoleOrderRepository implements OrderRepository {   // keeps the legacy console output
    public void save(Order o) {
        System.out.println("Saving order for " + o.email());
        System.out.println("Total: " + o.total());
    }
}
