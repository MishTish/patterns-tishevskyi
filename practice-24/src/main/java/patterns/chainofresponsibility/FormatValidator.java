package patterns.chainofresponsibility;

class FormatValidator extends Validator {
    private static final java.util.regex.Pattern LOGIN = java.util.regex.Pattern.compile("[A-Za-z][A-Za-z0-9_]*");

    @Override
    protected ValidationResult check(String input) {
        return LOGIN.matcher(input).matches()
                ? ValidationResult.ok()
                : reject("must start with a letter and contain only letters, digits and '_'");
    }
}
