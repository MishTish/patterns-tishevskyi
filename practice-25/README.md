```mermaid
classDiagram
    class ChatMediator {
        <<interface>>
        +register(user)
        +send(message, from)
    }
    class ChatRoom {
        -users List~ChatUser~
        +register(user)
        +send(message, from)
    }
    class ChatUser {
        -name String
        -mediator ChatMediator
        -inbox List
        +send(text)
        +receive(from, text)
    }
    ChatMediator <|.. ChatRoom
    ChatRoom o-- ChatUser : колеги
    ChatUser --> ChatMediator
```

Ролі: Mediator = `ChatMediator`; ConcreteMediator = `ChatRoom`; Colleague = `ChatUser`. Користувачі знають лише посередника, а одне одного — ніколи.