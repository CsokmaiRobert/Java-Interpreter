package model.adt;

import model.exception.MyException;
import model.value.StringValue;

import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Map;

public class FileTable implements IFileTable {
    private final Map<StringValue, BufferedReader> fileMap;

    public FileTable() {
        fileMap = new HashMap<>();
    }

    public void add(StringValue key, BufferedReader br) throws MyException {
        if (fileMap.containsKey(key))
            throw new MyException("File already opened: " + key.getVal());
        fileMap.put(key, br);
    }

    public void remove(StringValue key) throws MyException {
        if (!fileMap.containsKey(key))
            throw new MyException("File not found in table: " + key.getVal());
        fileMap.remove(key);
    }

    public boolean isDefined(StringValue key) {
        return fileMap.containsKey(key);
    }

    public BufferedReader get(StringValue key) throws MyException {
        if (!fileMap.containsKey(key))
            throw new MyException("File not found: " + key.getVal());
        return fileMap.get(key);
    }

    public Map<StringValue, BufferedReader> getContent() {
        return fileMap;
    }

    public String toString() {
        return fileMap.keySet().toString();
    }
}
