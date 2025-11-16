package model.adt;

import java.util.List;

public interface IMyStack<T> {
    T pop();
    void push(T val);
    boolean isEmpty();
    List<T> getStack();
    String toString();
}
