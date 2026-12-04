```mermaid
classDiagram
    class Validator {
        <<abstract>>
        -next Validator
        +setNext(Validator) Validator
        +validate(input) ValidationResult
        #check(input)* ValidationResult
    }
    class RequiredValidator
    class MinLengthValidator
    class FormatValidator
    class ValidationResult {
        <<record>>
        +valid boolean
        +rejectedBy String
        +message String
    }
    Validator <|-- RequiredValidator
    Validator <|-- MinLengthValidator
    Validator <|-- FormatValidator
    Validator o-- Validator : наступний
    Validator ..> ValidationResult
    Client --> Validator
```
Ролі: Handler = `Validator` (з `setNext`); ConcreteHandlers = `RequiredValidator`, `MinLengthValidator`, `FormatValidator`; Клієнт збирає ланцюжок. Відхиляюча частина позначається `ValidationResult.rejectedBy`.