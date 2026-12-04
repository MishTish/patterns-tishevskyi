```mermaid
classDiagram
    class Iterator {
        <<interface>>
        +hasNext() boolean
        +next() T
    }
    class Iterable {
        <<interface>>
        +iterator() Iterator
    }
    class TreeNode {
        <<record>>
        +name String
        +children List
        +depthFirst() Iterable
    }
    class DepthFirstIterator {
        -stack Deque~TreeNode~
        +hasNext() boolean
        +next() TreeNode
    }
    Iterator <|.. DepthFirstIterator
    DepthFirstIterator --> TreeNode : проходить
    TreeNode ..> DepthFirstIterator : створює
    TreeNode ..> Iterable : повертається
```
Ролі: Iterator = `java.util.Iterator`; ConcreteIterator = `DepthFirstIterator`; Aggregate = `TreeNode` (робить `depthFirst()` доступною); Client = цикл `for-each`.