package model.adt;

import java.util.Map;

public interface IMyDictionary<K, V> {
    void put(K key, V value);
    boolean isDefined(K key);
    V get(K key);
    void update(K key, V value);
    Map<K, V> getContent();
}
