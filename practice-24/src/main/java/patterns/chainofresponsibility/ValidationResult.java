package patterns.chainofresponsibility;

record ValidationResult(boolean valid, String rejectedBy, String message) {
    static ValidationResult ok() { return new ValidationResult(true, null, "OK"); }
    static ValidationResult fail(String by, String message) {
        return new ValidationResult(false, by, message);
    }
}