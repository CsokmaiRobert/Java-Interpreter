package model.adt;

import java.util.ArrayList;
import java.util.List;

public class MyList<T> implements IMyList<T> {
    private final List<T> list = new ArrayList<>();

    public void add(T value) {
        list.add(value);
    }

    public List<T> getList() {
        return list;
    }

    public String toString() {
        return list.toString();
    }
}
