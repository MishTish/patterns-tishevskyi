package patterns.facade;

class ReceiptPrinter {
    void print(String orderId) {
        System.out.println("Чек для " + orderId);
    }
}
