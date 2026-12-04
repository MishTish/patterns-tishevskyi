package patterns.templatemethod;

import java.util.*;

abstract class ReportGenerator {
    private final List<String> log = new ArrayList<>();

    // метод-шаблон: фіксований порядок, не може бути перевизначений
    final List<String> generate() {
        log.clear();
        loadData();
        format();
        emit("Збереження звіту " + reportName());
        return List.copyOf(log);
    }

    protected abstract void loadData();      // обов'язковий крок
    protected abstract String reportName();  // обов'язковий крок

    protected void format() {                // хук із виконанням за замовчуванняи
        emit("Форматування як таблиці");
    }

    protected final void emit(String line) {
        System.out.println(line);
        log.add(line);
    }
}

