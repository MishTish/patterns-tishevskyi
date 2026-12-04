package patterns.state;

interface ApplicationState {
    String name();

    default ApplicationState submit() {
        throw new IllegalStateException("Неможнливо надіслати з " + name());
    }
    default ApplicationState review() {
        throw new IllegalStateException("Неможливо здійснити огляд з " + name());
    }
}

