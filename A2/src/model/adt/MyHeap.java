package model.adt;

import model.exception.MyException;
import model.value.IValue;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class MyHeap implements IMyHeap<Integer,IValue> {
    private final Map<Integer,IValue> heap;
    private final AtomicInteger nextFree;

    public MyHeap() {
        this.heap = new HashMap<>();
        this.nextFree = new AtomicInteger(1);
    }

    public synchronized int allocate(IValue value) {
        int addr = nextFree.getAndIncrement();
        heap.put(addr, value);
        return addr;
    }

    public synchronized IValue read(int address) throws MyException {
        if (!heap.containsKey(address)) throw new MyException("Invalid heap address: " + address);
        return heap.get(address);
    }

    public synchronized void write(int address, IValue value) throws MyException {
        if (!heap.containsKey(address)) throw new MyException("Invalid heap address: " + address);
        heap.put(address, value);
    }

    public boolean containsKey(int address) { return heap.containsKey(address); }

    public Map<Integer,IValue> getContent() { return heap; }

    public void setContent(Map<Integer,IValue> newMap) {
        heap.clear();
        heap.putAll(newMap);
    }
}
