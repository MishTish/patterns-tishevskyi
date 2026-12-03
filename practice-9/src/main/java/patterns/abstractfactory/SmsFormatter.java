package patterns.abstractfactory;

class SmsFormatter implements MessageFormatter {
    public String format(String text) {
        return text.length() > 20 ? text.substring(0, 20) + "..." : text; // SMS is short
    }
}
