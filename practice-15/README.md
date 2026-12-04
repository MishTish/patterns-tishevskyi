```mermaid
classDiagram
    class OrderFacade {
        +checkout(orderId) boolean
    }
    class OrderValidator {
        +validate(orderId) boolean
    }
    class OrderProcessor {
        +process(orderId)
    }
    class ReceiptPrinter {
        +print(orderId)
    }
    Client --> OrderFacade
    OrderFacade --> OrderValidator
    OrderFacade --> OrderProcessor
    OrderFacade --> ReceiptPrinter
```
Ролі: Facade = `OrderFacade`; Класи подсистем = validator, processor, printer; Client = той хто викликає checkout.
