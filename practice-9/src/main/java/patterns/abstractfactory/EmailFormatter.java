package patterns.abstractfactory;

class EmailFormatter implements MessageFormatter {
    public String format(String text) {
        return "Тема: Сповіщення | " + text;
    }
}
