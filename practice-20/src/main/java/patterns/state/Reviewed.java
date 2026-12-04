package patterns.state;

final class Reviewed implements ApplicationState {
    public String name() {
        return "здійснено огляд";
    } // кінцевий стан: допустимих операцій немає
}
