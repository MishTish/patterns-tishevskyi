package patterns.chainofresponsibility;

class RequiredValidator extends Validator {
    @Override
    protected ValidationResult check(String input) {
        return (input == null || input.isBlank()) ? reject("value is required") : ValidationResult.ok();
    }
}
