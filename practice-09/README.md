```mermaid
classDiagram
    class MessagingFactory {
        <<interface>>
        +createFormatter() MessageFormatter
        +createSender() MessageSender
    }
    class EmailFactory
    class SmsFactory
    class MessageFormatter {
        <<interface>>
        +format(text) String
    }
    class MessageSender {
        <<interface>>
        +send(formatted)
    }
    class EmailFormatter
    class EmailSender
    class SmsFormatter
    class SmsSender
    class NotificationClient {
        +notify(text)
    }
    MessagingFactory <|.. EmailFactory
    MessagingFactory <|.. SmsFactory
    MessageFormatter <|.. EmailFormatter
    MessageFormatter <|.. SmsFormatter
    MessageSender <|.. EmailSender
    MessageSender <|.. SmsSender
    EmailFactory ..> EmailFormatter
    EmailFactory ..> EmailSender
    SmsFactory ..> SmsFormatter
    SmsFactory ..> SmsSender
    NotificationClient --> MessagingFactory
```
Ролі: AbstractFactory = `MessagingFactory`; ConcreteFactories = `EmailFactory`, `SmsFactory`; AbstractProducts = `MessageFormatter`, `MessageSender`; ConcreteProducts = клієнти email/SMS ; Client = `NotificationClient`.