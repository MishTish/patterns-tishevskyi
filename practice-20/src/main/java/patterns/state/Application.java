package patterns.state;

class Application {
    private ApplicationState state = new Created();

    void submit() {
        state = state.submit();
    }

    void review() {
        state = state.review();
    }

    String status() {
        return state.name();
    }
}
