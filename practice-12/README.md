```mermaid
classDiagram
    class Config {
        <<interface>>
        +mode() String
    }
    class AppConfig {
        <<enumeration>>
        INSTANCE
        +mode() String
    }
    class ReportService {
        -config Config
        +ReportService(Config)
        +header() String
    }
    Config <|.. AppConfig
    ReportService --> Config : ін'єктує
    Main ..> AppConfig : корень
    Main ..> ReportService : створює
```
Ролі: Singleton = `AppConfig.INSTANCE`; абстракція = `Config`; Client = `ReportService`, який більше не знає про існування сінглтона; налаштування зв’язків відбувається один раз у `main` (корень).