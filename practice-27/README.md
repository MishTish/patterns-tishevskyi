
Структура до рефакторингу:
```mermaid
flowchart TD
    Client["Client"] --> OS["OrderService.handle()"]
    OS --> P["if/else on type<br/>(pricing)"]
    OS --> S["System.out<br/>(persistence)"]
    OS --> N["System.out<br/>(notification)"]
```

Структура після рефакторингу:
```mermaid
classDiagram
    class OrderController
    class OrderService
    class PricingStrategyFactory
    class PricingStrategy {
        <<interface>>
        +price(amount) double
    }
    class RegularPricing
    class VipPricing
    class OrderRepository {
        <<interface>>
        +save(order)
    }
    class ConsoleOrderRepository
    class InMemoryOrderRepository
    class Notifier {
        <<interface>>
        +orderConfirmed(order)
    }
    class ConsoleNotifier
    class Main

    OrderController --> OrderService
    OrderService --> PricingStrategyFactory
    OrderService --> OrderRepository
    OrderService --> Notifier
    PricingStrategyFactory ..> PricingStrategy : створює
    PricingStrategy <|.. RegularPricing
    PricingStrategy <|.. VipPricing
    OrderRepository <|.. ConsoleOrderRepository
    OrderRepository <|.. InMemoryOrderRepository
    Notifier <|.. ConsoleNotifier
    Main ..> OrderController
```
