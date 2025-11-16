package model.adt;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class MyStack<T> implements IMyStack<T> {
    private final Stack<T> stack = new Stack<>();

    public T pop() {
        return stack.pop();
    }

    public void push(T val) {
        stack.push(val);
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public List<T> getStack() { return new ArrayList<>(stack); }

    public String toString() {
        return stack.toString();
    }
}
