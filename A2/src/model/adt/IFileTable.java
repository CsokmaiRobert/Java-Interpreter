package model.adt;

import model.exception.MyException;
import model.value.StringValue;

import java.io.BufferedReader;
import java.util.Map;

public interface IFileTable {
    void add(StringValue key, BufferedReader br) throws MyException;
    void remove(StringValue key) throws MyException;
    boolean isDefined(StringValue key);
    BufferedReader get(StringValue key) throws MyException;
    Map<StringValue, BufferedReader> getContent();
}
