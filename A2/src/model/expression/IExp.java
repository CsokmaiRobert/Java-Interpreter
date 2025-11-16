package model.expression;

import model.exception.MyException;
import model.adt.IMyDictionary;
import model.value.IValue;

public interface IExp {
    IValue eval(IMyDictionary<String, IValue> tbl) throws MyException;
    String toString();
}
