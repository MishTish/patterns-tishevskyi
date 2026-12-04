package patterns.state;

final class Submitted implements ApplicationState {
    public String name() {
        return "надіслано";
    }

    @Override
    public ApplicationState review() {
        return new Reviewed();
    }
}
