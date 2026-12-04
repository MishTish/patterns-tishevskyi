```mermaid
classDiagram
    class ImageLoader {
        <<interface>>
        +display()
    }
    class RealImage {
        -fileName
        +display()
    }
    class ImageProxy {
        -supplier Supplier
        -real ImageLoader
        +display()
    }
    ImageLoader <|.. RealImage
    ImageLoader <|.. ImageProxy
    ImageProxy --> RealImage : лінива ініціалізація
    Client --> ImageLoader
```
Ролі: Subject = `ImageLoader`; RealSubject = `RealImage`; Proxy = `ImageProxy` (віртуальний проксі); Client працює лише з `ImageLoader`.