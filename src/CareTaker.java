import java.util.ArrayList;
import java.util.List;

public class CareTaker {
    private List<Memento> mementoList = new ArrayList<>();

    public void add(Memento state) {
        mementoList.add(state);
    }

    public Memento get() {
        if (mementoList.isEmpty()) {
            return null;
        }
        return mementoList.get(mementoList.size() - 1);
    }
}