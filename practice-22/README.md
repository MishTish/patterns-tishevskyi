```mermaid
classDiagram
    class Command {
        <<interface>>
        +execute()
        +undo()
    }
    class InsertTextCommand {
        -doc StringBuilder
        -text String
    }
    class RemoveLastCommand {
        -doc StringBuilder
        -length int
        -removed String
    }
    class EditorInvoker {
        -history Deque~Command~
        +run(Command)
        +undo() boolean
    }
    class StringBuilder {
        <<receiver>>
    }
    Command <|.. InsertTextCommand
    Command <|.. RemoveLastCommand
    EditorInvoker o-- Command : history
    InsertTextCommand --> StringBuilder
    RemoveLastCommand --> StringBuilder
```
Ролі: Command = `Command`; ConcreteCommands = `InsertTextCommand`, `RemoveLastCommand`; Receiver = Документ `StringBuilder`; Invoker = `EditorInvoker`; Client = код, що створює команди та передає їх ініціатору.