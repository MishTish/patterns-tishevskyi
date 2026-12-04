```mermaid
classDiagram
    class Report {
        ~title
        ~format
        ~language
        ~withCharts
        ~pageLimit
        ~draft
        -Report(Builder)
        +builder() Builder$
    }

    class Builder {
        +title(String) Builder
        +format(String) Builder
        +language(String) Builder
        +withCharts(boolean) Builder
        +pageLimit(int) Builder
        +draft(boolean) Builder
        +build() Report
    }

Report .. Builder : вкладений
Builder ..> Report : створює
Client --> Builder
```
Ролі: Product = `Report` (незмінний); Builder = `Report.Builder` (послідовні кроки та перевірка). Роль Директора є необов’язковою; тут її виконує сам клієнт.