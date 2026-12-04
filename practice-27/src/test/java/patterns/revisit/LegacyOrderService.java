package patterns.revisit;

class LegacyOrderService {
    void handle(String type, double amount, String email) {
        double total = amount;
        if (type.equals("vip")) {
            total = amount * 0.9;
        } else if (type.equals("regular")) {
            total = amount;
        }
        System.out.println("Saving order for " + email);
        System.out.println("Total: " + total);
        System.out.println("Email sent to " + email);
    }
}
