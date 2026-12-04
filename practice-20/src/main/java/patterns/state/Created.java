package patterns.state;

final class Created implements ApplicationState {
    public String name() {
        return "створено";
    }

    @Override
    public ApplicationState submit() {
        return new Submitted();
    }
}
