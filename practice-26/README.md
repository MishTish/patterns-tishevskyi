```mermaid
classDiagram
    class Node {
        <<interface>>
        +accept(Visitor) R
    }
    class NumberNode {
        +value int
        +accept(Visitor) R
    }
    class AddNode {
        +left Node
        +right Node
        +accept(Visitor) R
    }
    class Visitor {
        <<interface>>
        +visit(NumberNode) R
        +visit(AddNode) R
    }
    class EvaluationVisitor
    class PrintVisitor
    Node <|.. NumberNode
    Node <|.. AddNode
    Visitor <|.. EvaluationVisitor
    Visitor <|.. PrintVisitor
    AddNode o-- Node : лівий, правий
    Node ..> Visitor : приймає
```
Ролі: Element = `Node`; ConcreteElements = `NumberNode`, `AddNode`; Visitor = `Visitor<R>`; ConcreteVisitors = `EvaluationVisitor`, `PrintVisitor`.