```mermaid
classDiagram
    class Delivery {
        <<interface>>
        +deliver(orderId) String
    }
    class CourierDelivery
    class LockerDelivery
    class DeliveryService {
        <<abstract>>
        #createDelivery() Delivery
        +deliver(orderId) String
    }
    class CourierDeliveryService
    class LockerDeliveryService
    Delivery <|.. CourierDelivery
    Delivery <|.. LockerDelivery
    DeliveryService <|-- CourierDeliveryService
    DeliveryService <|-- LockerDeliveryService
    DeliveryService ..> Delivery : використовує
    CourierDeliveryService ..> CourierDelivery : створює
    LockerDeliveryService ..> LockerDelivery : створює
```

Ролі: Product = `Delivery`; ConcreteProducts = `CourierDelivery`, `LockerDelivery`; Creator = `DeliveryService`; ConcreteCreators = `CourierDeliveryService`, `LockerDeliveryService`.