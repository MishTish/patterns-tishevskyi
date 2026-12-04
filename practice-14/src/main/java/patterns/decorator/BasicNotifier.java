package patterns.decorator;

class BasicNotifier implements Notifier {
    public void send(String message) {
        System.out.println("Сповіщення: " + message);
    }
}
