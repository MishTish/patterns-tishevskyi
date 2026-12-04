package patterns.revisit;

class ConsoleNotifier implements Notifier {
    public void orderConfirmed(Order o) {
        System.out.println("Email sent to " + o.email());
    }
}
