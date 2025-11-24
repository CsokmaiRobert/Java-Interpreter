package model.adt;

import model.exception.MyException;
import java.util.Map;

public interface IMyHeap<K,V> {
    int allocate(V value);
    V read(int address) throws MyException;
    void write(int address, V value) throws MyException;
    boolean containsKey(int address);
    Map<Integer,V> getContent();
    void setContent(Map<Integer,V> newMap);
}
