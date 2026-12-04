```mermaid
classDiagram
    class WorkItem {
        <<interface>>
        +title() String
        +totalHours() int
    }
    class Task {
        -title
        -hours
        +totalHours() int
    }
    class TaskGroup {
        -title
        -children List~WorkItem~
        +add(WorkItem)
        +totalHours() int
    }
    WorkItem <|.. Task
    WorkItem <|.. TaskGroup
    TaskGroup o-- WorkItem : дочірні
```
Ролі: Component = `WorkItem`; Leaf = `Task`; Composite = `TaskGroup`; Client = код, який викликає `totalHours()` на будь якому `WorkItem`.