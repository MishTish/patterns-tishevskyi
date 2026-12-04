package patterns.chainofresponsibility;

class MinLengthValidator extends Validator {
    private final int min;

    MinLengthValidator(int min) {
        this.min = min;
    }

    @Override
    protected ValidationResult check(String input) {
        return input.length() < min ? reject("must be at least " + min + " characters") : ValidationResult.ok();
    }
}
