```mermaid
classDiagram
    class OrderStatusListener {
        <<interface>>
        +onStatusChanged(orderId, status)
    }
    class OrderStatusPublisher {
        -listeners List
        +subscribe(listener)
        +unsubscribe(listener)
        +changeStatus(orderId, status)
    }
    class AuditListener
    class NotificationListener
    class AnalyticsListener
    OrderStatusListener <|.. AuditListener
    OrderStatusListener <|.. NotificationListener
    OrderStatusListener <|.. AnalyticsListener
    OrderStatusPublisher o-- OrderStatusListener
```
Ролі: Subject = `OrderStatusPublisher`; Observer = `OrderStatusListener`; ConcreteObservers = обробники аудитів/оповщень/аналітики.