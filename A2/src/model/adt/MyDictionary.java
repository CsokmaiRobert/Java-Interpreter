package model.adt;

import java.util.HashMap;
import java.util.Map;

public class MyDictionary<K, V> implements IMyDictionary<K, V> {
    private final Map<K, V> dictionary = new HashMap<>();

    public void put(K key, V value) {
        dictionary.put(key, value);
    }

    public boolean isDefined(K key) {
        return dictionary.containsKey(key);
    }

    public V get(K key) {
        return dictionary.get(key);
    }

    public void update(K key, V value) {
        dictionary.put(key, value);
    }

    public Map<K, V> getContent() {
        return dictionary;
    }

    public String toString() {
        return dictionary.toString();
    }
}
