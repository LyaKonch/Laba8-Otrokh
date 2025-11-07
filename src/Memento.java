public class Memento {
    private final String state;

    public Memento(String stateToSave) {
        this.state = stateToSave;
    }

    public String getState() {
        return state;
    }
}
