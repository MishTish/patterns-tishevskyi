```mermaid
classDiagram
    class Logger {
        <<interface>>
        +log(message)
    }
    class LegacyFileWriter {
        ~writeEntry(tag, payload)
    }
    class LegacyLoggerAdapter {
        -writer LegacyFileWriter
        -tag String
        +log(message)
    }
    Logger <|.. LegacyLoggerAdapter
    LegacyLoggerAdapter o-- LegacyFileWriter : адаптований
    Client --> Logger
```
Ролі: Target = `Logger`; Adaptee = `LegacyFileWriter`; Adapter = `LegacyLoggerAdapter` (адаптер об’єкта, побудований шляхом композиції); Client = будь-що, що виконує логування через `Logger`.