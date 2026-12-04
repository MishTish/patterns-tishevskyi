```mermaid
classDiagram
    class Notifier {
        <<interface>>
        +send(message)
    }
    class BasicNotifier
    class NotifierDecorator {
        <<abstract>>
        #wrapped Notifier
    }
    class PrefixNotifier
    class UppercaseNotifier
    class CountingNotifier
    Notifier <|.. BasicNotifier
    Notifier <|.. NotifierDecorator
    NotifierDecorator <|-- PrefixNotifier
    NotifierDecorator <|-- UppercaseNotifier
    NotifierDecorator <|-- CountingNotifier
    NotifierDecorator o-- Notifier : обгортує
```
Ролі: Component = `Notifier`; ConcreteComponent = `BasicNotifier`; Decorator = `NotifierDecorator`; ConcreteDecorators = `PrefixNotifier`, `UppercaseNotifier`, `CountingNotifier`.