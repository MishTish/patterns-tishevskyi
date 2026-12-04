```mermaid
classDiagram
    class ReportGenerator {
        <<abstract>>
        +generate() List~String~
        #loadData()*
        #format()
        #reportName()*
    }
    class SalesReportGenerator {
        #loadData()
        #reportName()
    }
    class InventoryReportGenerator {
        #loadData()
        #reportName()
    }
    ReportGenerator <|-- SalesReportGenerator
    ReportGenerator <|-- InventoryReportGenerator
```
Ролі: AbstractClass = `ReportGenerator` (`generate()` - фінальний метод-шаблон, `format()` - хук із реалізацією за замовчуванням); ConcreteClasses = два генератори.
