```mermaid
classDiagram
    class ShippingStrategy {
        <<interface>>
        +cost(weight) double
    }
    class StandardShipping
    class ExpressShipping
    class PickupShipping
    class ShippingCostCalculator {
        -strategy ShippingStrategy
        +setStrategy(s)
        +calculate(weight) double
    }
    ShippingStrategy <|.. StandardShipping
    ShippingStrategy <|.. ExpressShipping
    ShippingStrategy <|.. PickupShipping
    ShippingCostCalculator o-- ShippingStrategy
```
Ролі: Strategy = `ShippingStrategy`; ConcreteStrategies = standard/express/pickup; Context = `ShippingCostCalculator`.
