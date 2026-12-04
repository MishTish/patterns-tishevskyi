package patterns.facade;

class OrderFacade {
    private final OrderValidator validator;
    private final OrderProcessor processor;
    private final ReceiptPrinter printer;

    OrderFacade() {
        this(new OrderValidator(), new OrderProcessor(), new ReceiptPrinter());
    }

    OrderFacade(OrderValidator v, OrderProcessor p, ReceiptPrinter r) { // ін'єкція для тестів
        this.validator = v;
        this.processor = p;
        this.printer = r;
    }

    /** @return true якщо замовлення опрацьовано і роздрукован чек */
    boolean checkout(String orderId) {
        if (!validator.validate(orderId)) return false;
        processor.process(orderId);
        printer.print(orderId);
        return true;
    }
}
