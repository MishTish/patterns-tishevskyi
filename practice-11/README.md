```mermaid
classDiagram
    class Prototype {
        <<interface>>
        +copy() T
    }
    class ReviewSettings {
        +required
        +reviewers
        +copy() ReviewSettings
    }
    class CourseProfile {
        +name
        +language
        +tags
        +reviewSettings
        +copy() CourseProfile
    }
    Prototype <|.. ReviewSettings
    Prototype <|.. CourseProfile
    CourseProfile *-- ReviewSettings
    Client --> Prototype : клонує
```
Ролі: Prototype = `Prototype<T>`; ConcretePrototypes = `ReviewSettings`, `CourseProfile` (останній делегує вкладену копію); Client = код, який клонує базовий профіль і вносить зміни в копію.