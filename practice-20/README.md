```mermaid
classDiagram
    class Application {
        -state ApplicationState
        +submit()
        +review()
        +status() String
    }
    class ApplicationState {
        <<interface>>
        +submit() ApplicationState
        +review() ApplicationState
        +name() String
    }
    class Created
    class Submitted
    class Reviewed
    Application o-- ApplicationState
    ApplicationState <|.. Created
    ApplicationState <|.. Submitted
    ApplicationState <|.. Reviewed
    Created ..> Submitted : надсилання
    Submitted ..> Reviewed : огляд
```
Ролі: Context = `Application`; State = `ApplicationState`; ConcreteStates = `Created`, `Submitted`, `Reviewed`. Неприпустимі операції передаються до методу за замовчуванням, який генерує виняток.