package patterns.chainofresponsibility;

abstract class Validator {
    private Validator next;

    /**
     * Повертає щойно приєднаний валідатор, що дозволяє зручно об’єднувати виклики в ланцюжок.
     */
    Validator setNext(Validator next) {
        this.next = next;
        return next;
    }

    final ValidationResult validate(String input) {
        ValidationResult result = check(input);
        if (!result.valid()) return result;                    // ця частина відхиляє: зупинити ланцюжок
        return next == null ? ValidationResult.ok() : next.validate(input); // в іншому разі — передати далі
    }

    protected abstract ValidationResult check(String input);

    protected ValidationResult reject(String message) {
        return ValidationResult.fail(getClass().getSimpleName(), message);
    }
}
